package com.qahim.agricultural.v15.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/** One immutable source snapshot. It records the import attempt, not accounting data. */
@Entity(tableName = "legacy_import_batches", indices = [Index("sourceVersion"), Index("status")])
data class LegacyImportBatchEntity(
    @PrimaryKey val id: String,
    val sourceVersion: String,
    val sourceEnvironment: String,
    val startedAt: Long,
    val completedAt: Long? = null,
    val status: String = "STAGED", // STAGED, VALIDATED, IMPORTED, REJECTED
    val recordCount: Long = 0,
    val checksumSha256: String,
    val notes: String = ""
)

/**
 * Lossless staging row. Keep the original JSON until a reviewed mapper converts
 * each legacy collection to normalized V15 tables. Never silently discard fields.
 */
@Entity(
    tableName = "legacy_import_records",
    indices = [
        Index(value = ["batchId", "sourceCollection"]),
        Index(value = ["batchId", "sourceCollection", "sourceRecordId"], unique = true),
        Index("contentSha256")
    ]
)
data class LegacyImportRecordEntity(
    @PrimaryKey val id: String,
    val batchId: String,
    val sourceCollection: String,
    val sourceRecordId: String,
    val rawJson: String,
    val contentSha256: String,
    val validationStatus: String = "PENDING", // PENDING, VALID, INVALID, MAPPED
    val validationMessage: String = ""
)
