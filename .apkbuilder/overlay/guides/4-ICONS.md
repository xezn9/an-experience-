# مكتبة الأيقونات — `glasmio-icons` (مستخرجة من Glasmio 0.1.6)

> المجلد يحتوي وحدة `glasmio-icons` كما هي في المشروع، مع سكربتاتها ووثيقة `docs/components.md` الأصلية.
> الشرح هنا مبني على كود الوحدة (`SfSymbol.kt`, `GlasmioIcons.kt`, `SfSymbolCatalog.kt`, `GlasmioSfComposeAssets.kt`, `build.gradle.kts`) ووثائق المشروع.

---

## ⚠️ ملاحظة مهمة قبل أي شيء: أين بيانات الرموز نفسها؟

الملف المضغوط الذي رفعته **لا يحتوي الرسومات (vectors) للرموز**. الموجود في الكود:

- **الفهرس**: `SfSymbolCatalog.kt` — خريطة من **8,087 اسماً** إلى code points (ملف مولَّد تلقائياً).
- **العارض**: `SfComposeIcon.kt` + `GlasmioSfComposeAssets.kt` — يقرأ الرسومات من `assets/glasmio/sfcompose/` (`index.sfc` و`names.sfc` و`0.sfc`, `1.sfc` ...).

هذه الـ assets **تُولَّد أثناء البناء** بواسطة `scripts/package_sfcompose.py` من حزمة Maven اسمها
`io.github.nevodev:sfcompose-catalog:0.1.2:build-data@zip` (معرّفة في `build.gradle.kts` تحت configuration باسم `symbolData`).
وبالتالي:

| الطريقة | ما تحتاجه |
| --- | --- |
| **الأسهل:** استعمال الـ AAR المنشور | `implementation("io.github.neoruaa.glasmio:glasmio-icons:0.1.6")` — حسب README المشروع فإن الـ AAR يتضمن كامل الكتالوج العام للرموز الثابتة |
| بناء الوحدة من هذا المصدر | إنترنت للوصول إلى Maven Central + `python3` (المهمة `packageLibrarySfComposeAssets`) |

وأي استخدام لرموز SF Symbols أو خط SF Pro يخضع لشروط Apple (انظر قسم التراخيص أسفل).

---

## 1) محتويات المجلد

```
2-icons/
├── ICONS.md                     ← هذا الملف
├── modules/glasmio-icons/
│   ├── build.gradle.kts         ← تعريف الاعتماديات ومهمة تعبئة الـ assets
│   └── src/main/
│       ├── java/io/github/neoruaa/glasmio/icons/
│       │   ├── GlasmioIcons.kt            ← GlasmioIconResolver / GlasmioIconProvider / GlasmioIcon / المحوّل الافتراضي (Material)
│       │   ├── SfSymbol.kt                ← enum SfSymbol (40 رمزاً) + SfIcon (نسختان) + خطوط SF Pro
│       │   ├── SfSymbolCatalog.kt         ← الفهرس المولَّد (8087 اسماً)
│       │   ├── SfComposeIcon.kt           ← الرسم الفعلي عبر SFCompose (أوزان/أحجام/حدود الحبر)
│       │   └── GlasmioSfComposeAssets.kt  ← قراءة الـ assets المضغوطة (shards) وحل الأسماء
│       └── res/drawable-nodpi/            ← 4 صور PNG لأوضاع الاستماع (listening) مضمّنة
├── scripts/
│   ├── package_sfcompose.py             ← يعبّئ assets الرموز أثناء البناء
│   └── generate_sf_symbol_catalog.py    ← يولّد SfSymbolCatalog.kt (يحتاج macOS + أداة SF Symbols CLI)
├── docs/components.md                   ← وثيقة المكوّنات الأصلية (قسم "SF Symbols catalog" فيها)
├── build.gradle.kts, gradle.properties  ← ملفات الجذر الأصلية
└── LICENSE, THIRD_PARTY_NOTICES.md, licenses/
```

الصور الأربع في `res/drawable-nodpi/`:
`glasmio_listening_off.png` و`glasmio_listening_transparency.png` و`glasmio_listening_anc.png` و`glasmio_adaptive_audio.png`
(تُستخدم في عرض sample وفي `GlasmioAdaptiveSlider`).

