package me.weishu.kernelsu.ui.screen.home

/**
 * A root shell is not evidence that the KernelSU kernel API is present.
 * Keep genuine KernelSU detection and shell availability as independent signals.
 */
enum class RootAccessStatus {
    KernelSUCompatible,
    RootWithoutKernelSUInterface,
    NoRoot,
}

/**
 * The kernel UAPI must implement the manager's required API level. Newer
 * additive UAPI levels remain compatible with this manager's requests.
 */
fun classifyRootAccess(
    kernelSuDetected: Boolean,
    kernelUapiVersion: Int?,
    minimumRequiredUapiVersion: Int,
    rootAvailable: Boolean,
): RootAccessStatus = when {
    kernelSuDetected && kernelUapiVersion != null &&
        kernelUapiVersion >= minimumRequiredUapiVersion -> RootAccessStatus.KernelSUCompatible

    rootAvailable -> RootAccessStatus.RootWithoutKernelSUInterface
    else -> RootAccessStatus.NoRoot
}
