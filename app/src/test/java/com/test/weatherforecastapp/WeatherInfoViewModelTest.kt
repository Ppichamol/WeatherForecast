package com.test.weatherforecastapp

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.test.weatherforecastapp.data.repository.WeatherForecastRepository
import com.test.weatherforecastapp.model.DisplayHoursDataModel
import com.test.weatherforecastapp.ui.feature.weatherInfo.WeatherInfoViewModel
import com.test.weatherforecastapp.utils.InternetConnection
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherInfoViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var viewModel: WeatherInfoViewModel
    private val testDispatcher = StandardTestDispatcher()

    private val mockRepo = mock(WeatherForecastRepository::class.java)
    private val mockConnection = mock(InternetConnection::class.java)

    @Before
    fun setup() {
        viewModel = WeatherInfoViewModel(mockRepo, mockConnection)
    }

    @Test
    fun `findMinTempMaxTempOfEachDay should return correct min and max temps per day`() = runTest(testDispatcher) {

        val hourlyList = listOf(
            // Day 1
            DisplayHoursDataModel(
                dateTime = 1L,
                dateTimeTxt = "2025-10-06 00:00:00",
                icon = "",
                temp = 290.0,
                minTemp = 288.0,
                maxTemp = 293.0
            ),
            DisplayHoursDataModel(
                dateTime = 2L,
                dateTimeTxt = "2025-10-06 06:00:00",
                icon = "",
                temp = 294.0,
                minTemp = 287.0,
                maxTemp = 296.0
            ),
            // Day 2
            DisplayHoursDataModel(
                dateTime = 3L,
                dateTimeTxt = "2025-10-07 00:00:00",
                icon = "",
                temp = 285.0,
                minTemp = 284.0,
                maxTemp = 288.0
            ),
            DisplayHoursDataModel(
                dateTime = 4L,
                dateTimeTxt = "2025-10-07 06:00:00",
                icon = "",
                temp = 288.0,
                minTemp = 283.0,
                maxTemp = 290.0
            )
        )

        val result = viewModel.findMinTempMaxTempOfEachDay(hourlyList)

        assertEquals(2, result.size)

        val day1 = result[0]
        assertEquals("2025-10-06", day1.dateTimeTxt)
        assertEquals(287.0, day1.minTemp, 0.0)
        assertEquals(296.0, day1.maxTemp, 0.0)

        val day2 = result[1]
        assertEquals("2025-10-07", day2.dateTimeTxt)
        assertEquals(283.0, day2.minTemp, 0.0)
        assertEquals(290.0, day2.maxTemp, 0.0)
    }

}