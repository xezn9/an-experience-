# مكتبة Liquid Glass — مستخرجة من Glasmio 0.1.6

> كل ما في هذا المجلد منسوخ حرفياً من مشروع Glasmio (ملفات `.kt` و`.cpp` و`.md` الأصلية).
> ملف الشرح هذا مبني فقط على كود المشروع ووثائقه الداخلية (`docs/backdrop.md` و`docs/native-materials.md` و`README.md` و`docs/components.md`)،
> والأكواد المقتبسة فيه مأخوذة منها كما هي.

---

## 2) المتطلبات (من ملفات `build.gradle.kts` الأصلية)

| العنصر | القيمة |
| --- | --- |
| JDK | 21 |
| compileSdk / minSdk | 37.1 / **31** (Android 12) |
| Android Gradle Plugin | 9.4.1 |
| Kotlin Compose plugin | 2.4.21 |
| NDK / CMake (لكود C++ في `glasmio-glass`) | `27.1.12297006` / `3.22.1` |
| Compose BOM | `2026.09.00` (+ `foundation:1.12.1`, `material3:1.4.0`) |
| مكتبة الأشكال المستمرة | `io.github.kyant0:capsule:2.1.3` (في core) و`io.github.kyant0:shapes:1.2.1` (في glass) |
| رموز SF (تأتي عبر icons) | `io.github.nevodev:sfcompose` بإصدار صارم `0.1.2` |

**دعم إصدارات أندرويد** (من README و backdrop.md):

- **API 31–32 (Android 12/12L):** تغبيش (blur) عادي ومواد أبسط.
- **API 33+:** انكسار AGSL وبقية تأثيرات الـ shaders (`RuntimeShader` / `RenderEffect`).
- **API 36+:** طلاء اختياري عبر `RuntimeXfermode` للدوال التي ترسم مادة مخصصة.

الدالة `supportsLiquidGlassShaders()` في `GlassTokens.kt` تعيد `true` عندما `SDK_INT >= TIRAMISU (33)`.

قاعدة ProGuard المرفقة (`glasmio-glass/consumer-rules.pro`):

```
-keep class io.github.neoruaa.glasmio.glass.LiquidMenuNativeField { *; }
```

## 3) أبسط استخدام

الزجاج لا يرسم شيئاً من نفسه؛ هو **يقرأ بكسلات** من مصدر مسجَّل (backdrop). لذلك يلزم دائماً مضيف `GlasmioBackdropHost`
(أو `GlasmioBackdropProvider`) يقسم الشاشة إلى طبقتين:

- `sampledContent`: الخلفية أو محتوى الصفحة الذي سيُقرأ منه الزجاج.
- `overlayContent`: عناصر الزجاج التي تُرسم فوقه.

كود README الأصلي:

```kotlin
import io.github.neoruaa.glasmio.core.*
import io.github.neoruaa.glasmio.glass.*
import io.github.neoruaa.glasmio.ui.*   // GlasmioSwitch و GlasmioButton وبقية المكوّنات من glasmio-ui

@Composable
fun GreetingScreen() {
    GlasmioTheme {
        val colors = GlasmioTheme.colors
        GlasmioBackdropHost(
            modifier = Modifier.fillMaxSize(),
            sampledContent = {
                Box(Modifier.fillMaxSize().background(colors.groupedBackground))
            },
            overlayContent = {
                var enabled by remember { mutableStateOf(true) }
                Column(Modifier.safeDrawingPadding().padding(24.dp)) {
                    Text("Hello, Glasmio", style = GlasmioTheme.typography.headlineLarge)
                    Spacer(Modifier.height(24.dp))
                    GlasmioSwitch(checked = enabled, onCheckedChange = { enabled = it })
                }
            },
        )
    }
}
```

> `GlasmioSwitch` و`GlasmioButton` موجودان في وحدة `glasmio-ui` (غير مضمّنة هنا لأنها ليست جزءاً من مكتبة الزجاج).
> الذي يعمل بدونها هو `GlassSurface` (الفقرة 5) وكل ما في `glasmio-glass`.

