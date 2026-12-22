package com.qahim.agricultural.v15.migration

import java.security.MessageDigest

/** Stable SHA-256 helper for snapshot and record integrity checks. */
object LegacyHash {
    fun sha256(value: String): String = MessageDigest.getInstance("SHA-256")
        .digest(value.toByteArray(Charsets.UTF_8))
        .joinToString("") { byte -> "%02x".format(byte) }
}