## 2) الإضافة إلى مشروعك

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories { google(); mavenCentral() }
}

// app/build.gradle.kts — مع الـ AAR المنشور:
dependencies {
    implementation("io.github.neoruaa.glasmio:glasmio-icons:0.1.6")
}
```

أو كمصدر (include) مع `scripts/` في جذر المشروع كما هو هنا:

```kotlin
include(":glasmio-icons")
```

اعتماديات الوحدة (من `build.gradle.kts`): Compose BOM `2026.09.00` و`material3:1.4.0` و`material-icons-extended` و`io.github.nevodev:sfcompose` بإصدار صارم **0.1.2**. الحد الأدنى للنظام: API 31.

## 3) الاستخدام

### أ) بالاسم (الأكثر مرونة) — `SfIcon(systemName, ...)`

```kotlin
SfIcon("house.fill", contentDescription = "Home")

SfIcon(
    systemName = "gearshape",
    contentDescription = "Settings",
    size = 24.dp,                 // الافتراضي 24.dp
    tint = Color.White,           // الافتراضي: LocalGlasmioIconTint (يتبع LocalContentColor)
    weight = FontWeight.SemiBold, // 100..900 (يُقيَّد إلى هذا المجال)
)
```

أي اسم من الكتالوج الكامل يعمل (حتى الأسماء التي تُبنى وقت التشغيل)، بدون إضافة Gradle plugin في التطبيق (تصريح `docs/components.md`).

### ب) عبر الـ enum — `SfSymbol`

الـ enum يحوي **40 رمزاً** جاهزاً مع code point لكل منها، بينها:

| الاسم في الـ enum | الاسم النظامي |
| --- | --- |
| `House`, `HouseFilled` | `house`, `house.fill` |
| `Search` | `magnifyingglass` |
| `Settings`, `Gearshape` | `gear`, `gearshape` |
| `Heart`, `Star`, `StarFilled` | `heart`, `star`, `star.fill` |
| `PlayFilled`, `PauseFilled`, `ForwardFilled`, `BackwardFilled` | `play.fill`, `pause.fill`, `forward.fill`, `backward.fill` |
| `Ellipsis`, `Close` | `ellipsis`, `xmark` |
| `ChevronBack` (`autoMirrored = true`) | `chevron.left` |
| `Download`, `Cloud`, `Clock`, `Warning`, `Waveform`, `Microphone`, `PersonFilled` ... | `arrow.down.circle`, `icloud`, `clock`, `exclamationmark.triangle`, `waveform`, `mic`, `person.fill` |

```kotlin
SfIcon(symbol = SfSymbol.HouseFilled, contentDescription = "Home")
SfIcon(symbol = SfSymbol.ChevronBack, contentDescription = "Back", mirrored = true) // يُقلب في RTL
```

### ج) `GlasmioIcon` (اختصار)

```kotlin
GlasmioIcon("sparkles", contentDescription = null)   // = SfIcon(systemName, ...)
```

### المعاملات المشتركة لـ `SfIcon` (من التوقيع الفعلي)

| المعامل | الافتراضي | المعنى (حسب التعليقات في `SfSymbol.kt`) |
| --- | --- | --- |
| `size` | `24.dp` | خانة التخطيط (layout slot) |
| `fontSize` | `TextUnit.Unspecified` | حجم الرمز مستقلاً عن الخانة (تستعمله ملحقات القوائم) |
| `weight` | `null` | وزن الخط؛ إن كان `null` يؤخذ من `LocalSfIconVariableWeight` إن وُجد |
| `mirrored` | `false` | قلب في RTL (في نسخة الـ enum يُطبَّق فقط إن كان الرمز `autoMirrored`) |
| `fontFeatureSettings` | `"'ss16' 1"` | استبدال "Large Symbols" في خط SF |
| `fitGlyphToBounds` | `true` | ملاءمة الرسم للخانة؛ `false` يحفظ مقاييس الرمز الأصلية |
| `inkHeight` | `null` | تطبيع ارتفاع الحبر المقاس قبل الملاءمة |

## 4) استبدال الأيقونات أو إضافة خط SF Pro — `GlasmioIconProvider`

```kotlin
@Composable
fun GlasmioIconProvider(
    resolver: GlasmioIconResolver = MaterialGlasmioIconResolver,
    symbolTypeface: Typeface? = null,
    defaultTint: @Composable () -> Color = { LocalContentColor.current },
    content: @Composable () -> Unit,
)
```

- `GlasmioIconResolver` واجهة بدالة واحدة: `fun resolve(systemName: String): ImageVector?` — لتزويد رسوماتك الخاصة لاسم معين.
- المحوّل الافتراضي `MaterialGlasmioIconResolver` يربط الأسماء بأيقونات Material (مثلاً أي اسم يبدأ بـ `folder` ← `Icons.Default.Folder`، و`globe` ← `Language`، و`sparkles` ← `AutoAwesome`، والباقي ← `Widgets`).
- إذا كان تطبيقك يضم خط SF Pro، مرّر الـ Typeface للحفاظ على مقاييس الرموز الأصلية وعرض الرموز التي لا توجد إلا في الخط (مثال README الأصلي):

```kotlin
val context = LocalContext.current
val symbolTypeface = remember(context.applicationContext) {
    ResourcesCompat.getFont(context.applicationContext, R.font.sf_pro)
}
GlasmioIconProvider(symbolTypeface = symbolTypeface) {
    GreetingScreen()
}
```

## 5) الكتالوج وأسماء الرموز

من `docs/components.md`:

- نسختا `SfIcon` تستخدمان كتالوج SFCompose الثابت العام؛ الـ AAR يتضمن **الأوزان التسعة** و**ثلاثة أحجام بصرية (optical scales)** و**النسخ المحلية (localized variants)** العامة.
- جدول التوافق: **7,151 اسم SF Pro + 936 اسماً بديلاً (aliases)** = 8,087 مدخلاً (ويطابق عدد المدخلات في `SfSymbolCatalog.kt`).
- مثال على alias في السكربت: `"mic" → "microphone"`.
- الدالة `SfSymbolCatalog.codePointOrNull(name)` تعيد code point الاسم (أو `null`)، و`codePoint(name)` ترمي خطأ إن لم يوجد.

## 6) اختيار الرموز التي تُعبّأ في تطبيقك (حجم الـ APK)

بدون أي إعداد يُضمَّن **الكتالوج العام كله**. لتقليصه عند استخدام المصدر كاعتمادية (من `docs/components.md` و`build.gradle.kts`):

```properties
# gradle.properties في تطبيقك
glasmio.sfcompose.sourceRoots=app/src/main     # مجلدات مصادر تُفحص بحثاً عن أسماء الرموز (تُفصل بفاصل المسارات في النظام)
glasmio.sfcompose.keep=house.fill,gearshape     # أسماء تُبنى وقت التشغيل (قائمة مفصولة بفواصل)
```

عند تحديد `sourceRoots` يُفحص مصدر مكتبات glasmio + مصادرك بحثاً عن النصوص التي تشبه أسماء الرموز (في ملفات `.kt` و`.java` و`.xml`)، ولا يُعبَّأ إلا ما وُجد.

## 7) إعادة توليد الفهرس (للمطورين فقط)

```sh
python3 scripts/generate_sf_symbol_catalog.py              # يحتاج macOS + "SF Symbols Beta.app" CLI
python3 scripts/generate_sf_symbol_catalog.py --check-generated
```

مسار الـ CLI الافتراضي في السكربت: `/Applications/SF Symbols Beta.app/Contents/Executables/sfsymbols` (مع `--cli` لتغييره).
خيار `--used-only` يحل الأسماء المستخدمة في المصدر فقط بدل كامل الكتالوج.

## 8) التراخيص

- كود Glasmio: Apache-2.0.
- رسم الرموز يتم بواسطة **SFCompose** (Apache-2.0) لكن هندسة الرموز وطبقاتها وبياناتها (geometry, layers, metadata) **مصدرها Apple CoreGlyphs وتبقى شروط Apple الأصلية سارية عليها وعلى إعادة توزيعها** (`THIRD_PARTY_NOTICES.md`).
- الـ AAR لا يتضمن خطوط Apple؛ خط SF Pro يزوده التطبيق المضيف.
- الصور الأربع (listening) أصلها من Apple وحقوقها لـ Apple، وليست تحت Apache-2.0 (`THIRD_PARTY_NOTICES.md`).
