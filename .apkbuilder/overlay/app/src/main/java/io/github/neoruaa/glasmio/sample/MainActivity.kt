package io.github.neoruaa.glasmio.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.neoruaa.glasmio.core.*
import io.github.neoruaa.glasmio.glass.*
import io.github.neoruaa.glasmio.icons.*
import io.github.neoruaa.glasmio.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { HomeApp() }
    }
}

private class Device(val name: String, val room: Int, start: Boolean = false) {
    var on by mutableStateOf(start)
    var level by mutableFloatStateOf(0.7f)
}

private val rooms = listOf(0 to "الكل", 1 to "الصالة", 2 to "النوم", 3 to "المطبخ")

@Composable
private fun HomeApp() {
    val systemDark = isSystemInDarkTheme()
    var dark by remember { mutableStateOf(systemDark) }
    var diffusion by remember { mutableFloatStateOf(GlassAppearance().glassDiffusion) }
    var tab by remember { mutableIntStateOf(0) }
    var room by remember { mutableIntStateOf(0) }
    val devices = remember {
        mutableStateListOf(
            Device("ضوء السقف", 1, true), Device("التلفاز", 1), Device("المكيف", 2, true),
            Device("مصباح السرير", 2), Device("الثلاجة", 3, true), Device("القهوة", 3),
        )
    }
    var picked by remember { mutableStateOf(devices.first()) }
    var sheet by remember { mutableStateOf(false) }
    var adding by remember { mutableStateOf(false) }
    var confirmOff by remember { mutableStateOf(false) }
    var menu by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf(TextFieldValue()) }

    GlasmioTheme(isDark = dark, appearance = GlassAppearance(glassDiffusion = diffusion)) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            val ink = LocalGlassColors.current.content
            val glow by animateFloatAsState(
                0.25f + 0.65f * devices.count { it.on } / devices.size, tween(700), label = "glow",
            )
            val top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 12.dp
            val padding = PaddingValues(start = 16.dp, end = 16.dp, top = top, bottom = 120.dp)
            val spacing = Arrangement.spacedBy(14.dp)

            GlasmioBackdropHost(
                modifier = Modifier.fillMaxSize(),
                sampledContent = {
                    GlasmioBackdropHost(
                        modifier = Modifier.fillMaxSize(),
                        sampledContent = {
                            // خلفية متوهجة يزيد ضوؤها مع عدد الأجهزة الشغالة
                            Canvas(Modifier.fillMaxSize()) {
                                drawRect(if (dark) Color(0xFF080A16) else Color(0xFFE9ECF8))
                                fun blob(c: Color, x: Float, y: Float) {
                                    val center = Offset(size.width * x, size.height * y)
                                    val r = size.width * 0.8f
                                    drawCircle(Brush.radialGradient(listOf(c.copy(alpha = glow), Color.Transparent), center, r), r, center)
                                }
                                blob(Color(0xFFFF9F43), 0.9f, 0.12f)
                                blob(Color(0xFF7B5CFF), 0.05f, 0.45f)
                                blob(Color(0xFF00C2A8), 0.8f, 0.82f)
                            }
                        },
                        overlayContent = {
                            when (tab) {
                                0 -> LazyColumn(Modifier.fillMaxSize(), contentPadding = padding, verticalArrangement = spacing) {
                                    item {
                                        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                                            Title("بيتي")
                                            GlasmioMenu(
                                                expanded = menu, onExpandedChange = { menu = it }, itemCount = 3,
                                                anchor = { open -> GlasmioButton(open) { Text("•••") } },
                                            ) { backdrop, close ->
                                                GlasmioMenuItem("إضافة جهاز", { close(); adding = true }, systemName = "plus", backdrop = backdrop)
                                                GlasmioMenuItem("تشغيل الكل", { close(); devices.forEach { it.on = true } }, systemName = "bolt.fill", backdrop = backdrop)
                                                GlasmioMenuItem("إطفاء الكل", { close(); confirmOff = true }, destructive = true, systemName = "power", backdrop = backdrop)
                                            }
                                        }
                                    }
                                    item { GlasmioSegmentedControl(rooms, room, { room = it }, Modifier.fillMaxWidth()) }
                                    items(devices.filter { room == 0 || it.room == room }.chunked(2).size) { row ->
                                        val pair = devices.filter { room == 0 || it.room == room }.chunked(2)[row]
                                        Row(horizontalArrangement = spacing) {
                                            pair.forEach { d ->
                                                GlassSurface(
                                                    Modifier.weight(1f).height(130.dp),
                                                    onClick = { d.on = !d.on },
                                                    onLongClick = { picked = d; sheet = true },
                                                ) {
                                                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                                        Text(d.name, color = ink, fontWeight = FontWeight.SemiBold)
                                                        Text(if (d.on) "شغال ${(d.level * 100).toInt()}%" else "طافي", color = ink.copy(alpha = 0.65f))
                                                        GlasmioSwitch(d.on, { d.on = it })
                                                    }
                                                }
                                            }
                                            if (pair.size == 1) Spacer(Modifier.weight(1f))
                                        }
                                    }
                                    item { Text("اضغط مطولاً على الجهاز للتحكم بقوته", color = ink.copy(alpha = 0.6f)) }
                                }
                                1 -> LazyColumn(Modifier.fillMaxSize(), contentPadding = padding, verticalArrangement = spacing) {
                                    item { Title("المشاهد") }
                                    val scenes = listOf("صباح الخير" to 1f, "سينما" to 0.25f, "وقت النوم" to 0f)
                                    items(scenes.size) { i ->
                                        val (label, level) = scenes[i]
                                        GlassSurface(
                                            Modifier.fillMaxWidth().height(96.dp),
                                            onClick = { devices.forEach { it.on = level > 0f; if (level > 0f) it.level = level } },
                                        ) { Text(label, color = ink, fontSize = 22.sp, fontWeight = FontWeight.Bold) }
                                    }
                                }
                                else -> Column(Modifier.fillMaxSize().padding(padding), verticalArrangement = spacing) {
                                    Title("الإعدادات")
                                    GlasmioCard(Modifier.fillMaxWidth()) {
                                        Column(Modifier.padding(16.dp), verticalArrangement = spacing) {
                                            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                                                Text("الوضع الداكن", color = ink)
                                                GlasmioSwitch(dark, { dark = it })
                                            }
                                            Text("ضبابية الزجاج", color = ink)
                                            GlasmioSlider(diffusion, { diffusion = it }, Modifier.fillMaxWidth())
                                        }
                                    }
                                }
                            }
                        },
                    )
                },
                overlayContent = {
                    val expanded = remember { mutableStateOf(0f) }
                    GlasmioNavigationBar(
                        items = listOf(
                            GlasmioTabItem(0, "البيت", SfSymbol.House),
                            GlasmioTabItem(1, "المشاهد", SfSymbol.Layers),
                            GlasmioTabItem(2, "الإعدادات", SfSymbol.Gearshape),
                        ),
                        selectedKey = tab,
                        onSelected = { tab = it },
                        onExpand = {},
                        compactProgress = expanded,
                        compactSize = 48.dp,
                        modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding()
                            .padding(horizontal = 24.dp, vertical = 8.dp),
                    )
                    GlasmioBottomSheet(visible = sheet, fitContent = true, onDismissRequest = { sheet = false }) {
                        Column(Modifier.fillMaxWidth().padding(24.dp), verticalArrangement = spacing) {
                            Text(picked.name, color = ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            GlasmioSwitch(picked.on, { picked.on = it })
                            Text("القوة ${(picked.level * 100).toInt()}%", color = ink)
                            GlasmioSlider(picked.level, { picked.level = it }, Modifier.fillMaxWidth())
                            GlasmioButton({ sheet = false }, Modifier.fillMaxWidth()) { Text("تم") }
                        }
                    }
                    GlasmioAlertDialog(
                        visible = adding,
                        onDismissRequest = { adding = false },
                        title = "جهاز جديد",
                        buttons = listOf(
                            GlasmioAlertButtonSpec("إلغاء", { adding = false }, GlasmioAlertButtonRole.Cancel),
                            GlasmioAlertButtonSpec("إضافة", {
                                devices.add(Device(name.text.trim(), room.coerceAtLeast(1)))
                                name = TextFieldValue()
                                adding = false
                            }, enabled = name.text.isNotBlank()),
                        ),
                    ) {
                        GlasmioAlertFieldGroup { GlasmioAlertTextField(name, { name = it }, "اسم الجهاز") }
                    }
                    GlasmioAlertDialog(
                        visible = confirmOff,
                        onDismissRequest = { confirmOff = false },
                        title = "إطفاء كل الأجهزة؟",
                        buttons = listOf(
                            GlasmioAlertButtonSpec("إلغاء", { confirmOff = false }, GlasmioAlertButtonRole.Cancel),
                            GlasmioAlertButtonSpec("إطفاء", { devices.forEach { it.on = false }; confirmOff = false }),
                        ),
                    )
                },
            )
        }
    }
}

@Composable
private fun Title(text: String) =
    Text(text, color = LocalGlassColors.current.content, fontSize = 34.sp, fontWeight = FontWeight.Bold)
