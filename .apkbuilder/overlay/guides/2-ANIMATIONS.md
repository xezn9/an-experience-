# أنيميشنات Glasmio — كل الحركات الموجودة في التطبيق وشرح كل واحدة

> الأرقام في هذا الشرح كلها مأخوذة من كود هذه الملفات ومن وثائق المشروع في `docs/` (وهي مرجعها إعادة هندسة سلوك iOS 27).
> لا يوجد في المشروع وحدة اسمها "animations"؛ الحركات موزعة على الوحدات الثلاث، وهذا الملف يجمعها كلها.

## 0) كيف تقرأ الأرقام

- **Spring (ζ / response)**: `ζ` نسبة التخميد، و`response` زمن الدورة بالثواني. التحويل إلى Compose (كتلة = 1):
  `stiffness = (2π / response)²`. أمثلة موجودة في الكود: 0.3 s ← 438.649، 0.4 s ← 246.74، 0.5 s ← 157.91367، 0.1 s ← 3947.8418.
- **SwiftUI Spring(duration, bounce)**: تُحوَّل في `HeaderSpring`: `omega = 2π / duration`، و`damping = 1 - bounce` إن كان bounce ≥ 0.
- `ζ = 1` ← تخميد حرج (بدون ارتداد).
- كثير من الأصناف `internal` (مثل `IosAlertMotion` و`IosSheetMotion` و`MenuPanelMotion` و`NavigationTabMotion` و`MessageContextMotion` و`HeaderSpring` و`TabSidebarMotion`).
  لا يمكن استدعاؤها من خارج وحدتها، لذلك الطريقة العملية: **انسخ الملف** (والملفات التي يعتمد عليها) داخل وحدتك أو غيّر `internal` إلى `public`.
  الأصناف العامة (`public`) أهمها: `LiquidMenuMorphMotion`, `LiquidMenuSpring`/`LiquidMenuSpringSpec`, `DampedDragAnimation`, `InteractiveHighlight`, `GlasmioLoupeMotion`, `GlasmioSheetDefaults`, `GlasmioSearchTransition`, `GlasmioNavigationScrollState`, `Modifier.pullToRefreshRebound`, `iosTransitionSpec` / `iosPopTransitionSpec`.
- الحركة الافتراضية العامة للمكتبة (`GlasmioMotion` في `GlasmioTheme.kt`): `spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessLow)`. وتنص التعليق: *الحركات المتخصصة المنقولة تحتفظ بفيزيائها المرجعية*.

## 1) فهرس سريع

