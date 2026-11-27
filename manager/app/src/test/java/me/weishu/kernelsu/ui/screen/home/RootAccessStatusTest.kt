package me.weishu.kernelsu.ui.screen.home

import org.junit.Assert.assertEquals
import org.junit.Test

class RootAccessStatusTest {
    private val minimumUapi = 6

    @Test
    fun fullKernelSUAndRootCombinationIsCompatible() {
        assertEquals(status(true, 6, true), RootAccessStatus.KernelSUCompatible)
    }

    @Test
    fun detectedKernelSUWithNoRootIsStillKernelSUInterfaceCompatible() {
        assertEquals(status(true, 6, false), RootAccessStatus.KernelSUCompatible)
    }

    @Test
    fun genericRootWithoutKernelSUIsRootOnly() {
        assertEquals(status(false, null, true), RootAccessStatus.RootWithoutKernelSUInterface)
    }

    @Test
    fun neitherKernelSUInterfaceNorRootIsNoRoot() {
        assertEquals(status(false, null, false), RootAccessStatus.NoRoot)
    }

    @Test
    fun olderUapiFallsBackToGenericRootStatus() {
        assertEquals(status(true, 5, true), RootAccessStatus.RootWithoutKernelSUInterface)
    }

    @Test
    fun olderUapiWithoutRootIsNoRoot() {
        assertEquals(status(true, 5, false), RootAccessStatus.NoRoot)
    }

    @Test
    fun newerUapiIsCompatibleRegardlessOfShellCheck() {
        assertEquals(status(true, 7, true), RootAccessStatus.KernelSUCompatible)
        assertEquals(status(true, 7, false), RootAccessStatus.KernelSUCompatible)
    }

    @Test
    fun exhaustiveDetectionUapiAndRootCombinations() {
        val versions = listOf(null, 0, 5, 6, 7)
        for (detected in listOf(false, true)) {
            for (version in versions) {
                for (root in listOf(false, true)) {
                    val expected = when {
                        detected && version != null && version >= minimumUapi -> RootAccessStatus.KernelSUCompatible
                        root -> RootAccessStatus.RootWithoutKernelSUInterface
                        else -> RootAccessStatus.NoRoot
                    }
                    assertEquals(expected, status(detected, version, root))
                }
            }
        }
    }

    private fun status(detected: Boolean, version: Int?, root: Boolean) = classifyRootAccess(
        kernelSuDetected = detected,
        kernelUapiVersion = version,
        minimumRequiredUapiVersion = minimumUapi,
        rootAvailable = root,
    )
}
