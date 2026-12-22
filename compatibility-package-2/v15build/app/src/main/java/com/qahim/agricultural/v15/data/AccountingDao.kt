package com.qahim.agricultural.v15.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction

@Dao
abstract class AccountingDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    abstract suspend fun insertOperation(operation: OperationEntity)

    @Insert(onConflict = OnConflictStrategy.ABORT)
    abstract suspend fun insertEntries(entries: List<JournalEntryEntity>)

    @Insert(onConflict = OnConflictStrategy.ABORT)
    abstract suspend fun insertFiscalYear(year: FiscalYearEntity)

    @Query("SELECT * FROM fiscal_years ORDER BY year DESC")
    abstract suspend fun fiscalYears(): List<FiscalYearEntity>

    @Query("SELECT * FROM fiscal_years WHERE id = :id LIMIT 1")
    abstract suspend fun fiscalYear(id: String): FiscalYearEntity?

    @Query("SELECT COALESCE(SUM(debitMinor), 0) FROM journal_entries WHERE operationId = :operationId")
    abstract suspend fun totalDebit(operationId: String): Long

    @Query("SELECT COALESCE(SUM(creditMinor), 0) FROM journal_entries WHERE operationId = :operationId")
    abstract suspend fun totalCredit(operationId: String): Long

    @Query("SELECT COUNT(*) FROM operations WHERE fiscalYearId = :yearId")
    abstract suspend fun operationCount(yearId: String): Long

    @Query("UPDATE fiscal_years SET status = 'CLOSED', closedAt = :closedAt WHERE id = :yearId AND status = 'CLOSING'")
    abstract suspend fun markYearClosed(yearId: String, closedAt: Long): Int

    @Transaction
    open suspend fun postOperation(operation: OperationEntity, entries: List<JournalEntryEntity>) {
        require(entries.size >= 2) { "A journal operation requires at least two entries" }
        require(entries.all { it.operationId == operation.id && it.fiscalYearId == operation.fiscalYearId })
        require(entries.all { it.debitMinor >= 0 && it.creditMinor >= 0 && (it.debitMinor == 0L || it.creditMinor == 0L) })
        val year = fiscalYear(operation.fiscalYearId) ?: error("Fiscal year not found")
        check(year.status == "OPEN") { "Fiscal year is not open" }
        check(entries.sumOf { it.debitMinor } == entries.sumOf { it.creditMinor }) { "Journal entry is not balanced" }
        insertOperation(operation)
        insertEntries(entries)
    }
}