| # | الحركة | الملف الرئيسي |
| --- | --- | --- |
| 1 | توهج الضغط (Press glow / flex) | `glass/InteractiveHighlight.kt`, `glass/PressHighlightRenderer.kt` |
| 2 | رفع/إنزال عدسة التحكم (Switch/Slider/Segmented/Tab) | `glass/DampedDragAnimation.kt` |
| 3 | تغبيش متحرك | `glass/AnimatedBlurEffect.kt` |
| 4 | تحويل الزر إلى قائمة سائلة (Liquid morph) | `glass/LiquidMenuMorphMotion.kt` (+ `LiquidMenuMorphSurface.kt`, `LiquidMenuContour.kt`) |
| 5 | تحويل مجموعة أزرار الشريط (Merged ↔ Separated) | `glass/IosToolbarActionGroup.kt` |
| 6 | القائمة المنسدلة (Dropdown/Pop-up) | `ui/IosMenus.kt`, `ui/IosAnchoredPresentations.kt` |
| 7 | تشوّه لوحة القائمة أثناء السحب (Panel flex) | `ui/MenuPanelMotion.kt` |
| 8 | تظليل العنصر المحدد أثناء السحب فوق القائمة | `ui/MenuDragTargets.kt` |
| 9 | القوائم المتتالية (Cascading submenu) | `ui/IosCascadingMenu.kt` |
| 10 | حركة التنبيه (Alert) | `ui/IosAlertMotion.kt` |
| 11 | الـ Sheet (التقديم + السحب + الـ detents) | `ui/IosSheetMotion.kt`, `scaffold/SheetMotion.kt`, `scaffold/BottomSheetState.kt` |
| 12 | قائمة الرسالة وشريط التفاعلات (Tapback) | `ui/MessageContextMotion.kt`, `ui/GlasmioMessageContextMenu.kt` |
| 13 | عدسة تكبير المؤشر (Loupe) | `ui/IosLoupeMotion.kt`, `ui/IosMagnifier.kt` |
| 14 | شريط تحرير النص (Text selection toolbar) | `ui/IosTextSelection.kt` |
| 15 | مؤشر التبويب السائل (Tab bar) | `ui/NavigationTabMotion.kt`, `ui/GlasmioTabBar.kt`, `ui/GlassBottomBar.kt` |
| 16 | البحث (Search bar / Search transition) | `ui/GlassSearchBar.kt`, `scaffold/GlasmioSearchTransition.kt` |
| 17 | الانتقال بين الصفحات (Push/Pop + Parallax) | `scaffold/navigation/IosNavigationMotion.kt`, `GlasmioNavDisplay.kt` |
| 18 | السحب للرجوع (Swipe back) | `scaffold/navigation/IosSwipeBack.kt` |
| 19 | عناوين الصفحة وأزرار الـ Header (Header morph) | `scaffold/HeaderMotion.kt`, `scaffold/navigation/GlasmioNavHeaderMotion.kt` |
| 20 | انكماش شريط التنقل مع التمرير | `scaffold/GlasmioNavigationScrollState.kt` |
| 21 | الشريط الجانبي ↔ التبويبات (Sidebar morph) | `scaffold/TabSidebarMotion.kt`, `ui/GlasmioSidebarMorphSurface.kt` |
| 22 | السحب للتحديث (Pull to refresh) | `scaffold/PullToRefreshRebound.kt`, `scaffold/GlasmioPullToRefreshBox.kt` |
| 23 | شريط التمرير العمودي | `scaffold/GlasmioVerticalScrollBar.kt` |
| 24 | ألوان تحديد الأجزاء (Segmented press) | `ui/GlassControls.kt` |

---

## 2) المستوى الزجاجي (`glasmio-glass`)

### 1 — توهج الضغط (Press glow)
**الملفات:** `InteractiveHighlight.kt`, `PressHighlightRenderer.kt`
ما يحدث عند لمس عنصر زجاجي: توهج دائري يتبع الإصبع ("LittleGlow") وإضاءة تغطي السطح.

| القناة | القيمة (من الكود) |
| --- | --- |
| ظهور التوهج `glowProgress` | spring ζ=1، stiffness 3947.8418 ⇒ response **0.1 s** |
| تلاشي التوهج / التبدد `dissipation` | spring ζ=1، stiffness 157.91367 ⇒ response **0.5 s** |
| موضع التوهج (تتبع الإصبع) | spring ζ=0.5، stiffness 300 (`pressHighlightSpring()`) |

من `docs/native-materials.md`: زر 140×50 pt يرتفع نحو **1.10985×** (يطابق لقطة الجهاز)، والـ LittleGlow يتمدد إلى **4×** مع التلاشي، وتتبع الموضع بنابض منفصل **0.15 s**. وتأثير اللمس هذا يُضاف **بعد** المادة والـ tint وقبل المحتوى.

### 2 — عدسة التحكم: الرفع والإنزال (Lift / Unlift)
**الملف:** `DampedDragAnimation.kt` — الصنف العام `DampedDragAnimation` (يدير القيمة والسرعة والضغط والمقياس X/Y).

| العنصر | الرفع (Lift) | الإنزال (Unlift) |
| --- | --- | --- |
| مقبض Switch / Slider | ζ 0.625 / stiffness 541.54208 (≈ response 0.27 s) | ζ 0.7 / stiffness 157.91367 (≈ 0.5 s) |
| Segmented / Tab indicator | ζ 1 / stiffness 631.65468 (≈ 0.25 s) | ζ 1 / stiffness 631.65468 |

قيم افتراضية عند عدم تحديد نمط عدسة: القيمة spring(1, 1000)، والسرعة spring(0.5, 300)، والضغط spring(1, 1000)، والمقياس X spring(0.6, 250) وY spring(0.7, 250).
ملاحظات من الكود والوثيقة: «زمن التعليق» `0.22 s` هو **حد أدنى لعمر الحالة المرفوعة** منذ بدء الرفع (النقرة القصيرة تكمله، والضغط الأطول يطلق فوراً). ارتداد الـ spring الصغير محفوظ. الرفع يغيّر حدود العدسة الفعلية (مثلاً مقبض 37×24 يصل إلى 58×38.33)، ولا يكبّر البرنامج البصري كله.

