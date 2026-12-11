# دليل مكتبة Glasmio (Liquid Glass)

مكتبة Jetpack Compose بستايل iOS 27. هذا المجلد لا يحتوي أي تطبيق، فقط المكتبة وشرحها.

## تعليمات للذكاء الاصطناعي (اقرأها أولاً)
هذا الملف مكتبة وستايل، وليس قالب تطبيق.

1. اصنع التطبيق الذي يصفه المستخدم. الشاشات والمحتوى وترتيبها من وصفه فقط، وإذا نقص شيء مهم فاسأله.
2. أمثلة الكود هنا تشرح طريقة الاستدعاء فقط. لا تنسخ نصوصها أو ترتيبها كواجهة، ولا تقلد أي تطبيق تجريبي أو لقطة شاشة.
3. استخدم مكونات المكتبة وأنيميشناتها. لا تعيد كتابة Toggle أو Slider أو Dialog أو الشريط السفلي أو الحركات، ولا تستبدلها بمكونات Material.
4. خذ الألوان والأشكال والخطوط والمواد من `GlasmioTheme` حسب `guides/3-STYLE.md`، بالوضعين الفاتح والداكن.
5. اقرأ `guides/` بالترتيب، وتأكد من أي توقيع في `guides/5-API.md` أو في الكود قبل استخدامه.
6. لا تعدل وحدات `library/`. كود التطبيق كله داخل `library/app/`.
7. الصور الموجودة في `res/` أيقونات تحتاجها المكتبة للبناء، وليست تصميماً للواجهة.

## قالب البناء
`library/app/build.gradle.kts` (غيّر الاسم والحزمة حسب التطبيق، وأضف `AndroidManifest.xml` وفعّل `include(":app")`):

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}
android {
    namespace = "com.example.app"
    compileSdk { version = release(37) { minorApiLevel = 1 } }
    defaultConfig { applicationId = "com.example.app"; minSdk = 31; targetSdk = 37; versionCode = 1; versionName = "1.0" }
    buildFeatures { compose = true }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_21; targetCompatibility = JavaVersion.VERSION_21 }
}
dependencies {
    implementation(project(":glasmio-scaffold"))
    implementation(project(":glasmio-preference"))
    implementation("androidx.activity:activity-compose:1.13.0")
}
```

خطوات GitHub Actions (من داخل `library/`): JDK 21، ثم
`sdkmanager 'platforms;android-37.1' 'ndk;27.1.12297006' 'cmake;3.22.1'`، ثم `bash ./gradlew :app:assembleDebug`.

## المحتويات
- `library/` الوحدات الست كاملة، منقولة من المستودع الأصلي (NEORUAA/Glasmio) بدون تعديل، وبها كل الأنيميشنات.
- `guides/1-LIBRARY.md` الزجاج وطريقة عمله.
- `guides/2-ANIMATIONS.md` كل حركة وأرقامها.
- `guides/3-STYLE.md` الألوان والأشكال والخطوط والمواد.
- `guides/4-ICONS.md` الأيقونات.
- `guides/5-API.md` كل المكونات وتواقيعها.

ملاحظة: مسارات `modules/` و`source/` المذكورة داخل `guides/` تقابل هنا `library/<اسم الوحدة>/src/main/`.

## الوحدات
| الوحدة | وظيفتها |
|---|---|
| glasmio-core | الثيم والألوان والخطوط |
| glasmio-glass | رسم الزجاج والانكسار وحركات اللمس |
| glasmio-icons | رموز SF |
| glasmio-ui | المكونات (Toggle, Slider, Dialog, الشريط السفلي...) |
| glasmio-scaffold | الصفحات والتنقل وحركاتهما |
| glasmio-preference | صفوف الإعدادات |

## الإضافة إلى مشروعك
المتطلبات: JDK 21، AGP 9.4.1، Kotlin Compose 2.4.21، compileSdk 37.1، minSdk 31، NDK 27.1.12297006، CMake 3.22.1، وPython 3 (لتعبئة الأيقونات).

الأسهل أن تجعل `library/` جذر مشروعك، ثم تضيف مجلد `app` وتفعّل سطره في `settings.gradle.kts`. لا تنقل الوحدات وحدها: إعداداتها المشتركة في `build.gradle.kts` الجذر، وتحتاج `scripts/` و`licenses/` و`gradle.properties`.

```kotlin
dependencies {
    implementation(project(":glasmio-scaffold"))
    implementation(project(":glasmio-preference")) // اختياري
}
```

## الأساس: الثيم والخلفية
الزجاج يقرأ بكسلات ما تحته. ضع الخلفية في `sampledContent` والعناصر الزجاجية في `overlayContent`.

```kotlin
GlasmioTheme(isDark = dark) {
    GlasmioBackdropHost(
        modifier = Modifier.fillMaxSize(),
        sampledContent = { /* صورة أو محتوى الصفحة */ },
        overlayContent = { /* المكونات */ },
    )
}
```

## المكونات
```kotlin
// Toggle
GlasmioSwitch(checked, { checked = it })

