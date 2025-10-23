package org.zxing.kmp.qr

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size

/**
 * A composable that renders a QR code from a data string with no overlay content.
 *
 * @param data The data to encode into a QR code.
 * @param modifier The Compose modifier to apply to the QR code.
 * @param colors The color palette to use for the QR code - defaults to black and white.
 * @param dotShape The shape of the individual dots in the QR code - defaults to square.
 * @param encoder The encoder to use to encode the data into a QR code. Meant to be able to stub out in tests if needed.
 */
@Composable
fun QrCodeView(
    data: String,
    modifier: Modifier = Modifier,
    colors: QrCodeColors = QrCodeColors.default(),
    dotShape: DotShape = DotShape.Square,
    encoder: QrEncoder = ZxingQrEncoder()
) {
    val encodedData = remember(data, encoder) { encoder.encode(data) }

    Canvas(modifier = modifier.background(colors.background)) {
        encodedData?.let { matrix ->
            val cellSize = size.width / matrix.width
            for (x in 0 until matrix.width) {
                for (y in 0 until matrix.height) {
                    if (matrix.get(x, y) != 1.toByte() || isFinderCell(x, y, matrix.width)) continue
                    when (dotShape) {
                        DotShape.Square -> drawRect(
                            color = colors.foreground,
                            topLeft = Offset(x * cellSize, y * cellSize),
                            size = Size(cellSize, cellSize)
                        )

                        DotShape.Circle -> drawCircle(
                            color = colors.foreground,
                            center = Offset(x * cellSize + cellSize / 2, y * cellSize + cellSize / 2),
                            radius = cellSize / 2
                        )
                    }
                }
            }
            drawFinderSquares(cellSize, colors, dotShape)
        }
    }
}