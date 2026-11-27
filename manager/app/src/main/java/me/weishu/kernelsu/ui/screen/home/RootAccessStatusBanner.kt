package me.weishu.kernelsu.ui.screen.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import me.weishu.kernelsu.R

/** Independent summary of genuine KernelSU interface detection and su-shell availability. */
@Composable
fun RootAccessStatusBanner(state: HomeUiState) {
    val (titleId, summaryId) = when (state.rootStatus) {
        RootAccessStatus.KernelSUCompatible ->
            R.string.home_status_kernelsu_compatible to
                if (state.isRootAvailable) R.string.home_status_root_shell_available
                else R.string.home_status_root_shell_unavailable
        RootAccessStatus.RootWithoutKernelSUInterface ->
            R.string.home_status_root_only to R.string.home_status_root_only_summary
        RootAccessStatus.NoRoot -> R.string.home_status_no_root to R.string.home_status_no_root_summary
    }

    Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text(stringResource(titleId), style = MaterialTheme.typography.titleMedium)
        Text(stringResource(summaryId), style = MaterialTheme.typography.bodyMedium)
    }
}
