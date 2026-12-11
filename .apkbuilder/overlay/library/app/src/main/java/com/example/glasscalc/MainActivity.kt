package com.example.glasscalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.shapes.Capsule
import io.github.neoruaa.glasmio.core.GlasmioTheme
import io.github.neoruaa.glasmio.glass.GlassEmphasis
import io.github.neoruaa.glasmio.glass.GlassSurface
import io.github.neoruaa.glasmio.glass.GlasmioBackdropHost
import io.github.neoruaa.glasmio.icons.SfIcon
import io.github.neoruaa.glasmio.icons.SfSymbol
import io.github.neoruaa.glasmio.ui.GlasmioBottomSheet
import io.github.neoruaa.glasmio.ui.GlasmioButton
import io.github.neoruaa.glasmio.ui.GlasmioIconButton
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { CalculatorApp() }
    }
}

@Composable
fun CalculatorApp() {
    var dark by remember { mutableStateOf(false) }
    val systemDark = isSystemInDarkTheme()
    var initialised by remember { mutableStateOf(false) }
    if (!initialised) { dark = systemDark; initialised = true }
    val calc = remember { Calc() }
    var showHistory by remember { mutableStateOf(false) }

    // الحاسبة تبقى LTR حتى لو كان النظام عربياً
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        GlasmioTheme(isDark = dark) {
            val colors = GlasmioTheme.colors
            GlasmioBackdropHost(
                modifier = Modifier.fillMaxSize(),
                sampledContent = { Wallpaper(dark) },
                overlayContent = {
                    Column(Modifier.fillMaxSize().safeDrawingPadding().padding(16.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            GlasmioIconButton(onClick = { showHistory = true }) {
                                SfIcon(SfSymbol.Clock, "السجل")
                            }
                            GlasmioIconButton(onClick = { dark = !dark }) {
                                SfIcon(systemName = if (dark) "sun.max.fill" else "moon.fill", contentDescription = "المظهر")
                            }
                        }
                        Display(calc, Modifier.weight(1f))
                        Keypad(calc)
                    }
                    GlasmioBottomSheet(
                        onDismissRequest = { showHistory = false },
                        visible = showHistory,
                        fitContent = true,
                        title = "السجل",
                    ) {
                        Column(Modifier.padding(horizontal = 16.dp).padding(bottom = 16.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically) {
                                Text("السجل", color = colors.content, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                                GlasmioButton(onClick = { calc.history.clear() }) { Text("مسح") }
                            }
                            if (calc.history.isEmpty()) {
                                Text("لا توجد عمليات بعد", color = colors.secondaryContent, fontSize = 16.sp,
                                    textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp))
                            } else {
                                Column(Modifier.heightIn(max = 380.dp).verticalScroll(rememberScrollState())) {
                                    calc.history.toList().forEach { (e, r) ->
                                        Column(
                                            Modifier.fillMaxWidth()
                                                .clickable { calc.loadResult(e, r); showHistory = false }
                                                .padding(vertical = 10.dp),
                                            horizontalAlignment = Alignment.End,
                                        ) {
                                            Text("$e =", color = colors.secondaryContent, fontSize = 15.sp)
                                            Text(fmt(r), color = colors.content, fontSize = 28.sp, fontWeight = FontWeight.Light)
                                        }
                                    }
                                }
                            }
                        }
                    }
                },
            )
        }
    }
}

@Composable
private fun Display(calc: Calc, modifier: Modifier) {
    val colors = GlasmioTheme.colors
    val text = fmt(calc.cur)
    val size = when {
        text.length <= 6 -> 88; text.length <= 8 -> 74; text.length <= 10 -> 60; text.length <= 12 -> 50; else -> 42
    }
    Column(
        modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 12.dp).pointerInput(Unit) {
            var acc = 0f // سحب أفقي على الشاشة = حذف آخر رقم
            detectHorizontalDragGestures(
                onDragStart = { acc = 0f },
                onDragEnd = { if (abs(acc) > 80f) calc.back() },
                onHorizontalDrag = { _, d -> acc += d },
            )
        },
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.End,
    ) {
        Text(calc.exprLine, color = colors.secondaryContent, fontSize = 21.sp, maxLines = 1)
        AnimatedContent(
            targetState = text,
            transitionSpec = {
                (slideInVertically(spring<IntOffset>(dampingRatio = 0.7f, stiffness = 438.649f)) { it / 4 } +
                    fadeIn(tween(120))) togetherWith fadeOut(tween(60))
            },
            label = "display",
        ) { t ->
            Text(t, color = colors.content, fontSize = size.sp, fontWeight = FontWeight.Light,
                maxLines = 1, softWrap = false)
        }
    }
}

