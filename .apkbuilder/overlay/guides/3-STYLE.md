# ستايل المكتبة — iOS 27 (فاتح / داكن) كما ينفذه Glasmio

> هذا الملف يصف الـ **Style** الموجود في المشروع (ألوان، أشكال، مقاسات، خطوط، مواد الزجاج، التنقل، الحركة).
> كل القيم منقولة من ملفات الكود والوثائق في هذا المجلد:
> `source/core/GlassTokens.kt` و`GlasmioTheme.kt` و`GlasmioTypography.kt` و`source/NavigationGlassMaterial.kt`،
> و`docs/design-reference.md` و`docs/native-materials.md` و`docs/design/typography.md` و`docs/design/ios27-*.json`.
> مرجع التصميم المعلن في المشروع: مكتبة Apple "iOS and iPadOS 27" على Figma (fileKey `AmwPTDqf3t85rARQXQhfX9`، تاريخ التصدير في JSON: 2026-10-27)،
> وقياسات التشغيل الفعلي مأخوذة من تحليل UIKit ولقطات جهاز iPhone 13 mini (iOS 27.2). وفي حال التعارض تُقدَّم قياسات UIKit على Figma (`design-reference.md`).

---

## 0) الفكرة العامة

1. **زجاج سائل (Liquid Glass)** لكل الأسطح العائمة: أزرار، أشرطة، قوائم، تنبيهات، أوراق (sheets)، شريط التنقل السفلي والبحث العائم.
2. **الانحناء المستمر (continuous corners)** في كل مكان: `ContinuousRoundedRectangle` أو Capsule؛ الدوائر تبقى دوائر.
3. **خط SF Pro** بنظام الأنماط الدلالية الأحد عشر (Large Title … Caption 2) مع Dynamic Type، **ورموز SF Symbols** (الخط لا يُرفق مع المكتبة؛ التطبيق يزوده).
4. خلفيات **مجمَّعة (grouped)** رمادية فاتحة / سوداء داكنة، وبطاقات قوائم بيضاء / رمادية داكنة.
5. **حركة نابضية (spring)** مطابقة لقيم UIKit/SwiftUI (انظر `3-animations/ANIMATIONS.md`).
6. وضعان رسميان: **فاتح** و**داكن** (`GlasmioTheme(isDark = isSystemInDarkTheme())` افتراضياً)، إضافة إلى **تقليل الشفافية** و**RTL** و**Dynamic Type**.

تفعيل الستايل:

```kotlin
GlasmioTheme(
    isDark = isSystemInDarkTheme(),                // الافتراضي
    dynamicTypeSize = null,                        // أو IosDynamicTypeSize.AX1 ...
    appearance = GlassAppearance(),                // liquidGlassEnabled / reduceTransparency / adaptiveColorScheme / glassDiffusion
) {
    // المحتوى — يلزم GlasmioBackdropHost للعناصر الزجاجية
}
```

---

## 1) الألوان (من `defaultGlassColors` و`glasmioColorScheme`)

لون التمييز الافتراضي داخل `GlasmioTheme` (من `glasmioColorScheme`): **فاتح `#0088FF`** / **داكن `#0091FF`**.
(القيمة الاحتياطية خارج الثيم في `LocalGlassColors` ودالة `defaultGlassColors` هي أحمر iOS: فاتح `#FF3B30` / داكن `#FF4245`، لكن `GlasmioTheme` يمرر `colorScheme.primary` فيصبح الأزرق هو المستعمل.)

| الدور (`GlassColors`) | فاتح | داكن |
| --- | --- | --- |
| `content` (النص/الأيقونة الأساسية) | أسود `#000000` | أبيض `#FFFFFF` |
| `secondaryContent` | أسود بشفافية 58% | `#EBEBF5` بشفافية 70% (`0xB2EBEBF5`) |
| `tertiaryContent` | `#3C3C43` بشفافية 30% (`0x4D3C3C43`) | `#EBEBF5` بشفافية 30% (`0x4DEBEBF5`) |
| `container` (حاوية الزجاج) | `#F8F8FA` بشفافية 64% | `#1C1C1E` بشفافية 54% |
| `prominentContainer` | accent بشفافية 84% | accent بشفافية 76% |
| `subtleStroke` | أبيض بشفافية 64% | `#FFFFFF` بشفافية 17% (`0x2BFFFFFF`) |
| `groupedBackground` (خلفية الصفحة) | `#F2F2F6` | `#000000` |
| `elevatedBackground` (بطاقات القوائم) | `#FFFFFF` | `#1C1C1E` |
| `separator` | `#E6E6E6` | أبيض بشفافية 17% (`0x2BFFFFFF`) |
| `destructive` | `#FF383C` | `#FF4245` |

