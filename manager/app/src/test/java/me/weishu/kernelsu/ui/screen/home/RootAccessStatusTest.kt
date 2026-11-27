package me.weishu.kernelsu.ui.screen.home

import org.junit.Assert.assertEquals
import org.junit.Test

class RootAccessStatusTest {
    @Test
    fun matchingKernelSUInterfaceAndRootIsCompatible() {
        assertEquals(
            RootAccessStatus.KernelSUCompatible,
            classifyRootAccess(
                kernelSuDetected = true,
                kernelUapiVersion = 6,
                managerUapiVersion = 6,
                rootAvailable = true,
            ),
        )
    }

    @Test
    fun genericRootDoesNotClaimKernelSUCompatibility() {
        assertEquals(
            RootAccessStatus.RootWithoutKernelSUInterface,
            classifyRootAccess(
                kernelSuDetected = false,
                kernelUapiVersion = null,
                managerUapiVersion = 6,
                rootAvailable = true,
            ),
        )
    }

    @Test
    fun incompatibleKernelSUUapiDoesNotEnableKernelSUFeatures() {
        assertEquals(
            RootAccessStatus.RootWithoutKernelSUInterface,
            classifyRootAccess(
                kernelSuDetected = true,
                kernelUapiVersion = 5,
                managerUapiVersion = 6,
                rootAvailable = true,
            ),
        )
    }

    @Test
    fun missingRootIsReportedEvenWhenKernelSUWasDetected() {
        assertEquals(
            RootAccessStatus.NoRoot,
            classifyRootAccess(
                kernelSuDetected = true,
                kernelUapiVersion = 6,
                managerUapiVersion = 6,
                rootAvailable = false,
            ),
        )
    }

    @Test
    fun missingRootAndKernelSUIsNoRoot() {
        assertEquals(
            RootAccessStatus.NoRoot,
            classifyRootAccess(
                kernelSuDetected = false,
                kernelUapiVersion = null,
                managerUapiVersion = 6,
                rootAvailable = false,
            ),
        )
    }
}
