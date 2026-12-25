package com.exteragram.messenger.baselineprofile

import androidx.benchmark.macro.FrameTimingMetric
import androidx.benchmark.macro.StartupMode
import androidx.benchmark.macro.StartupTimingMetric
import androidx.benchmark.macro.junit4.MacrobenchmarkRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Startup measurements for the exteraGram app.
 *
 * Run on the same physical device, OS build, ABI and app data set when comparing commits.
 * Keep the device cool and avoid background load; compare medians and p90 across runs.
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class StartupMacrobenchmarks {

    @get:Rule
    val benchmarkRule = MacrobenchmarkRule()

    private val targetPackage: String
        get() = InstrumentationRegistry.getArguments().getString("targetAppId")
            ?: error("targetAppId was not supplied by the baselineprofile module")

    @Test
    fun coldStartup() {
        benchmarkRule.measureRepeated(
            packageName = targetPackage,
            metrics = listOf(
                StartupTimingMetric(),
                FrameTimingMetric()
            ),
            iterations = 10,
            startupMode = StartupMode.COLD,
            setupBlock = {
                pressHome()
            }
        ) {
            startActivityAndWait()
        }
    }

    @Test
    fun warmStartup() {
        benchmarkRule.measureRepeated(
            packageName = targetPackage,
            metrics = listOf(
                StartupTimingMetric(),
                FrameTimingMetric()
            ),
            iterations = 10,
            startupMode = StartupMode.WARM,
            setupBlock = {
                pressHome()
            }
        ) {
            startActivityAndWait()
        }
    }
}