ألوان إضافية (من `GlassTokens.kt` ومن `design-reference.md`):

| العنصر | فاتح | داكن |
| --- | --- | --- |
| خلفية الـ Segmented (`segmentedControlBackground`) | `#767680` بشفافية 12% (`0x1F767680`) | أبيض بشفافية 12% |
| `systemGray4` | `#D1D1D6` | `#3A3A3C` |
| `systemGray5` | `#E5E5EA` | `#2C2C2E` |
| مفتاح التبديل `GlasmioSwitch` (أخضر iOS، مستقل عن accent) | `#34C759` | `#30D158` |
| تظليل عنصر القائمة المحدد | `#767680` بشفافية 12% | أبيض بشفافية 12% |

ملاحظات: المفتاح المعطَّل بشفافية 0.5 للتحكم كاملاً. أزرار النص/الأيقونة المعطلة تبقى زجاجاً عادياً بمحتوى tertiary حتى لو كانت Prominent/destructive.
الثيم يعيّن لـ Material3: `primary = accent` و`background = groupedBackground` و`surface = elevatedBackground` و`onSurfaceVariant = secondaryContent` و`error = destructive` و`outlineVariant = separator`.

---

## 2) الأشكال والمسافات والمقاسات

**الأشكال** (`GlasmioShapes`، كلها `ContinuousRoundedRectangle`): `extraSmall` 8dp · `small` 16dp · `medium` 26dp · `large` 38dp · `extraLarge` 44dp.
**أبعاد عامة** (`GlassDimensions`): زوايا مدمجة 16 · عادية 26 · sheet 38 · ارتفاع التحكم 48 · زر الأيقونة 44 · الشريط السفلي 64 (dp).
**مسافات** (`GlasmioSpacing`): compact 8 · regular 16 · section 32. الحافة الأفقية للصفحة `IosPageHorizontalPadding = 16dp`.

### مقاسات المكوّنات (من `design-reference.md` — جدول Apple ↔ Glasmio)

| المكوّن (API) | الأبعاد |
| --- | --- |
| Button — Liquid Glass (`GlasmioButton`) | ارتفاع 28/34/50dp، حشو أفقي 10/12/20، نص 15/17/17sp بارتفاع سطر 18 ووزن 510 |
| Switch (`GlasmioSwitch`) | تصميم: مسار 64×28 ومقبض 38×24؛ التنفيذ المقيس في UIKit: مسار 63×28 ومقبض 37×24 |
| Segmented Control | حاوية مدمجة 32dp، السطح المحدد 28dp |
| Stepper | 92×32dp، نصفا الإجراء 46dp |
| Text Field | صف 52dp، حشو أفقي 16dp |
| Pop-up Button | ارتفاع لمس 44dp، فجوة 3dp، رمز 14×18dp |
| Context Menu | عرض 238dp، زوايا 34dp بنعومة 0.6 (ارتفاعات مرجعية 437/532/578) |
| Edit Menu (تحرير النص) | شريط مدمج 44dp، زر More 36dp، صف الاختصارات الموسع 56dp، 24dp بين إطار النص والشريط |
| Text Selection | مقبض 16dp، ساق 2dp، إزاحة 8dp |
| Alert | لوحة 300dp، زوايا 34dp مستمرة، هامش خارجي 14dp، 19dp بين الحقل والإجراء |
| List row | عادي 52dp، 68dp كحد أدنى مع عنوان فرعي ملتف، فواصل مُزاحة، تفصيل 17sp |
| رموز نهاية الصف | نجمة/معلومات: 17sp Regular وخانة 22dp؛ سهم الدخول: 17sp وزن 590 وخانة 8×22؛ علامة صح: 17sp وزن 590 |
| Section Title | حد أدنى 39dp، حشو أفقي 16، سفلي 9 |
| Grouped Table Footer | نص 13sp، ارتفاع سطر 18، حشو 16 |
| مقبض الـ Sheet (Grabber) | 60×4pt (نمط Solarium) |
| فقاعة الرسائل | حشو النص 14pt أفقياً و10pt رأسياً؛ نصف القطر = min(المطلوب، العرض/2، الارتفاع/2.33925)؛ الذيل = radius×0.33925 |
| شريط Tapback | 64.24pt ارتفاعاً، خلايا 44pt |

### التنقل والتخطيط (من `README.md` و`ios-adaptive-navigation.md`)

