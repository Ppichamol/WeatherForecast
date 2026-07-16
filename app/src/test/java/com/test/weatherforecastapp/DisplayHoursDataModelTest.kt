package com.test.weatherforecastapp

import com.test.weatherforecastapp.model.DisplayHoursDataModel
import org.junit.Test
import org.junit.Assert.*

class DisplayHoursDataModelTest {
    private val mockModel = DisplayHoursDataModel(
        dateTime = 0L,
        dateTimeTxt = "",
        icon = "",
        temp = 0.0,
        minTemp = 0.0,
        maxTemp = 0.0
    )

    @Test
    fun `setTempUnit returns Celsius by default`() {
        val kelvin = 300.0
        val result = mockModel.setTempUnit(kelvin)

        assertEquals("26°", result)
    }

    @Test
    fun `setTempUnit returns Fahrenheit when isCelsius is false`() {
        val kelvin = 300.0

        val result = mockModel.setTempUnit(kelvin, isCelsius = false)

        assertEquals("80°", result)
    }

}