### خلفية بلون واحد

إذا كانت الخلفية لوناً واحداً مرّر `sampledColor` بدل رسمه داخل `sampledContent`:

```kotlin
GlasmioBackdropHost(
    sampledColor = GlasmioTheme.colors.groupedBackground,
    modifier = Modifier.fillMaxSize(),
) {
    // overlayContent
}
```

النتيجة نفسها بصرياً، لكن الزجاج الموجود داخل محتوى يتحرك (scroll) يستطيع إعادة استخدام ما رُسم بدل إعادة الحساب (انظر الفقرة 9).

## 4) قواعد يجب الالتزام بها (منصوص عليها في الوثائق/التعليقات)

1. **لا تضع عناصر الزجاج داخل `sampledContent`.** تعليق الدالة في `GlassBackdrop.kt`: وضعها هناك يجعل الخلفية تقرأ نفسها بشكل متكرر (feedback loop).
2. عناصر الزجاج **تتطلب مضيفاً** حتى مع تفعيل `reduceTransparency`؛ وإلا يرمي `LocalGlassBackdrop` الخطأ: `Glass controls must be hosted by GlasmioBackdropHost or GlasmioBackdropProvider`.
3. في صفحات الـ scroll، `GlasmioPinnedListPage` (وحدة scaffold) تسجل جسم الصفحة منفصلاً عن شريط الأدوات الثابت.
4. كل الأسطح المدوّرة تستخدم `ContinuousRoundedRectangle` (انحناء مستمر كما في iOS) وليس `RoundedCornerShape`.
5. **الأنيميشن:** احتفظ بالـ backdrop بـ `remember` ولا تعيد إنشاءه أثناء الحركة؛ ضع حالة الحركة داخل كتل الرسم/الطبقات (`drawing` / `layer blocks`) ما أمكن.

## 5) `GlassSurface` — السطح الزجاجي الأساسي

التوقيع الفعلي في `GlassSurface.kt` (المعاملات الأهم):

```kotlin
@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    backdrop: Backdrop = LocalGlassBackdrop.current,
    shape: Shape = ContinuousRoundedRectangle(LocalGlassDimensions.current.regularCornerRadius),
    style: GlassSurfaceStyle = LocalGlassSurfaceStyle.current,
    emphasis: GlassEmphasis = GlassEmphasis.Regular,     // Regular | Prominent
    enabled: Boolean = true,
    refractionHeight: Dp = Dp.Unspecified,
    refractionAmount: Dp = Dp.Unspecified,
    sampleBackdrop: Boolean = true,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    contentAlignment: Alignment = Alignment.Center,
    material: NavigationGlassMaterial? = null,
    frostRadius: Dp? = null,
    preserveBackdropColors: Boolean = false,
    content: @Composable BoxScope.() -> Unit,
    /* + معاملات الحركة والـ press highlight والـ morph ... انظر الملف */
)
```

مثال:

```kotlin
GlassSurface(
    material = NavigationGlassMaterial.RegularSmall,
    shape = ContinuousRoundedRectangle(26.dp),
    onClick = { /* ... */ },
) {
    Text("Glass")
}
```

### المواد (`NavigationGlassMaterial`) — القيم من `NavigationGlassMaterial.kt`

| المادة | frost (blur) | نصف قطر الظل | شفافية ظل الفاتح / الداكن | `nativeLightIntensity` |
| --- | --- | --- | --- | --- |
| `RegularSmall` | 5 dp | 4 dp | 0.04 / 0.04 | 0.25 |
| `RegularMedium` | 5 dp | 24 dp | 0.6 / 0.6 | 0.25 |
| `RegularLarge` | 5 dp | 24 dp | 0.6 / 0.6 | 0.25 |
| `Clear` | 0.75 dp | 0 | 0 / 0 | 0.4 |

(إزاحة الظل العمودية `shadowOffsetY` = 8 dp لكل المواد.)