### 3 — التغبيش المتحرك (Animated blur)
**الملف:** `AnimatedBlurEffect.kt` — `createAnimatedBlurRenderEffect(...)` و`createAnimatedBlurComposeRenderEffect(...)`.
shader واحد ثابت الحلقة (Gaussian منفصل أفقي/عمودي) يخدم كل قيم نصف القطر، ليتجنب تحميم أنابيب Skia/Vulkan لكل نصف قطر أثناء "كنس" التغبيش. نص التعليق: يجب تطبيقه فقط على `GraphicsLayer` مقصوص (`clip = true`) وحدوده تشمل هالة التغبيش، وإلا تُنشأ textures بحجم النافذة كلها. أقصى sigma لتمرير واحد 16، ويمكن ربط تمريرتين (sigma/√2) حتى ≈22.6px.

### 4 — القائمة السائلة (Liquid menu morph)
**الملفات:** `LiquidMenuMorphMotion.kt` (الحركة) + `LiquidMenuMorphSurface.kt` (الرسم) + `LiquidMenuContour.kt` + `LiquidMenuNativeField.kt` + `cpp/liquid_menu_sdf.cpp`.
الزر يتحول إلى قائمة بشكل سائل: شكلان ("قطرتان") يُدمجان في حقل بصري واحد ثم يعود الدمج عند الإغلاق. المرجع (تعليق الصنف): *AnimationKit V2، ودالة الهندسة تطبق `withSpeed(0.7)` فتضرب response كل قناة بـ 0.7 مع الاحتفاظ بسرعتها الحية*.

القنوات (damping ζ / response بعد ضرب الـ 0.7) من `companion object`:

| القناة | ζ | response الأصلي | الفعلي (×0.7) |
| --- | --- | --- | --- |
| Collapse (الانهيار) | 1 | 0.3 | 0.21 s |
| Eject (الانبثاق) / Correction | 0.75 | 0.5 | 0.35 s |
| Kick | 1 | 0.2 | 0.14 s |
| BlurIn | 1 | 0.3 | 0.21 s |
| BlurOut | 0.8 | 0.45 | 0.315 s |
| LensOn | 1 | 0.2 | 0.14 s |
| EjectLensOff | 1 | 0.6 | 0.42 s |
| AbsorbLensOff | 1 | 0.4 | 0.28 s |
| Absorb (الامتصاص) | 0.8 | 0.7 | 0.49 s |
| AbsorbSmoothing | 1 | 0.1 | 0.07 s |
| SmoothingRelease | 1 | 0.6 | 0.42 s |
| `GlassExpansionSpring` (عام) | 0.7 | 0.5 | — |

تأخيرات (×0.7): CorrectionDelay 0.1، SmoothingReleaseDelay 0.3، EjectOpticalReleaseDelay 0.12، AbsorbOpticalReleaseDelay 0.1، AbsorbEjecteeUnkickDelay 0.1، AbsorbSourceUnkickDelay 0.15، AbsorbSmoothingReleaseDelay 0.1.
سلوك مهم (تعليقات الكود): المقاطعة **لا تعيد ضبط القيم أو السرعات** (يعاد توجيه كل القنوات الحية)، والإغلاق إن اختفى الزر الأصلي يتم **بدون استعادة بكسلات المقدمة**، وتغيير حجم الوجهة أثناء الحركة لا يعيد تشغيل eject/blur/lens.
المرجع في `docs/dropdown-motion.md`: إعدادات V2 الحية لزر Pop-up على جهاز حقيقي: eject 0.75/0.5، absorb 0.8/0.7، blur-in 1/0.3، blur-out 0.8/0.45 (ζ/response)، والسرعة 0.7.

### 5 — تحويل مجموعة أزرار الشريط (Merged ↔ Separated)
**الملف:** `IosToolbarActionGroup.kt` — `GlasmioToolbarActionGroup`.
`animateFloatAsState` بنابض ζ=0.75 / stiffness 228.125102، وتعليق الكود: *تجاوز UIKit للـ `.toolbar`: `Spring(duration: .416, bounce: .25)`*. الحفاظ على سرعة النابض عند تغيير النمط أثناء الحركة، وتحتفظ المادة المشتركة بالزجاج حتى الاستقرار. عتبة الانفصال `ToolbarDetachProgress = 0.8f`.

