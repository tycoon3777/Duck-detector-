package me.weishu.kernelsu.ui.screen.home

/**
 * A root shell is not evidence that the KernelSU kernel API is present.
 * Keep the two checks separate so the UI never labels generic root as KernelSU.
 */
enum class RootAccessStatus {
    KernelSUCompatible,
    RootWithoutKernelSUInterface,
    NoRoot,
}

/** Pure status classification shared by the home UI and unit tests. */
fun classifyRootAccess(
    kernelSuDetected: Boolean,
    kernelUapiVersion: Int?,
    managerUapiVersion: Int,
    rootAvailable: Boolean,
): RootAccessStatus = when {
    kernelSuDetected && kernelUapiVersion != null &&
        kernelUapiVersion == managerUapiVersion && rootAvailable ->
        RootAccessStatus.KernelSUCompatible

    rootAvailable -> RootAccessStatus.RootWithoutKernelSUInterface
    else -> RootAccessStatus.NoRoot
}
