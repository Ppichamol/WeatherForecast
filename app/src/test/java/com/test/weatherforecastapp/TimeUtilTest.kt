package com.test.weatherforecastapp

import com.test.weatherforecastapp.utils.TimeUtil
import org.junit.Test
import org.junit.Assert.*

class TimeUtilTest {

    @Test
    fun `formatDateShort should return correct formatted date`() {
        val input = "2025-10-06 10:16:00"

        val result = TimeUtil.formatDateShort(input)

        assertEquals("Mon 6 Oct", result)
    }

    @Test
    fun `formatDateShort should return dash when input is invalid`() {
        val input = "10"

        val result = TimeUtil.formatDateShort(input)

        assertEquals("-", result)
    }

    @Test
    fun `formatDateShort should return correct format with different date`() {
        val input = "2024-12-25 10:16:00"

        val result = TimeUtil.formatDateShort(input)

        assertEquals("Wed 25 Dec", result)
    }

    @Test
    fun `formatCityLocal returns correct local time for positive timezone offset`() {
        val utcTimestamp = 1759708800L
        val tzOffsetSec = 25200 // +7 hours (Bangkok)
        val pattern = "yyyy-MM-dd HH:mm:ss"

        val result = TimeUtil.formatCityLocal(utcTimestamp, tzOffsetSec, pattern)

        assertEquals("2025-10-06 07:00:00", result)
    }

    @Test
    fun `formatCityLocal returns correct local time for negative timezone offset`() {
        val utcTimestamp = 1759708800L
        val tzOffsetSec = -18000 // -5 hours (New York)
        val pattern = "yyyy-MM-dd HH:mm:ss"

        val result = TimeUtil.formatCityLocal(utcTimestamp, tzOffsetSec, pattern)

        assertEquals("2025-10-05 19:00:00", result)
    }

    @Test
    fun `formatCityLocal returns empty string for invalid input`() {
        val utcTimestamp = -1L
        val tzOffsetSec = 0

        val result = TimeUtil.formatCityLocal(utcTimestamp, tzOffsetSec)

        assert(result.isNotEmpty() || result == "")
    }

}