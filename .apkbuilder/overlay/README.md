# Liquid Glass App

تطبيق Flutter تجريبي بتصميم Liquid Glass (واجهة RTL عربية) باستخدام حزمة
[`liquid_glass_widgets`](https://pub.dev/packages/liquid_glass_widgets).

## التشغيل

الملف يحتوي على كود التطبيق فقط (بدون مجلدات المنصات). نفّذ الأوامر التالية مرة واحدة داخل مجلد المشروع:

```bash
flutter create . --project-name liquid_glass_app --platforms=ios,android,web
flutter pub get
flutter run
```

> الأمر `flutter create .` ينشئ مجلدات `android` و`ios` و`web` ولا يستبدل `lib/main.dart` ولا `pubspec.yaml`.

## المتطلبات

- Flutter ≥ 3.41.0
- لأفضل مظهر للزجاج جرّب على جهاز حقيقي أو محاكي iOS/Android مع Impeller.

## الهيكل

```
liquid_glass_app/
├── lib/main.dart        # كود التطبيق
├── pubspec.yaml
├── analysis_options.yaml
└── README.md
```
