package me.weishu.kernelsu.ui.screen.home

import org.junit.Assert.assertEquals
import org.junit.Test

class RootAccessStatusTest {
    private val minimumUapi = 6

    private fun state(detected: Boolean, version: Int?, root: Boolean) = classifyRootAccess(
        kernelSuDetected = detected,
        kernelUapiVersion = version,
        minimumRequiredUapiVersion = minimumUapi,
        rootAvailable = root,
    )

    @Test
    fun compatibleKernelSuInterfaceWithRoot() {
        assertEquals(RootAccessStatus.KernelSUCompatible, state(true, 6, true))
    }

    @Test
    fun kernelSuInterfaceIsStillDetectedWithoutGenericRootShell() {
        assertEquals(RootAccessStatus.KernelSUCompatible, state(true, 6, false))
    }

    @Test
    fun genericRootWithoutKernelSuInterface() {
        assertEquals(RootAccessStatus.RootWithoutKernelSUInterface, state(false, null, true))
    }

    @Test
    fun neitherKernelSuNorRoot() {
        assertEquals(RootAccessStatus.NoRoot, state(false, null, false))
    }

    @Test
    fun olderUapiFallsBackToRootOnlyWhenRootExists() {
        assertEquals(RootAccessStatus.RootWithoutKernelSUInterface, state(true, 5, true))
        assertEquals(RootAccessStatus.NoRoot, state(true, 5, false))
    }

    @Test
    fun newerUapiIsCompatibleWithAndWithoutRootShell() {
        assertEquals(RootAccessStatus.KernelSUCompatible, state(true, 7, true))
        assertEquals(RootAccessStatus.KernelSUCompatible, state(true, 7, false))
    }

    @Test
    fun exhaustiveDetectionUapiAndRootCombinations() {
        for (detected in listOf(false, true)) {
            for (version in listOf(null, 0, 5, 6, 7)) {
                for (root in listOf(false, true)) {
                    val expected = when {
                        detected && version != null && version >= minimumUapi -> RootAccessStatus.KernelSUCompatible
                        root -> RootAccessStatus.RootWithoutKernelSUInterface
                        else -> RootAccessStatus.NoRoot
                    }
                    assertEquals("detected=$detected version=$version root=$root", expected, state(detected, version, root))
                }
            }
        }
    }
}