---

## 3) مستوى المكوّنات (`glasmio-ui`)

### 6 — القائمة المنسدلة (Dropdown / Pop-up)
**الملف:** `IosMenus.kt` (+ `IosAnchoredPresentations.kt`).
نابض التشكّل `DropdownMorphSpring`: ζ=0.8، stiffness 438.64908 (response **0.3 s**، وحدة كتلة)، بتعليق: *AnimationKit `MorphAnimationSettings.liquidMorph` يكرر نابض المحتوى هذا على العرض والارتفاع والموضع والـ transform*. شفافية القائمة: ظهور `tween(120)` وتلاشٍ `tween(300)`. في `docs/dropdown-motion.md`: الإغلاق ينتهي بمقياس 0.2 وشفافية صفر (على حاوية القائمة لا على المحتوى)، والظل المصدر يتلاشى نحو ظل القائمة ثم يعود قبل كشف الزر الحي.

### 7 — تشوّه لوحة القائمة أثناء السحب (`MenuPanelFlex`)
**الملف:** `MenuPanelMotion.kt` — القنوات `scaleX/scaleY/translationX/translationY`:

| الحالة | ζ | response |
| --- | --- | --- |
| تتبع الإصبع (`TrackingSpring`) | 0.5 | 0.15 s |
| الإفلات (`ReleaseSpring`) | 0.5 | 0.60 s |
| تتبع عمودي (`PulseSpring`) | 0.548 | 0.574 s |

مع دفعة إعادة توجيه `RetargetImpulse = 0.016` (تعليق: *AnimationKit تضيف stiffness × فرق الهدف × 16ms للسرعة*). نقطة الارتكاز أعلى/أسفل حسب اتجاه فتح القائمة؛ وتحترم `MotionDurationScale` (إيقاف الحركات من إعدادات أندرويد).

### 8 — تظليل العنصر المحدد أثناء سحب الإصبع على القائمة
**الملف:** `MenuDragTargets.kt`: هندسة المستطيل والنصف قطر ζ=1 بـ response **0.12 s**، وتلاشي التظليل ζ=1 بـ response **0.30 s**. لون التظليل: أبيض 12% في الداكن، و`#767680` بشفافية 12% في الفاتح.

### 9 — القوائم المتتالية (Cascading)
**الملف:** `IosCascadingMenu.kt`:

| القناة | ζ | response |
| --- | --- | --- |
| فتح (الهندسة) `SubmenuOpenGeometry` | 0.85 | 0.40 s |
| إغلاق (الهندسة) `SubmenuCloseGeometry` | 1 | 0.40 s |
| فتح (الظهور) `SubmenuOpenAppearance` | 1 | 0.20 s |
| إغلاق (الظهور) `SubmenuCloseAppearance` | 1 | 0.50 s |

### 10 — حركة التنبيه (Alert)
**الملف:** `IosAlertMotion.kt` + شرح كامل في `docs/alert-motion.md`.
- يبدأ بمقياس **1.2** وشفافية 0 وينتهي بمقياس 1 وشفافية 1، خلال **404 ms**؛ والتعتيم (dimming) على نفس المنحنى.
- المنحنى: `progress(t) = 1 − (1 + ω·t)·e^(−ω·t)` مع `ω = 22.8549844663` (تخميد حرج؛ UIKit يحجم نسبة التخميد 600 إلى 1). الزمن 404 ms هو **زمن استقرار** وليس response.
- الإخفاء: لا يغيّر مقياس اللوحة، فقط يخفت اللوحة والتعتيم. الإلغاء أثناء الحركة يحفظ القيم الحالية لعكس سلس.
- `GlasmioAlertDialog(visible = …)` يبقي النافذة حية إلى انتهاء الإخفاء؛ فلا تستخدم الإزالة الشرطية بدل `visible`.

