package com.example.vinylcollection.ui.screens.ocr

import android.graphics.BitmapFactory
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.vinylcollection.ui.components.MessageBar
import com.example.vinylcollection.ui.viewmodel.VinylViewModel
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import java.io.InputStream

@Composable
fun OcrScreen(
    viewModel: VinylViewModel,
    innerPadding: PaddingValues
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    val launcher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            val stream: InputStream? = context.contentResolver.openInputStream(uri)
            val bitmap = BitmapFactory.decodeStream(stream)
            stream?.close()
            if (bitmap != null) {
                val image = InputImage.fromBitmap(bitmap, 0)
                TextRecognition.getClient().process(image)
                    .addOnSuccessListener { result ->
                        viewModel.setOcrText(result.text)
                    }
                    .addOnFailureListener {
                        viewModel.setOcrText("")
                    }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("OCR фото конверта")
        uiState.message?.let { MessageBar(it) }
        Button(onClick = { launcher.launch("image/*") }) {
            Text("Выбрать фото обложки")
        }
        OutlinedTextField(
            value = uiState.ocrText,
            onValueChange = { viewModel.setOcrText(it) },
            label = { Text("Распознанный текст") },
            modifier = Modifier.fillMaxSize()
        )
    }
}
