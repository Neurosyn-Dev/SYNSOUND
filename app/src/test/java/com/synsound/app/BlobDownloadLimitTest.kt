package com.synsound.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BlobDownloadLimitTest {
    @Test
    fun downloadLimitIsExactlyTwoGibibytes() {
        val limit = MainActivity.MAX_BLOB_DOWNLOAD_BYTES
        assertEquals(2_147_483_648L, limit)
        assertTrue(2_147_483_648L <= limit)
        assertFalse(2_147_483_649L <= limit)
    }
}