- **شريط تنقل سفلي عائم** (كبسولة زجاجية) + **زر/شريط بحث عائم منفصل**، ويندمجان بحدود واحدة أثناء الاقتراب (`BottomNavigationContact`).
- هامش الشريط السفلي: الأكبر بين **20dp** وإطار النظام السفلي. في الأفقي القصير (< 600dp): نمط `Horizontal` بكبسولة **44dp** وهامش جانبي **36dp**، وتُخفى شريط الحالة تلقائياً مع بقاء 12dp كحد أدنى أسفل الحافة العليا.
- الشاشات الأفقية الأكبر من 600dp: تبويبات علوية + شريط جانبي أساسي (`GlasmioAdaptiveNavigationScaffold`).
- كل صفحة تملك **عنواناً كبيراً ينكمش** و**تغبيشاً تدريجياً عند الحواف**؛ أزرار الأدوات العلوية فقط هي المشتركة بين الوجهات.
- التبويبات الجذرية تتلاشى بين الوجهات؛ صفحات التفاصيل تستخدم انتقال iOS (parallax 30% + السحب للرجوع من الحافة).

---

## 3) الخطوط (Typography)

الأنماط الأحد عشر في `GlasmioTheme.textStyles` (حجم/ارتفاع سطر عند Dynamic Type = **Large** الافتراضي، من الجدول الكامل في `docs/design/typography.md`):

| النمط | الحجم/السطر | الوزن العادي | الوزن المميز | التباعد (tracking) |
| --- | --- | --- | --- | --- |
| Large Title | 34/41 | 400 | 700 | 0.40 |
| Title 1 | 28/34 | 400 | 700 | 0.38 |
| Title 2 | 22/28 | 400 | 700 | −0.26 |
| Title 3 | 20/25 | 400 | 590 | −0.45 |
| Headline | 17/22 | 590 | — | −0.43 |
| Body | 17/22 | 400 | 590 | −0.43 |
| Callout | 16/21 | 400 | 590 | −0.31 |
| Subheadline | 15/20 | 400 | 590 | −0.23 |
| Footnote | 13/18 | 400 | 590 | −0.08 |
| Caption 1 | 12/16 | 400 | 590 | 0 |
| Caption 2 | 11/13 | 400 | 590 | +0.06 |

- المتغيرات (`IosTextVariant`): `Regular` · `Emphasized` · `Italic` · `EmphasizedItalic`، والمتاح فعلاً **34 تركيبة** (مثلاً لا يوجد Large Title مائل؛ التركيبات غير الموجودة تُرفض ولا تُصطنع).
- الوزن 590.8 في Figma يُمثَّل بـ **591** لأن Compose يستخدم أوزاناً صحيحة.
- Dynamic Type: 12 عموداً (xSmall … xxxLarge + AX1 … AX5)، وكل خلية حجم/سطر مستقلة (وليست معامل تكبير). مثال Body: 14/19 عند xSmall، 17/22 عند Large، 53/62 عند AX5.
- ربط Material: `displayLarge/headlineLarge` ← Large Title مميز، `displayMedium/headlineMedium` ← Title 1، `displaySmall/headlineSmall` ← Title 2، `titleLarge` ← Title 3، `titleMedium` ← Headline، `bodyLarge` ← Body، `bodyMedium` ← Subheadline، `bodySmall` ← Footnote، `labelLarge` ← Body مميز، `labelMedium` ← Caption 1، `labelSmall` ← Caption 2.
- المكتبة **لا تضمّن SF Pro**؛ عرض sample يضمّنها من مسارات يحددها المطور (`-Pglasmio.symbolFont` و`-Pglasmio.italicFont`)، وبدونها (في Debug) يستخدم خط النظام. تفاصيل التسميات: وزن 510 للأزرار، `ss16` (Large Symbols) لرموز التبويب، تسميات التبويب 10pt Medium/Semibold، تسميات الـ Segmented 13pt Regular/Medium.

---

## 4) مواد الزجاج (فاتح ↔ داكن)

### المواد الجاهزة (`NavigationGlassMaterial`)

| المادة | Frost | ظل: نصف قطر / إزاحة Y | شفافية الظل (فاتح/داكن) |
| --- | --- | --- | --- |
| RegularSmall (أزرار صغيرة) | 5 | 4 / 8 | 0.04 / 0.04 |
| RegularMedium (قوائم، تنبيهات) | 5 | 24 / 8 | 0.6 / 0.6 |
| RegularLarge (sheets) | 5 | 24 / 8 | 0.6 / 0.6 |
| Clear | 0.75 | 0 / 8 | 0 / 0 |

### وصفات الوجه المقيسة (من `native-materials.md`)

