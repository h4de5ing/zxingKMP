package org.zxing.kmp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.zxing.kmp.qr.QrCodeView

@Composable
@Preview
fun App() {
    MaterialTheme {
        var qrCodeData by remember { mutableStateOf("") }
        Column(
            modifier = Modifier.background(MaterialTheme.colorScheme.primaryContainer).safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            OutlinedTextField(
                value = qrCodeData, onValueChange = { qrCodeData = it }, trailingIcon = {
                    Icon(
                        imageVector = Icons.Filled.ContentCopy,
                        contentDescription = null,
                        modifier = Modifier.clickable {
                            qrCodeData = getClipboardString()
                        }.width(20.dp).height(20.dp).padding(3.dp)
                    )
                },
                singleLine = true,
                modifier = Modifier.padding(10.dp)
            )
            if (qrCodeData.isNotEmpty()) QrCodeView(data = qrCodeData, modifier = Modifier.size(300.dp).padding(10.dp))
        }
    }
}