الاستخدام المقصود حسب `backdrop.md`: **Medium** للقوائم والتنبيهات، **Large** للـ sheets، **Clear** يُبقي مزيداً من الخلفية ظاهراً.

### وصفات الوجه (Face) المسجّلة من النظام الأصلي (`docs/native-materials.md`)

| الوصفة | Blur | Saturation | Black / White | White fill alpha | Max luma |
| --- | --- | --- | --- | --- | --- |
| Regular — فاتح | 5 | 1.2 | 0.4 / 1.03 | 0.2 | 1 |
| Regular — داكن صغير | 5 | 1.3 | 0.125 / 1.125 | 0 | 0.6 |
| Regular — داكن كبير | 5 | 1.3 | 0.125 / 1.125 | 0 | 0.35 |
| Clear | 0.75 | 1.06 | 0.125 / 1.08 | 0 | 1 |

ترتيب المعالجة الموصوف في الوثيقة: refraction داخلي ← blur fill ← refraction خارجي ← maximum-luma و face matrix ← تغطية الشكل والظل والحلقة ← stroke ← tint ← الإضاءة العلوية (highlight).

## 6) خيارات المظهر `GlassAppearance` (من `GlassTokens.kt` + `backdrop.md`)

```kotlin
GlasmioTheme(
    appearance = GlassAppearance(
        liquidGlassEnabled = true,      // الانكسار السائل
        reduceTransparency = false,     // true: أسطح معتمة مقروءة بدون backdrop/refraction
        adaptiveColorScheme = false,    // true: كل سطح يحدد فاتح/داكن من الخلفية التي تحته
        glassDiffusion = 0.5f,          // 0..1 من Clear إلى Tinted (0.5 = الافتراضي الأصلي)
    ),
) { /* ... */ }
```

| الإعداد | النتيجة |
| --- | --- |
| `liquidGlassEnabled = false` | يبقى التغبيش، وتُزال الـ refraction |
| `reduceTransparency = true` | أسطح معتمة، بلا backdrop ولا refraction |
| `adaptiveColorScheme = true` | تحديد وصفة الفاتح/الداكن من لمعان الخلفية مع hysteresis؛ الافتراضي `false` |

القراءة المتكيفة: حد أقصى 30 Hz، ونطاقات hysteresis الافتراضية `[0.2, 0.5]` في بيئة فاتحة و`[0.6, 0.9]` في داكنة، ويمكن تخصيصها بـ `LocalGlassAdaptiveLuminanceRange`:

```kotlin
CompositionLocalProvider(LocalGlassAdaptiveLuminanceRange provides (0.2f..0.5f)) {
    GlassSurface { /* content */ }
}
```

## 7) مصادر خلفية موجودة مسبقاً

إذا كان تطبيقك يملك `LayerBackdrop` مسبقاً استخدم `GlasmioBackdropProvider`، والتسجيل والتتبع **معاً** على نفس الطبقة:

```kotlin
val pageBackdrop = rememberLayerBackdrop()   // io.github.neoruaa.glasmio.glass.render.backdrops
Box(
    Modifier
        .fillMaxSize()
        .glassBackdropSource(pageBackdrop)
        .trackBackdropPosition(pageBackdrop),
) {
    Text("Recorded page content")
}
```

## 8) النوافذ المنفصلة (Dialog / Sheet) والتنبيهات

نوافذ Android المنفصلة لها Compose owner مختلف، لذلك المكوّنات المنبثقة تستخدم `rememberCrossWindowBackdrop` لتحويل الإحداثيات عبر الشاشة.
إذا أردت أن يقرأ تنبيه/ورقة **الصفحة المرسومة بعناصرها** (لا الخلفية فقط) سجّل طبقة ثانية ومرّرها إلى `LocalBlurBackdrop` فقط (مثال `backdrop.md` الأصلي):