| الوصفة | Blur | تشبع | Black / White | تعبئة بيضاء | أقصى إضاءة |
| --- | --- | --- | --- | --- | --- |
| Regular فاتح | 5 | 1.2 | 0.4 / 1.03 | 0.2 | 1 |
| Regular داكن (صغير) | 5 | 1.3 | 0.125 / 1.125 | 0 | 0.6 |
| Regular داكن (كبير) | 5 | 1.3 | 0.125 / 1.125 | 0 | 0.35 |
| Clear | 0.75 | 1.06 | 0.125 / 1.08 | 0 | 1 |

### الشريط الجانبي (`SidebarRecipe`)

| المعامل | فاتح | داكن |
| --- | --- | --- |
| مقياس الخلفية | 0.25 | 0.25 |
| Blur الأساسي لعمود 320pt | 8 | 8 |
| Blur-fill | 16 | 16 |
| Face: black / white / saturation | 0.4 / 1.03 / 1.2 | 0.1 / 0.5 / 0.6 |
| تعبئة بيضاء | 0.2 | 0 |
| أقصى لمعان | 0.85 | 1 |

### الفرق العملي بين الفاتح والداكن في الستايل

- الخلفية: رمادي فاتح `#F2F2F6` ↔ أسود نقي؛ البطاقة: أبيض ↔ `#1C1C1E`.
- الفواصل والحدود في الداكن أبيض شفاف 17% بدل `#E6E6E6`.
- المواد: وصفة Regular فاتحة بـ white fill 0.2 وسطوع أقصى 1، والداكنة بلا white fill وسقف سطوع 0.6/0.35 (تعتيم الزجاج على خلفية داكنة).
- ألوان المحتوى داخل الزجاج تتبع البيئة (أبيض/أسود)، وفي وضع `adaptiveColorScheme = true` يحدد كل سطح فاتحاً/داكناً من لمعان ما تحته (hysteresis: `[0.2, 0.5]` في بيئة فاتحة و`[0.6, 0.9]` في داكنة).
- مفتاح التبديل: `#34C759` ↔ `#30D158`.
- تعتيم قائمة الرسالة: أسود 0.20 ↔ 0.48.
- تعبئات الزجاج التصميمية المرتبة (`NavigationGlassFill` في `NavigationGlassMaterial.kt`، وهي بديل تصميمي موثق وليست مسار الوجه الأصلي): مثال RegularSmall فاتح = أسود 25% (SrcOver) + أبيض 25% (SrcOver) + `#444444` 60% (Plus) + `#F8F8F8` 20% (Luminosity)، وداكن = `#999999` 17% (Luminosity) فقط؛ وClear = `#101010` (Plus) + أبيض 4% (Luminosity).

### الحواف والظلال واللمس

- الظل الافتراضي `Shadow.Default`: نصف قطر 4pt، إزاحة Y 8pt، شفافية 0.04 × (أسود 0.3).
- الظل الداخلي `InnerShadow.Default`: sigma 5pt، إزاحة Y 8pt، عرض 4pt، أسود 0.06.
- إضاءة علوية (highlight) تعالج لون الخلفية عبر مصفوفة vibrant وليست لوناً أبيض مطبوعاً.
- لمس الأزرار البارزة (Prominent): طبقتان "vibrant" بعد المادة وقبل المحتوى (مصفوفة كاملة + LittleGlow).
- منزلق الشفافية Clear ↔ Tinted: `GlassAppearance.glassDiffusion` (0..1، الافتراضي 0.5 = الافتراضي الأصلي).

---

## 5) الحركة (ملخص)

نوابض UIKit/SwiftUI حرفياً. أمثلة: التنبيه 404ms ومقياس 1.2→1؛ الـ sheet response 0.344s؛ التنقل 0.3s بحرج مع parallax 30%؛ القائمة 0.3s بتخميد 0.8؛ عدسة المفتاح/المنزلق رفع 0.27s وإنزال 0.5s. التفاصيل كاملة في `3-animations/ANIMATIONS.md`.

## 6) إمكانية الوصول والتكيّف

- **تقليل الشفافية** (`reduceTransparency`): أسطح معتمة مقروءة وبدون blur/refraction، وبنفس هرمية المكوّنات.
- **RTL**: مدعوم (الأيقونات `autoMirrored`، والانتقالات تنعكس).
- **Dynamic Type** عبر `dynamicTypeSize`، **وحجم خط النظام** يطبقه أندرويد مرة واحدة فقط (الإعدادات تُحوّل بدون تضاعف).
- **HDR** اختياري (`configureGlassDynamicRange`)، وإعداد الـ Demo يعطله افتراضياً.
- Android 12/12L: مواد أبسط بدون انكسار؛ API 33+ لكامل التأثيرات.

## 8) تراخيص أصول الستايل

- الكود Apache-2.0.