@Composable
private fun Keypad(calc: Calc) {
    val rows = listOf(
        listOf("ac", "sign", "pct", "÷"),
        listOf("7", "8", "9", "×"),
        listOf("4", "5", "6", "−"),
        listOf("1", "2", "3", "+"),
    )
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val gap = 12.dp
        val k = (maxWidth - gap * 3) / 4
        Column(verticalArrangement = Arrangement.spacedBy(gap)) {
            rows.forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
                    row.forEach { key ->
                        val label = when (key) { "ac" -> calc.clearLabel; "sign" -> "+/−"; "pct" -> "%"; else -> key }
                        Key(label, Modifier.size(k), prominent = key in OPS,
                            active = key in OPS && calc.fresh && calc.op == key) { calc.press(key) }
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
                Key("0", Modifier.size(k * 2 + gap, k), alignStart = true) { calc.press("0") }
                Key(".", Modifier.size(k)) { calc.press(".") }
                Key("=", Modifier.size(k), prominent = true) { calc.press("=") }
            }
        }
    }
}

@Composable
private fun Key(
    label: String,
    modifier: Modifier,
    prominent: Boolean = false,
    active: Boolean = false,
    alignStart: Boolean = false,
    onClick: () -> Unit,
) {
    val colors = GlasmioTheme.colors
    val textColor by animateColorAsState(
        when { active -> colors.accent; prominent -> Color.White; else -> colors.content }, label = "key")
    GlassSurface(
        modifier = modifier,
        shape = Capsule(),
        emphasis = if (prominent && !active) GlassEmphasis.Prominent else GlassEmphasis.Regular,
        onClick = onClick,
        contentAlignment = if (alignStart) Alignment.CenterStart else Alignment.Center,
    ) {
        Text(label, color = textColor, fontSize = 32.sp, fontWeight = FontWeight.Normal,
            modifier = if (alignStart) Modifier.padding(start = 30.dp) else Modifier)
    }
}

/** خلفية متحركة: الزجاج يقرأ هذه البكسلات ويكسرها. */
@Composable
private fun Wallpaper(dark: Boolean) {
    val t = rememberInfiniteTransition(label = "wall")
    val a by t.animateFloat(0f, 1f,
        infiniteRepeatable(tween(14000, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "a")
    val c1 = if (dark) Color(0x8C3A2BFF) else Color(0xD98EC5FF)
    val c2 = if (dark) Color(0x8CBF5AF2) else Color(0xD9FFB3C7)
    val c3 = if (dark) Color(0x8C0A84FF) else Color(0xD9FFD59A)
    Box(Modifier.fillMaxSize().background(GlasmioTheme.colors.groupedBackground))
    Canvas(Modifier.fillMaxSize()) {
        blob(Offset(size.width * (0.15f + 0.55f * a), size.height * (0.18f + 0.1f * a)), size.minDimension * 0.9f, c1)
        blob(Offset(size.width * (0.9f - 0.5f * a), size.height * (0.55f - 0.15f * a)), size.minDimension * 0.85f, c2)
        blob(Offset(size.width * (0.2f + 0.4f * a), size.height * (0.95f - 0.1f * a)), size.minDimension * 0.9f, c3)
    }
}

private fun DrawScope.blob(center: Offset, r: Float, color: Color) =
    drawCircle(Brush.radialGradient(listOf(color, Color.Transparent), center = center, radius = r), r, center)
