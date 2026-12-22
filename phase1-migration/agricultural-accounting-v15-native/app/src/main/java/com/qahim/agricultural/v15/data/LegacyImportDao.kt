package com.qahim.agricultural.v15.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction

@Dao
abstract class LegacyImportDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    abstract suspend fun insertBatch(batch: LegacyImportBatchEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun insertRecords(records: List<LegacyImportRecordEntity>): List<Long>

    @Query("SELECT * FROM legacy_import_batches ORDER BY startedAt DESC")
    abstract suspend fun batches(): List<LegacyImportBatchEntity>

    @Query("SELECT * FROM legacy_import_records WHERE batchId = :batchId ORDER BY sourceCollection, sourceRecordId LIMIT :limit OFFSET :offset")
    abstract suspend fun records(batchId: String, limit: Int = 500, offset: Int = 0): List<LegacyImportRecordEntity>

    @Query("SELECT COUNT(*) FROM legacy_import_records WHERE batchId = :batchId")
    abstract suspend fun recordCount(batchId: String): Long

    @Query("UPDATE legacy_import_batches SET status = :status, completedAt = :completedAt, recordCount = :recordCount, notes = :notes WHERE id = :batchId")
    abstract suspend fun finishBatch(batchId: String, status: String, completedAt: Long, recordCount: Long, notes: String): Int

    @Query("UPDATE legacy_import_records SET validationStatus = :status, validationMessage = :message WHERE id = :recordId")
    abstract suspend fun setRecordValidation(recordId: String, status: String, message: String): Int

    @Transaction
    open suspend fun stageBatch(batch: LegacyImportBatchEntity, rows: List<LegacyImportRecordEntity>) {
        require(rows.all { it.batchId == batch.id }) { "All staged rows must belong to the batch" }
        insertBatch(batch)
        rows.chunked(500).forEach { insertRecords(it) }
    }
}
