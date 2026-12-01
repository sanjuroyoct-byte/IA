package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountTree
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.model.DiagramElement
import com.example.domain.model.DiagramGuide
import com.example.domain.model.DiagramLayoutType
import com.example.domain.model.DiagramRole
import com.example.domain.model.FlowchartStep
import com.example.domain.model.VisualDiagramSpec
import kotlin.math.cos
import kotlin.math.sin

fun DiagramRole.accentColor(isDark: Boolean): Color = when (this) {
    DiagramRole.CAUSE -> if (isDark) Color(0xFFFF8A78) else Color(0xFFD64535)
    DiagramRole.MECHANISM -> if (isDark) Color(0xFF8AA8FF) else Color(0xFF3A57D6)
    DiagramRole.SIGN -> if (isDark) Color(0xFFFFC266) else Color(0xFFC97312)
    DiagramRole.TEST -> if (isDark) Color(0xFF5AD6CE) else Color(0xFF0E7C7B)
    DiagramRole.TREATMENT -> if (isDark) Color(0xFF72DA9B) else Color(0xFF1B804F)
    DiagramRole.OUTCOME -> if (isDark) Color(0xFFC59BFF) else Color(0xFF6B3FD6)
}

@Composable
fun ColorfulFlowchartCard(
    title: String,
    steps: List<FlowchartStep>,
    fallbackAscii: String,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.AccountTree,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            if (steps.isNotEmpty()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    steps.forEachIndexed { index, step ->
                        val accent = step.role.accentColor(isDark)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            accent.copy(alpha = if (isDark) 0.22f else 0.13f),
                                            accent.copy(alpha = if (isDark) 0.10f else 0.05f)
                                        )
                                    )
                                )
                                .border(1.5.dp, accent.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(accent),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = step.stepNumber.toString(),
                                        color = Color.White,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = step.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = accent.copy(alpha = 0.20f)
                                        ) {
                                            Text(
                                                text = step.role.label,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = accent,
                                                fontWeight = FontWeight.SemiBold,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    if (step.detail.isNotBlank()) {
                                        Spacer(Modifier.height(2.dp))
                                        Text(
                                            text = step.detail,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }

                        if (index < steps.lastIndex) {
                            val nextAccent = steps[index + 1].role.accentColor(isDark)
                            Canvas(
                                modifier = Modifier
                                    .width(24.dp)
                                    .height(22.dp)
                            ) {
                                val cx = size.width / 2f
                                drawLine(
                                    color = nextAccent,
                                    start = Offset(cx, 0f),
                                    end = Offset(cx, size.height - 6.dp.toPx()),
                                    strokeWidth = 2.5.dp.toPx(),
                                    cap = StrokeCap.Round
                                )
                                val head = Path().apply {
                                    moveTo(cx, size.height)
                                    lineTo(cx - 5.dp.toPx(), size.height - 7.dp.toPx())
                                    lineTo(cx + 5.dp.toPx(), size.height - 7.dp.toPx())
                                    close()
                                }
                                drawPath(head, color = nextAccent)
                            }
                        }
                    }
                }
            } else {
                Text(
                    text = fallbackAscii,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ColorfulMedicalDiagramCard(
    spec: VisualDiagramSpec?,
    fallbackGuide: DiagramGuide,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    val activeSpec = remember(spec, fallbackGuide) {
        spec ?: VisualDiagramSpec(
            title = fallbackGuide.title,
            layoutType = DiagramLayoutType.ANATOMY_ORGAN,
            subtitle = "Labeled visual study schematic",
            elements = fallbackGuide.mustLabelParts.mapIndexed { idx, part ->
                DiagramElement(
                    number = idx + 1,
                    label = part,
                    indication = "Important exam label",
                    role = DiagramRole.entries[idx % DiagramRole.entries.size]
                )
            }
        )
    }

    val textMeasurer = rememberTextMeasurer()
    val surfaceBg = if (isDark) Color(0xFF141C1A) else Color(0xFFFAF9F5)
    val gridColor = if (isDark) Color(0xFF23302D) else Color(0xFFE6E3DA)
    val labelTextColor = if (isDark) Color(0xFFE9EFED) else Color(0xFF18221F)

    ElevatedCard(
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.Palette,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Column {
                    Text(
                        text = activeSpec.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    if (activeSpec.subtitle.isNotBlank()) {
                        Text(
                            text = activeSpec.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Colorful Vector Diagram Canvas with numbered pins + indication labels
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(surfaceBg)
                    .border(1.dp, gridColor, RoundedCornerShape(16.dp))
                    .padding(10.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp)
                ) {
                    drawBlueprintGrid(gridColor)
                    when (activeSpec.layoutType) {
                        DiagramLayoutType.OPTICS_RAYS -> drawOpticsRaysDiagram(
                            elements = activeSpec.elements,
                            isDark = isDark,
                            textMeasurer = textMeasurer,
                            labelColor = labelTextColor
                        )
                        DiagramLayoutType.ANATOMY_LAYERS -> drawAnatomyLayersDiagram(
                            elements = activeSpec.elements,
                            isDark = isDark,
                            textMeasurer = textMeasurer,
                            labelColor = labelTextColor
                        )
                        DiagramLayoutType.CYCLE_OR_TRIAD -> drawCycleOrTriadDiagram(
                            elements = activeSpec.elements,
                            isDark = isDark,
                            textMeasurer = textMeasurer,
                            labelColor = labelTextColor
                        )
                        DiagramLayoutType.GRAPH_CURVE -> drawGraphCurveDiagram(
                            elements = activeSpec.elements,
                            isDark = isDark,
                            textMeasurer = textMeasurer,
                            labelColor = labelTextColor
                        )
                        DiagramLayoutType.PATHWAY_TREE -> drawPathwayTreeDiagram(
                            elements = activeSpec.elements,
                            isDark = isDark,
                            textMeasurer = textMeasurer,
                            labelColor = labelTextColor
                        )
                        DiagramLayoutType.SCHEMATIC_ZONES -> drawSchematicZonesDiagram(
                            elements = activeSpec.elements,
                            isDark = isDark,
                            textMeasurer = textMeasurer,
                            labelColor = labelTextColor
                        )
                        DiagramLayoutType.ANATOMY_ORGAN -> drawAnatomyOrganDiagram(
                            elements = activeSpec.elements,
                            isDark = isDark,
                            textMeasurer = textMeasurer,
                            labelColor = labelTextColor
                        )
                    }
                }
            }

            // Color-coded Indications & Labels Key
            if (activeSpec.elements.isNotEmpty()) {
                Text(
                    text = "Diagram Labels & Indications Key",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    activeSpec.elements.forEach { el ->
                        val accent = el.role.accentColor(isDark)
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = accent.copy(alpha = if (isDark) 0.16f else 0.09f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(CircleShape)
                                        .background(accent),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = el.number.toString(),
                                        color = Color.White,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = el.label,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = el.indication,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (fallbackGuide.drawingSteps.isNotEmpty()) {
                Text(
                    text = "Quick Steps to Draw in Your Exam Sheet",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    fallbackGuide.drawingSteps.forEachIndexed { idx, step ->
                        Text(
                            text = "${idx + 1}. $step",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}

private fun DrawScope.drawBlueprintGrid(gridColor: Color) {
    val step = 28.dp.toPx()
    var x = step
    while (x < size.width) {
        drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 0.7f)
        x += step
    }
    var y = step
    while (y < size.height) {
        drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 0.7f)
        y += step
    }
}

private fun DrawScope.drawPinWithLabel(
    center: Offset,
    labelTarget: Offset,
    element: DiagramElement,
    isDark: Boolean,
    textMeasurer: TextMeasurer,
    labelColor: Color
) {
    val accent = element.role.accentColor(isDark)
    drawLine(
        color = accent,
        start = center,
        end = labelTarget,
        strokeWidth = 2.dp.toPx(),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 5f))
    )
    drawCircle(color = accent, radius = 11.dp.toPx(), center = center)
    drawCircle(color = Color.White, radius = 11.dp.toPx(), center = center, style = Stroke(width = 1.5.dp.toPx()))

    val numResult = textMeasurer.measure(
        text = element.number.toString(),
        style = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
    )
    drawText(
        numResult,
        topLeft = Offset(
            center.x - numResult.size.width / 2f,
            center.y - numResult.size.height / 2f
        )
    )

    val shortLabel = if (element.label.length > 18) element.label.take(16) + ".." else element.label
    val lblResult = textMeasurer.measure(
        text = shortLabel,
        style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = labelColor)
    )
    val padX = 6.dp.toPx()
    val padY = 3.dp.toPx()
    val boxW = lblResult.size.width + padX * 2
    val boxH = lblResult.size.height + padY * 2
    val left = (labelTarget.x - boxW / 2f).coerceIn(2f, (size.width - boxW - 2f).coerceAtLeast(2f))
    val top = (labelTarget.y - boxH / 2f).coerceIn(2f, (size.height - boxH - 2f).coerceAtLeast(2f))

    drawRoundRect(
        color = accent.copy(alpha = if (isDark) 0.30f else 0.16f),
        topLeft = Offset(left, top),
        size = Size(boxW, boxH),
        cornerRadius = CornerRadius(6.dp.toPx())
    )
    drawRoundRect(
        color = accent.copy(alpha = 0.7f),
        topLeft = Offset(left, top),
        size = Size(boxW, boxH),
        cornerRadius = CornerRadius(6.dp.toPx()),
        style = Stroke(1.dp.toPx())
    )
    drawText(lblResult, topLeft = Offset(left + padX, top + padY))
}

private fun DrawScope.drawOpticsRaysDiagram(
    elements: List<DiagramElement>,
    isDark: Boolean,
    textMeasurer: TextMeasurer,
    labelColor: Color
) {
    val cy = size.height * 0.52f
    val eyeCenter = Offset(size.width * 0.60f, cy)
    val rx = size.width * 0.25f
    val ry = size.height * 0.31f

    // Eyeball outer sclera + yellow retina
    drawOval(
        color = Color(0xFF3A57D6).copy(alpha = 0.10f),
        topLeft = Offset(eyeCenter.x - rx, eyeCenter.y - ry),
        size = Size(rx * 2, ry * 2)
    )
    drawOval(
        color = Color(0xFF3A57D6),
        topLeft = Offset(eyeCenter.x - rx, eyeCenter.y - ry),
        size = Size(rx * 2, ry * 2),
        style = Stroke(2.5.dp.toPx())
    )
    // Retina arc at back
    drawArc(
        color = Color(0xFFD9822B),
        startAngle = -65f,
        sweepAngle = 130f,
        useCenter = false,
        topLeft = Offset(eyeCenter.x - rx + 4.dp.toPx(), eyeCenter.y - ry + 4.dp.toPx()),
        size = Size(rx * 2 - 8.dp.toPx(), ry * 2 - 8.dp.toPx()),
        style = Stroke(4.dp.toPx(), cap = StrokeCap.Round)
    )
    // Corrective lens on left
    val lensX = size.width * 0.20f
    drawRoundRect(
        color = Color(0xFF0E7C7B).copy(alpha = 0.28f),
        topLeft = Offset(lensX - 5.dp.toPx(), cy - ry * 0.65f),
        size = Size(10.dp.toPx(), ry * 1.3f),
        cornerRadius = CornerRadius(5.dp.toPx())
    )
    // Light rays converging to focal point
    val rayColor = Color(0xFFD64535)
    val focalX = eyeCenter.x + rx * 0.52f
    listOf(cy - ry * 0.45f, cy, cy + ry * 0.45f).forEach { startY ->
        drawLine(rayColor, Offset(12.dp.toPx(), startY), Offset(eyeCenter.x - rx * 0.55f, startY), strokeWidth = 2.dp.toPx())
        drawLine(Color(0xFF1B804F), Offset(eyeCenter.x - rx * 0.55f, startY), Offset(focalX, cy), strokeWidth = 2.dp.toPx())
    }
    drawCircle(Color(0xFFD64535), radius = 5.dp.toPx(), center = Offset(focalX, cy))

    val anchors = listOf(
        Offset(12.dp.toPx() + 26.dp.toPx(), cy - ry * 0.45f) to Offset(size.width * 0.16f, size.height * 0.14f),
        Offset(lensX, cy + ry * 0.55f) to Offset(size.width * 0.18f, size.height * 0.88f),
        Offset(eyeCenter.x - rx * 0.6f, cy - ry * 0.6f) to Offset(size.width * 0.46f, size.height * 0.14f),
        Offset(focalX, cy) to Offset(size.width * 0.56f, size.height * 0.88f),
        Offset(eyeCenter.x + rx * 0.92f, cy - ry * 0.2f) to Offset(size.width * 0.84f, size.height * 0.18f),
        Offset(eyeCenter.x + rx * 0.85f, cy + ry * 0.35f) to Offset(size.width * 0.84f, size.height * 0.84f)
    )
    elements.take(anchors.size).forEachIndexed { i, el ->
        drawPinWithLabel(anchors[i].first, anchors[i].second, el, isDark, textMeasurer, labelColor)
    }
}

private fun DrawScope.drawAnatomyLayersDiagram(
    elements: List<DiagramElement>,
    isDark: Boolean,
    textMeasurer: TextMeasurer,
    labelColor: Color
) {
    val count = elements.size.coerceIn(3, 6)
    val left = size.width * 0.08f
    val bandWidth = size.width * 0.46f
    val topMargin = 16.dp.toPx()
    val totalH = size.height - topMargin * 2
    val bandH = totalH / count

    for (i in 0 until count) {
        val el = elements[i]
        val accent = el.role.accentColor(isDark)
        val y = topMargin + i * bandH
        drawRoundRect(
            color = accent.copy(alpha = if (isDark) 0.35f else 0.22f),
            topLeft = Offset(left, y + 2.dp.toPx()),
            size = Size(bandWidth, bandH - 4.dp.toPx()),
            cornerRadius = CornerRadius(10.dp.toPx())
        )
        drawRoundRect(
            color = accent,
            topLeft = Offset(left, y + 2.dp.toPx()),
            size = Size(bandWidth, bandH - 4.dp.toPx()),
            cornerRadius = CornerRadius(10.dp.toPx()),
            style = Stroke(1.5.dp.toPx())
        )
        val pinPos = Offset(left + bandWidth * 0.85f, y + bandH / 2f)
        val labelPos = Offset(size.width * 0.78f, y + bandH / 2f)
        drawPinWithLabel(pinPos, labelPos, el, isDark, textMeasurer, labelColor)
    }
}

private fun DrawScope.drawCycleOrTriadDiagram(
    elements: List<DiagramElement>,
    isDark: Boolean,
    textMeasurer: TextMeasurer,
    labelColor: Color
) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val rx = size.width * 0.26f
    val ry = size.height * 0.28f
    val count = elements.size.coerceIn(3, 6)

    // Central dashed circle connecting nodes
    drawOval(
        color = Color(0xFF0E7C7B).copy(alpha = 0.35f),
        topLeft = Offset(cx - rx, cy - ry),
        size = Size(rx * 2, ry * 2),
        style = Stroke(2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)))
    )

    elements.take(count).forEachIndexed { idx, el ->
        val angle = -Math.PI / 2.0 + (2.0 * Math.PI * idx / count)
        val node = Offset(
            cx + (rx * cos(angle)).toFloat(),
            cy + (ry * sin(angle)).toFloat()
        )
        val labelTarget = Offset(
            cx + ((rx + 42.dp.toPx()) * cos(angle)).toFloat(),
            cy + ((ry + 24.dp.toPx()) * sin(angle)).toFloat()
        )
        drawPinWithLabel(node, labelTarget, el, isDark, textMeasurer, labelColor)
    }
}

private fun DrawScope.drawGraphCurveDiagram(
    elements: List<DiagramElement>,
    isDark: Boolean,
    textMeasurer: TextMeasurer,
    labelColor: Color
) {
    val origin = Offset(size.width * 0.12f, size.height * 0.78f)
    val xEnd = Offset(size.width * 0.90f, size.height * 0.78f)
    val yTop = Offset(size.width * 0.12f, size.height * 0.16f)
    val axisColor = if (isDark) Color(0xFF8CA09B) else Color(0xFF47524F)

    drawLine(axisColor, origin, xEnd, strokeWidth = 2.dp.toPx())
    drawLine(axisColor, origin, yTop, strokeWidth = 2.dp.toPx())

    val curve = Path().apply {
        moveTo(origin.x, origin.y)
        cubicTo(
            size.width * 0.32f, size.height * 0.76f,
            size.width * 0.36f, size.height * 0.20f,
            size.width * 0.50f, size.height * 0.22f
        )
        cubicTo(
            size.width * 0.64f, size.height * 0.24f,
            size.width * 0.70f, size.height * 0.74f,
            xEnd.x, origin.y - 6.dp.toPx()
        )
    }
    drawPath(curve, color = Color(0xFF3A57D6), style = Stroke(3.dp.toPx(), cap = StrokeCap.Round))

    val pts = listOf(
        Offset(size.width * 0.24f, size.height * 0.68f) to Offset(size.width * 0.22f, size.height * 0.88f),
        Offset(size.width * 0.39f, size.height * 0.35f) to Offset(size.width * 0.26f, size.height * 0.16f),
        Offset(size.width * 0.50f, size.height * 0.22f) to Offset(size.width * 0.54f, size.height * 0.10f),
        Offset(size.width * 0.64f, size.height * 0.42f) to Offset(size.width * 0.78f, size.height * 0.26f),
        Offset(size.width * 0.78f, size.height * 0.70f) to Offset(size.width * 0.78f, size.height * 0.88f),
        Offset(size.width * 0.50f, size.height * 0.78f) to Offset(size.width * 0.50f, size.height * 0.90f)
    )
    elements.take(pts.size).forEachIndexed { i, el ->
        drawPinWithLabel(pts[i].first, pts[i].second, el, isDark, textMeasurer, labelColor)
    }
}

private fun DrawScope.drawPathwayTreeDiagram(
    elements: List<DiagramElement>,
    isDark: Boolean,
    textMeasurer: TextMeasurer,
    labelColor: Color
) {
    val root = Offset(size.width * 0.50f, size.height * 0.20f)
    val leftBranch = Offset(size.width * 0.26f, size.height * 0.52f)
    val rightBranch = Offset(size.width * 0.74f, size.height * 0.52f)
    val leaf1 = Offset(size.width * 0.18f, size.height * 0.80f)
    val leaf2 = Offset(size.width * 0.40f, size.height * 0.80f)
    val leaf3 = Offset(size.width * 0.62f, size.height * 0.80f)
    val leaf4 = Offset(size.width * 0.84f, size.height * 0.80f)

    val branchColor = if (isDark) Color(0xFF7CA79D) else Color(0xFF2E5C53)
    drawLine(branchColor, root, leftBranch, strokeWidth = 2.5.dp.toPx())
    drawLine(branchColor, root, rightBranch, strokeWidth = 2.5.dp.toPx())
    drawLine(branchColor, leftBranch, leaf1, strokeWidth = 2.dp.toPx())
    drawLine(branchColor, leftBranch, leaf2, strokeWidth = 2.dp.toPx())
    drawLine(branchColor, rightBranch, leaf3, strokeWidth = 2.dp.toPx())
    drawLine(branchColor, rightBranch, leaf4, strokeWidth = 2.dp.toPx())

    val anchors = listOf(
        root to Offset(size.width * 0.50f, size.height * 0.08f),
        leftBranch to Offset(size.width * 0.18f, size.height * 0.40f),
        rightBranch to Offset(size.width * 0.82f, size.height * 0.40f),
        leaf1 to Offset(size.width * 0.16f, size.height * 0.92f),
        leaf2 to Offset(size.width * 0.40f, size.height * 0.92f),
        leaf3 to Offset(size.width * 0.68f, size.height * 0.92f)
    )
    elements.take(anchors.size).forEachIndexed { i, el ->
        drawPinWithLabel(anchors[i].first, anchors[i].second, el, isDark, textMeasurer, labelColor)
    }
}

private fun DrawScope.drawSchematicZonesDiagram(
    elements: List<DiagramElement>,
    isDark: Boolean,
    textMeasurer: TextMeasurer,
    labelColor: Color
) {
    val cx = size.width * 0.50f
    val cy = size.height * 0.50f
    val r = minOf(size.width, size.height) * 0.34f

    val quadColors = listOf(
        Color(0xFFD64535),
        Color(0xFF3A57D6),
        Color(0xFF1B804F),
        Color(0xFFC97312)
    )
    quadColors.forEachIndexed { idx, col ->
        drawArc(
            color = col.copy(alpha = if (isDark) 0.25f else 0.16f),
            startAngle = idx * 90f,
            sweepAngle = 90f,
            useCenter = true,
            topLeft = Offset(cx - r, cy - r),
            size = Size(r * 2, r * 2)
        )
    }
    drawCircle(
        color = if (isDark) Color(0xFF9FB4AE) else Color(0xFF28423C),
        radius = r,
        center = Offset(cx, cy),
        style = Stroke(2.dp.toPx())
    )
    drawLine(Color.Gray.copy(alpha = 0.6f), Offset(cx - r, cy), Offset(cx + r, cy), strokeWidth = 1.5.dp.toPx())
    drawLine(Color.Gray.copy(alpha = 0.6f), Offset(cx, cy - r), Offset(cx, cy + r), strokeWidth = 1.5.dp.toPx())

    val anchors = listOf(
        Offset(cx + r * 0.45f, cy - r * 0.45f) to Offset(size.width * 0.82f, size.height * 0.16f),
        Offset(cx - r * 0.45f, cy - r * 0.45f) to Offset(size.width * 0.18f, size.height * 0.16f),
        Offset(cx - r * 0.45f, cy + r * 0.45f) to Offset(size.width * 0.18f, size.height * 0.84f),
        Offset(cx + r * 0.45f, cy + r * 0.45f) to Offset(size.width * 0.82f, size.height * 0.84f),
        Offset(cx, cy) to Offset(size.width * 0.50f, size.height * 0.92f),
        Offset(cx, cy - r * 0.85f) to Offset(size.width * 0.50f, size.height * 0.08f)
    )
    elements.take(anchors.size).forEachIndexed { i, el ->
        drawPinWithLabel(anchors[i].first, anchors[i].second, el, isDark, textMeasurer, labelColor)
    }
}

private fun DrawScope.drawAnatomyOrganDiagram(
    elements: List<DiagramElement>,
    isDark: Boolean,
    textMeasurer: TextMeasurer,
    labelColor: Color
) {
    val cx = size.width * 0.50f
    val cy = size.height * 0.50f
    val rx = size.width * 0.24f
    val ry = size.height * 0.30f

    // Outer structure
    drawOval(
        color = Color(0xFF0E7C7B).copy(alpha = if (isDark) 0.22f else 0.14f),
        topLeft = Offset(cx - rx, cy - ry),
        size = Size(rx * 2, ry * 2)
    )
    drawOval(
        color = Color(0xFF0E7C7B),
        topLeft = Offset(cx - rx, cy - ry),
        size = Size(rx * 2, ry * 2),
        style = Stroke(2.5.dp.toPx())
    )
    // Inner focal region
    drawCircle(
        color = Color(0xFFD9822B).copy(alpha = if (isDark) 0.32f else 0.22f),
        radius = ry * 0.48f,
        center = Offset(cx, cy)
    )
    drawCircle(
        color = Color(0xFFD9822B),
        radius = ry * 0.48f,
        center = Offset(cx, cy),
        style = Stroke(2.dp.toPx())
    )

    val anchors = listOf(
        Offset(cx - rx * 0.72f, cy - ry * 0.45f) to Offset(size.width * 0.16f, size.height * 0.16f),
        Offset(cx + rx * 0.72f, cy - ry * 0.45f) to Offset(size.width * 0.84f, size.height * 0.16f),
        Offset(cx, cy) to Offset(size.width * 0.50f, size.height * 0.08f),
        Offset(cx - rx * 0.65f, cy + ry * 0.45f) to Offset(size.width * 0.16f, size.height * 0.84f),
        Offset(cx + rx * 0.65f, cy + ry * 0.45f) to Offset(size.width * 0.84f, size.height * 0.84f),
        Offset(cx, cy + ry * 0.82f) to Offset(size.width * 0.50f, size.height * 0.92f)
    )
    elements.take(anchors.size).forEachIndexed { i, el ->
        drawPinWithLabel(anchors[i].first, anchors[i].second, el, isDark, textMeasurer, labelColor)
    }
}
