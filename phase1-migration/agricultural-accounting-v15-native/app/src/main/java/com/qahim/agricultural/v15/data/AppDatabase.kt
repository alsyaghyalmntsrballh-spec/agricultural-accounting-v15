package com.qahim.agricultural.v15.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        FiscalYearEntity::class,
        AccountEntity::class,
        OperationEntity::class,
        JournalEntryEntity::class,
        LegacyImportBatchEntity::class,
        LegacyImportRecordEntity::class
    ],
    version = 2,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun accountingDao(): AccountingDao
    abstract fun legacyImportDao(): LegacyImportDao

    companion object {
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""CREATE TABLE IF NOT EXISTS `legacy_import_batches` (
                    `id` TEXT NOT NULL, `sourceVersion` TEXT NOT NULL,
                    `sourceEnvironment` TEXT NOT NULL, `startedAt` INTEGER NOT NULL,
                    `completedAt` INTEGER, `status` TEXT NOT NULL,
                    `recordCount` INTEGER NOT NULL, `checksumSha256` TEXT NOT NULL,
                    `notes` TEXT NOT NULL, PRIMARY KEY(`id`))""")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_legacy_import_batches_sourceVersion` ON `legacy_import_batches` (`sourceVersion`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_legacy_import_batches_status` ON `legacy_import_batches` (`status`)")
                db.execSQL("""CREATE TABLE IF NOT EXISTS `legacy_import_records` (
                    `id` TEXT NOT NULL, `batchId` TEXT NOT NULL,
                    `sourceCollection` TEXT NOT NULL, `sourceRecordId` TEXT NOT NULL,
                    `rawJson` TEXT NOT NULL, `contentSha256` TEXT NOT NULL,
                    `validationStatus` TEXT NOT NULL, `validationMessage` TEXT NOT NULL,
                    PRIMARY KEY(`id`))""")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_legacy_import_records_batchId_sourceCollection` ON `legacy_import_records` (`batchId`, `sourceCollection`)")
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_legacy_import_records_batchId_sourceCollection_sourceRecordId` ON `legacy_import_records` (`batchId`, `sourceCollection`, `sourceRecordId`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_legacy_import_records_contentSha256` ON `legacy_import_records` (`contentSha256`)")
            }
        }

        @Volatile private var INSTANCE: AppDatabase? = null
        fun get(context: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "agricultural_accounting_v15.db"
            ).addMigrations(MIGRATION_1_2).build().also { INSTANCE = it }
        }
    }
}