### 11 — الـ Sheet
- **`IosSheetMotion.kt`** (مرجعها `docs/ios-sheet-motion.md`): `ResponseSeconds = 0.3441442326`، `DampingRatio = 1`، `HighSpeedDampingRatio = 0.8`، `DecelerationRate = 0.99`، `MinimumProjectionSpeed = 250` (pt/s)، `HighSpeedThreshold = 1000` (pt/s)، `RubberBandCoefficient = 0.55`، `SettlingEpsilon = 0.001`.
  - الإسقاط عند الإفلات: `projected = point + velocity × 0.099`.
  - عند سرعة ≥ 1000 pt/s وبقاء أقرب detent نفسه يُجبر الانتقال إلى detent مجاور في اتجاه الدفع.
  - مقاومة الحدود: `visibleExcess = sign(x)·E·(1 − 1/(|x|/E·0.55 + 1))`.
  - عرض التقديم العادي (`IosSheetPresentationMotion`): **500 ms** بنابض مشتق من (كتلة 3، صلابة 1000، تخميد 500) محصور إلى تخميد حرج.
  - الـ detents (الوثيقة): medium = 0.56 من الارتفاع (0.63 إن كان ≤ 568pt). مقبض الإمساك 60×4 pt.
- **`scaffold/SheetMotion.kt`**: `GlasmioSheetDefaults.spring()` = `DampingRatioNoBouncy` + stiffness 300 (لأوراق التشغيل المخصصة `GlasmioBottomSheetState`).
- **`BottomSheetState.kt`**: يضم `collapseSoft/expandSoft/dismiss/relocate` وإنهاء السحب بالسرعة (`velocity/density`).

### 12 — قائمة الرسالة وشريط الـ Tapback
**الملفان:** `MessageContextMotion.kt` و`GlasmioMessageContextMenu.kt` + `docs/ios-message-bubbles.md`.
- دخول: spring ζ=0.8 / stiffness 385.5314 (response 0.32 s).
- إغلاق بعد اختيار إجراء: ζ=0.85 / stiffness 322.2728 (0.35 s)؛ وإغلاق بالنقر خارجها/الرجوع: ζ=0.85 / 246.7401 (0.4 s).
- شريط التفاعلات ارتفاعه **64.24** وخلاياه 44 والفجوة فوق المعاينة 5؛ لكل قناة (موضع/حجم/شفافية) نابضها وتأخيرها (`MessageContextMotion.Channel`). `EnterDurationMillis = 1250` و`ExitRetentionMillis = 900`.
- رفع المعاينة محدود بـ 1.15 ونمو 26pt على أطول ضلع؛ التعتيم أسود 0.20 (فاتح) و0.48 (داكن).
- التفاعلات الستة الكلاسيكية: صور WebP متحركة 60 FPS (`res/drawable-nodpi/glasmio_tapback_*.webp` في `glasmio-ui`) تُشغَّل مرة عند ظهور الشريط وتحتفظ بآخر إطار.

### 13 — عدسة تكبير المؤشر (Loupe)
**الملفان:** `IosLoupeMotion.kt`, `IosMagnifier.kt` + `docs/ios-loupe-motion.zh-CN.md` (بالصينية، 37KB، أوسع مرجع).
`GlasmioLoupeMotion` (عام) قيمه الافتراضية:

| المعامل | القيمة |
| --- | --- |
| تتبع الإصبع (`followDampingRatio` / `followResponseSeconds`) | 0.7 / 0.2 s |
| كشف الفتح `openReveal` | 1 / 0.4 s |
| تضخيم الفتح `openMorph` | 0.8 / 0.5 s |
| الإغلاق `close` | 1 / 0.23 s |

مرشح تمرير منخفض للمتابعة: `next = 0.3·target + 0.7·current` على 60Hz (مُعاد قياسه بزمن الإطار الفعلي). عتبة الإغلاق عند تغيير السطر `LoupeDismissalThreshold = 0.85` ومسافة السطر الكاملة `39dp`. المرجع الصيني يذكر التكبير ×1.25 (وللطي 0.125)، وحجم العدسة 115×85، ورفعها 75pt، وتشوّه "سائل" يتراوح 0.75–1.15 بناءً على تسارع الإصبع.

### 14 — شريط تحرير النص
**الملف:** `IosTextSelection.kt`: موضع الشريط `spring(0.85, 420)`، ومقياس الظهور `tween(180ms, CubicBezier(0.23, 1, 0.32, 1))`.