```kotlin
GlasmioBackdropHost(
    sampledColor = GlasmioTheme.colors.groupedBackground,
    modifier = Modifier.fillMaxSize(),
    overlayContent = {
        val pageBackdrop = rememberLayerBackdrop()
        CompositionLocalProvider(LocalBlurBackdrop provides pageBackdrop) {
            Box(
                Modifier.fillMaxSize()
                    .glassBackdropSource(pageBackdrop)
                    .trackBackdropPosition(pageBackdrop),
            ) {
                GlasmioButton(onClick = onShowAlert) { Text("Show alert") }
            }
            GlasmioAlertDialog(
                visible = showAlert,
                title = "Ready",
                message = "The alert samples the page below.",
                onDismissRequest = onDismissAlert,
            )
        }
    },
)
```

التنبيه يبقى **خارج** تسجيل الصفحة.

## 9) الأداء ودورة الحياة (من `backdrop.md`)

- `rememberSharedGlassBackdrop` تشارك مناطق الصفحة بين عدة مستهلكين للزجاج.
- `rememberRasterizedBackdrop` تنشئ مصدراً مسطحاً حياً وتزيل الـ listener عند نهاية الـ composition.
- استخدمها فقط عندما يتطلبها تسلسل العناصر؛ المضيف القياسي يكفي لشاشة بسيطة.
- مواد الـ navigation تخفض دقة التقاط الـ backdrop حسب حجم السطح (`SamplingPolicy.kt`: المدعوم من 1/4× إلى 1×)، بينما يُرسم الشكل والحواف والظل والإضاءة بدقة الجهاز الكاملة؛ النص لا يتأثر.
- مع `sampledColor`: الزجاج الذي يتحرك مع مصدره (عناصر داخل محتوى متمرر) يحتفظ بنتيجته المرسومة؛ زجاج الـ header فوق محتوى يتمرر يُعاد رسمه كل إطار.
- يجب إبقاء حدود الرسم النهائي مستطيلة (لا تقصّها بـ shape clip) وإلا يضيع الـ contour والظل؛ وبدونها قد يخصص الفلتر texture بحجم الشاشة.

## 10) عدسات التحكم (Control lenses)

المفتاح (switch) والـ slider والـ segmented والـ tab يستخدمون برنامج عدسة منفصل عن `GlassSurface` (`NativeControlLens.kt` ← `nativeControlLens(..., liftedContent = source)`):

| الدور | نمط UIKit | زيغ الألوان للمقدمة (lifted) | مصدر المحتوى المرفوع |
| --- | --- | --- | --- |
| Switch thumb | 0, Small | 0 | لا يوجد |
| Slider thumb | 0, Small | 0 | لا يوجد |
| Segmented indicator | 1, Large | الارتفاع / 19 | صف النصوص الشفاف كاملاً |
| Tab indicator | 1, Large | الارتفاع / 19 | صف المحتوى المحدد |

قواعد مهمة (backdrop.md): سجّل تسجيل الـ glyph منفصلاً عن مستوى الخلفية الطبيعي؛ دمجهما في الخلفية المُقرأة يضاعف المحتوى ويغيّر الانكسار.

## 11) التنقّل السفلي والبحث العائم

`BottomNavigationContact.kt`: يجب إبقاء شريط التنقل وعنصر البحث العائم داخل **حاوية `BottomNavigationContact` واحدة**؛ فهي التي تملك مادة الزجاج أثناء انفصال العنصرين ودمج حدودهما. الدمج يستخدم اتحاد CASDF بستة نقاط يعتمد على حقل مسافة تحليلي واحد (انظر `NavigationNativeUnion.kt` و`NavigationContactField.kt`).

## 12) تغبيش تدريجي لحواف التمرير

في `ProgressiveBackdropBlur.kt`:

- `Modifier.progressiveBlurBackdrop(...)` (ثلاث صيغ)
- `BackdropEffectScope.progressiveBackdropBlur(...)`
- `Modifier.scrollEdgeContentFade(...)`

## 13) القوائم السائلة (Liquid menu morph)

