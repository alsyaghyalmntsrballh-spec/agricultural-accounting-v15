package com.qahim.agricultural.v15.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "fiscal_years", indices = [Index(value = ["year"], unique = true), Index("status")])
data class FiscalYearEntity(
    @PrimaryKey val id: String,
    val year: Int,
    val startsOn: String,
    val endsOn: String,
    val status: String = "OPEN", // OPEN, CLOSING, CLOSED
    val closedAt: Long? = null,
    val openingFromYearId: String? = null
)

@Entity(tableName = "accounts", indices = [Index("code", unique = true), Index("parentId")])
data class AccountEntity(
    @PrimaryKey val id: String,
    val code: String,
    val name: String,
    val accountType: String,
    val parentId: String? = null,
    val isActive: Boolean = true
)

@Entity(
    tableName = "operations",
    indices = [Index("fiscalYearId"), Index("operationDate"), Index("operationType"), Index(value = ["fiscalYearId", "operationDate"]), Index(value = ["sourceModule", "sourceRecordId"], unique = true)]
)
data class OperationEntity(
    @PrimaryKey val id: String,
    val fiscalYearId: String,
    val operationDate: String,
    val operationType: String,
    val sourceModule: String,
    val sourceRecordId: String,
    val description: String,
    val createdAt: Long,
    val status: String = "POSTED"
)

@Entity(
    tableName = "journal_entries",
    indices = [Index("operationId"), Index("fiscalYearId"), Index("accountId"), Index(value = ["fiscalYearId", "accountId", "entryDate"])]
)
data class JournalEntryEntity(
    @PrimaryKey val id: String,
    val operationId: String,
    val fiscalYearId: String,
    val accountId: String,
    val entryDate: String,
    val debitMinor: Long,
    val creditMinor: Long,
    val currencyCode: String,
    val memo: String = ""
)