### 15 — مؤشر التبويب السائل
**الملف:** `NavigationTabMotion.kt` (يقود الكبسولة والرفع والتشوّه على ساعة واحدة وبنوابض مستقلة).

| القناة | ζ / response |
| --- | --- |
| تتبع المركز أثناء السحب `TrackingCenter` | 0.85 / 0.20 s |
| مركز الراحة العلوي `TopRestingCenter` | 0.90 / 0.40 s |
| تشوّه (flex) أثناء التتبع | ζ بين 0.56 و0.90، response بين 0.444 و0.50 (حسب الحجم) |
| تشوّه الراحة | ζ بين 0.56 و1، response نفسه |
| الحد الأدنى لبقاء الرفع | 0.22 s |

وفي `GlasmioTabBar.kt` و`GlassBottomBar.kt`: عودة إزاحة السحب إلى الصفر بـ `spring(1, 300)`.

### 16 — البحث
`GlassSearchBar.kt`: انتقال 300 ms بـ `FastOutSlowInEasing` (توسع وانزلاق وتلاشٍ). و`GlasmioSearchTransition.kt` (انظر 16-ب في قسم scaffold).

### 24 — لون تحديد الـ Segmented
`GlassControls.kt`: تغيّر لون المحتوى عند الضغط `tween(60 ms)` وعند الإفلات `tween(140 ms)`.

---

## 4) مستوى الهيكل والتنقل (`glasmio-scaffold`)

### 17 — الانتقال بين الصفحات (Push/Pop + Parallax)
**الملفان:** `navigation/IosNavigationMotion.kt`, `GlasmioNavDisplay.kt` + `docs/ios-navigation-motion.md`.

- الصفحة المغطاة تتحرك **30%** من عرضها (`IosNavigationParallax = 0.3f`) والأمامية العرض الكامل؛ ولا تغيير في الحجم أو المقياس. في RTL تنعكس الإشارات.
- طبقة تعتيم سوداء **10%** على الصفحة المغطاة بنسبة تغطيتها.
- ظل الصفحة الأمامية: أسود 0.04، نصف قطر 12pt، إزاحة (0,-3). زوايا الصفحة الأمامية تأخذ زوايا شاشة الجهاز الفعلية من `WindowInsets.getRoundedCorner`.
- النابض: تخميد حرج، response **0.3 s** (`IosNavigationStiffness`)؛ لا يُقص عند 350ms (مدة المنسق `IosNavigationDurationMillis = 350` معلَمة وليست قطعاً). القياسات الفعلية تقارب 0.49–0.50 s.
- التتبع التفاعلي: ζ 0.85 / response 0.08 s؛ الإفلات 0.85 / 0.3 s؛ غير التفاعلي 1 / 0.3 s.
- الدوال العامة: `iosTransitionSpec()`, `iosPopTransitionSpec()`, `iosPredictivePopTransitionSpec()` لاستخدامها مع Navigation3.

### 18 — السحب للرجوع
**الملف:** `IosSwipeBack.kt` (مرجع الإكمال في الوثيقة):
`projected = progress + duration·avgVelocity + 0.5·duration²·avgAcceleration`، ويُكمل الرجوع إذا `projected > min(187.5 / widthInPoints, 0.5)`. يتطلب ثلاث عينات على الأقل وإلا يعتمد على اتجاه متوسط السرعة. حد المطاطية 0.5، وتعزيز الـ edge-flick 4.25 عند سرعة معيارية ≥ 1.5 عرض/ثانية. تحكيم ملكية اللمس: عناصر التحكم تسجل حدودها؛ و`Modifier.swipeBackExcluded()` (من `glasmio-core`) يستثني مناطق (pagers/charts).

### 19 — حركة الـ Header (الأزرار والعنوان)
**الملفان:** `HeaderMotion.kt`, `GlasmioNavHeaderMotion.kt` + `docs/ios-header-motion.zh-CN.md` (17KB، صيني).
قيم `HeaderSprings` بنظام SwiftUI `Spring(duration, bounce)`:

| المسار | duration | bounce | التأخير في الوثيقة |
| --- | --- | --- | --- |
| الهندسة الرئيسية | 0.416 | 0.25 | حسب إعداد التحويل |
| تفاعلي (interactive) | 0.2 | 0 | — |
| انتفاخ الزجاج `up` | 0.292 | 0.5 | — |
| هبوط الارتفاع `downHeight` | 0.416 | 0.416 | 0.113 s |
| هبوط العرض `downWidth` | 0.416 | 0.5 | 0.142 s |
| إزاحة `kick` | 0.25 | 0 | 0.05 s |
| عودة `returning` | 0.5 | 0.166 | 0.15 s |

`HeaderTrack` يدمج المذبذب المخمد **تحليلياً** (دقيق)، ويحفظ الموضع والسرعة عند إعادة التوجيه. `HeaderPulse` يولّد "انتفاخ" الزجاج بتبديل مجموعتين من القنوات (صاعدة/هابطة)، والتكبير `scale` محدود بـ `min(√1.2, √(1 + pointLimit/size))`. وضع "تقليل الحركة" يفرض تخميداً حرجاً.

### 20 — انكماش شريط التنقل مع التمرير
**الملف:** `GlasmioNavigationScrollState.kt`: كل النوابض ζ=0.8. التحول بين الحالة المضغوطة والعادية (`compactProgress`) response **0.3 s**. تلميح التقلص (`scrollHintProgress`): 0.3 s خارج المدى الوسيط، وعندما يكون التقدم بين 0 و1 يصبح **0.1 s أثناء التتبع** و**0.5 s بعده**. مسافة النشاط 64pt والمدى الأدنى 96pt، وتلميح تقلص بحد أقصى **5%** (`scale = 1 − 0.05·progress`).

### 16-ب — انتقال التنقل → البحث
**الملف:** `GlasmioSearchTransition.kt`: ساعة مشتركة واحدة: نابض ζ=1 وصلابة 195 (response ≈ 0.45 s) فيتمدد البحث وينكمش التنقل على نفس المنحنى (لا تتابع تلاشٍ).

### 21 — الشريط الجانبي ↔ التبويبات
**الملف:** `TabSidebarMotion.kt` (+ `docs/ios-adaptive-navigation.md`) باستخدام `HeaderSpring`:

| المسار | duration | bounce |
| --- | --- | --- |
| Rope | 0.3 | 0 |
| Initial | 0.2 | 0 |
| Sidebar | 0.4 | 0.1 |
| Tabs | 0.45 | 0 |
| Corner | 0.2 | 0.2 |
| Content | 0.4 | 0.1 |

تعليق الكود: `TabMorph` يفعل `crossBlurWhenMorphing`: الشفافية = p والتغبيش = (1−p)·4pt.

### 22 — السحب للتحديث
- `PullToRefreshRebound.kt`: `Modifier.pullToRefreshRebound` — يتتبع حركة السحب ثم يرتد بنابض حرج **0.4 s** (`stiffness = 4π²/0.4²`).
- `GlasmioPullToRefreshBox.kt`: مؤشر بـ 8 أذرع (`SpokeCount = 8`، زاوية 45°، خطوة شفافية 0.08)، ارتفاع الكشف `RefreshReveal = 56dp` وحجم الحلقة 26dp، وثوابت زمنية `TickSeconds = 0.125` و`PopSeconds = 4.0` (`PopAngle ≈ π − 0.01`)، وخروج `tween(300, EaseInOut)`. (تعليق `PullToRefreshRebound.kt`: النابض هو نابض Miuix القياسي 0.4s الحرج.)

### 23 — شريط التمرير العمودي
`GlasmioVerticalScrollBar.kt`: ظهور `tween(120)` وتلاشٍ `tween(240)`.

---

## 6) التراخيص

كود Glasmio Apache-2.0. المراجع الحركية مبنية على تحليل iOS 27 من المؤلف (لا تتضمن ثنائيات Apple). وفق `THIRD_PARTY_NOTICES.md` فإن أجزاء من المشروع مأخوذة من **Miuix** (Apache-2.0): إصلاح safe-area، والـ overscroll، وشريط التمرير، وانتقالات Navigation3. ومن الملفات في هذا المجلد: `NavTransitionEasing.kt` (ترويسته: Copyright 2025 compose-miuix-ui contributors) و`PageOverscrollHost.kt` و`GlasmioNavDisplay.kt` و`PullToRefreshRebound.kt` تذكر Miuix؛ راجع ترويسة كل ملف قبل إعادة التوزيع.