// Slider
GlasmioSlider(value, { value = it }, valueRange = 0f..1f)

// Segmented
GlasmioSegmentedControl(listOf(0 to "يوم", 1 to "شهر"), selected, { selected = it })

// زر
GlasmioButton({ /* onClick */ }) { Text("تم") }

// سطح زجاجي
GlassSurface(onClick = {}, onLongClick = {}) { Text("زجاج") }

// Dialog
GlasmioAlertDialog(
    visible = show,
    onDismissRequest = { show = false },
    title = "حفظ؟",
    buttons = listOf(
        GlasmioAlertButtonSpec("إلغاء", { show = false }, GlasmioAlertButtonRole.Cancel),
        GlasmioAlertButtonSpec("حفظ", { show = false }),
    ),
)

// ورقة سفلية
GlasmioBottomSheet(visible = open, fitContent = true, onDismissRequest = { open = false }) {
    Text("المحتوى")
}

// قائمة منبثقة
GlasmioMenu(
    expanded = menu, onExpandedChange = { menu = it }, itemCount = 1,
    anchor = { openMenu -> GlasmioButton(openMenu) { Text("•••") } },
) { backdrop, close ->
    GlasmioMenuItem("حذف", close, destructive = true, systemName = "trash", backdrop = backdrop)
}

// الشريط السفلي (compact: من 0 كامل إلى 1 منكمش)
val compact = remember { mutableStateOf(0f) }
GlasmioNavigationBar(
    items = listOf(
        GlasmioTabItem(0, "الرئيسية", SfSymbol.House),
        GlasmioTabItem(1, "الإعدادات", SfSymbol.Gearshape),
    ),
    selectedKey = tab,
    onSelected = { tab = it },
    onExpand = { compact.value = 0f },
    compactProgress = compact,
    compactSize = 48.dp,
)

// حقل نص، عداد، تحميل
GlasmioTextField(text, { text = it }, placeholder = "اكتب")
GlasmioStepper(count, { count = it }, range = 0..10)
GlasmioProgressIndicator()
```

## الأنيميشنات
تأتي تلقائياً مع المكونات، لا تحتاج تكتب كود حركة. هذه ملفاتها إذا أردت قراءتها أو تعديلها:

| الحركة | الملف |
|---|---|
| توهج الضغط | `glasmio-glass` / InteractiveHighlight.kt |
| عدسة Toggle وSlider | `glasmio-glass` / DampedDragAnimation.kt |
| القائمة السائلة | `glasmio-glass` / LiquidMenuMorphMotion.kt |
| Dialog | `glasmio-ui` / IosAlertMotion.kt |
| الورقة السفلية | `glasmio-ui` / IosSheetMotion.kt |
| مؤشر الشريط السفلي | `glasmio-ui` / NavigationTabMotion.kt |
| انتقال الصفحات | `glasmio-scaffold` / navigation/IosNavigationMotion.kt |

## الترخيص
راجع `library/LICENSE` و`library/THIRD_PARTY_NOTICES.md` قبل النشر.