ملفات `LiquidMenuMorphSurface.kt` و`LiquidMenuMorphMotion.kt` و`LiquidMenuContour.kt` و`LiquidMenuNativeField.kt` و`cpp/liquid_menu_sdf.cpp`:
زر ينقلب إلى قائمة بحركة سائلة بين قطرتين تُدمجان في حقل بصري واحد. الجزء الحركي مشروح في ملف `3-animations/ANIMATIONS.md`.
الحقل العددي له مسار native (C++) ونسخة Kotlin مرجعية تستخدمها الاختبارات المحلية (تعليق `LiquidMenuNativeField.kt`).

## 14) خريطة الملفات في `glasmio-glass`

| الملف | الوظيفة (من التعليق الأول أو اسم الملف) |
| --- | --- |
| `GlassBackdrop.kt` | `GlasmioBackdropHost` / `GlasmioBackdropProvider` / `glassBackdropSource` / `trackBackdropPosition` / `rememberCrossWindowBackdrop` / `rememberSharedGlassBackdrop` / `rememberRasterizedBackdrop` |
| `GlassSurface.kt` | `GlassSurface` وحركات الضغط والظلال والخلفيات |
| `NavigationGlassMaterial.kt` | المواد الأربع (RegularSmall/Medium/Large/Clear) |
| `NavigationMaterialRenderer.kt` | معالجة ألوان المادة (مستقلة عن الشكل والعيّنة) |
| `NavigationGlassFilter.kt` + `NativeGlassMipPyramid.kt` | مرشح الزجاج وهرم الـ mip للتغبيش |
| `NativeGlassCompletion.kt` | إكمال المادة المعروفة بـ RuntimeShader بدقة كاملة |
| `NavigationContactField.kt` / `NavigationContactRefraction.kt` / `NavigationNativeUnion.kt` | دمج حدود عنصرين زجاجيين |
| `NavigationInnerShadows.kt` / `NavigationDropShadow.kt` / `NavigationShadowLift.kt` | الظلال الداخلية والخارجية |
| `NativeControlLens.kt` / `NativeControlLensOptics.kt` / `NativeControlGlass.kt` | عدسات المفاتيح والـ sliders والـ tabs |
| `PressHighlightRenderer.kt` / `InteractiveHighlight.kt` | توهج الضغط |
| `ProgressiveBackdropBlur.kt` / `AnimatedBlurEffect.kt` | تغبيش تدريجي / تغبيش متحرك |
| `SidebarGlassFilter.kt` | مادة الشريط الجانبي |
| `SheetBackdropRenderer.kt` / `SettledBackdrop.kt` | خلفية الـ sheet (التغبيش وحده بدقة مخفضة) |
| `DetachedBackdropCapture.kt` / `DetachedSharedBackdrop.kt` | التقاط خلفية عبر النوافذ |
| `IosToolbarActionGroup.kt` / `BottomNavigationContact.kt` | مجموعات أزرار الأدوات والتنقل السفلي |
| `render/` | بنية الالتقاط والتأثيرات (Backdrop, DrawBackdropModifier, effects/, highlight/, optics/, shadow/ ...) |
| `cpp/liquid_menu_sdf.cpp` | حقل المسافة العددي للقائمة السائلة |

## 15) التراخيص (مهم قبل الاستخدام)

- كود Glasmio: **Apache-2.0**، حقوق NEORUAA 2026 (ملف `LICENSE`).
- مجلد `render/` مقتبس في معظمه من **AndroidLiquidGlass 2.0.1 — Kyant** (Apache-2.0)؛ نصها في `render/LICENSE-AndroidLiquidGlass.txt` والتعديلات في `render/NOTICE.md`. وهناك أيضاً `resources/META-INF/Glasmio-Capture-*.txt`.
- مكتبات الأشكال (`capsule`, `shapes`) تبقى اعتماديات منفصلة بتراخيصها.
- المشروع يذكر أن القيم المأخوذة من iOS هي إعادة بناء مستقلة ولا يشغّل ثنائيات Metal الخاصة بـ Apple.
