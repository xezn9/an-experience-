import 'package:flutter/cupertino.dart';
import 'package:liquid_glass_widgets/liquid_glass_widgets.dart';

Future<void> main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await LiquidGlassWidgets.initialize();
  runApp(LiquidGlassWidgets.wrap(child: const _App()));
}

class _App extends StatefulWidget {
  const _App();

  @override
  State<_App> createState() => _AppState();
}

class _AppState extends State<_App> {
  bool _dark = true;

  @override
  Widget build(BuildContext context) {
    return CupertinoApp(
      title: 'Liquid Glass',
      debugShowCheckedModeBanner: false,
      theme: CupertinoThemeData(
        brightness: _dark ? Brightness.dark : Brightness.light,
      ),
      builder: (context, child) =>
          Directionality(textDirection: TextDirection.rtl, child: child!),
      home: _HomePage(
        dark: _dark,
        onDarkChanged: (v) => setState(() => _dark = v),
      ),
    );
  }
}

class _HomePage extends StatefulWidget {
  const _HomePage({required this.dark, required this.onDarkChanged});

  final bool dark;
  final ValueChanged<bool> onDarkChanged;

  @override
  State<_HomePage> createState() => _HomePageState();
}

class _HomePageState extends State<_HomePage> {
  int _tab = 0;
  bool _notifications = true;
  double _volume = 0.6;

  static const _tabs = [
    GlassTab(icon: Icon(CupertinoIcons.slider_horizontal_3), label: 'التحكم'),
    GlassTab(icon: Icon(CupertinoIcons.layers_alt_fill), label: 'الأسطح'),
    GlassTab(icon: Icon(CupertinoIcons.sparkles), label: 'العدسات'),
  ];

  @override
  Widget build(BuildContext context) {
    final isDark = widget.dark;

    return GlassScaffold(
      background: AnimatedContainer(
        duration: const Duration(milliseconds: 400),
        decoration: BoxDecoration(
          gradient: LinearGradient(
            begin: Alignment.topLeft,
            end: Alignment.bottomRight,
            colors: isDark
                ? const [Color(0xFF0A0A2E), Color(0xFF1A0A3E), Color(0xFF0D1B2A)]
                : const [Color(0xFFE8F0FE), Color(0xFFF3E8FF), Color(0xFFE8F4FD)],
          ),
        ),
      ),
      appBar: GlassAppBar(title: const Text('Liquid Glass')),
      bottomBar: GlassTabBar.bottom(
        selectedIndex: _tab,
        onTabSelected: (i) => setState(() => _tab = i),
        tabs: _tabs,
      ),
      body: SingleChildScrollView(
        // المحتوى يمتد خلف الشريط العلوي والسفلي، فنضيف مسافة تنزّله تحتهما
        // (هذا يحل مشكلة أن الزر كان تحت شريط العنوان ولا يستقبل الضغط).
        padding: EdgeInsets.fromLTRB(
          20,
          MediaQuery.paddingOf(context).top + 44 + 20,
          20,
          MediaQuery.paddingOf(context).bottom + 120,
        ),
        child: _tab == 0
            ? _controls()
            : Padding(
                padding: const EdgeInsets.only(top: 160),
                child: Center(child: Text(_tabs[_tab].label ?? '')),
              ),
      ),
    );
  }

  Widget _controls() {
    return Column(
      crossAxisAlignment: CrossAxisAlignment.stretch,
      children: [
        // الزر الذي يتحول إلى قائمة
        Align(
          alignment: AlignmentDirectional.centerEnd,
          child: GlassMenu(
            autoAdjustToScreen: true,
            triggerBuilder: (context, toggleMenu) => GlassIconButton(
              icon: const Icon(CupertinoIcons.ellipsis),
              onPressed: toggleMenu,
            ),
            items: [
              GlassMenuItem(
                title: widget.dark ? 'الوضع الفاتح' : 'الوضع الداكن',
                icon: Icon(
                  widget.dark
                      ? CupertinoIcons.sun_max_fill
                      : CupertinoIcons.moon_fill,
                ),
                onTap: () => widget.onDarkChanged(!widget.dark),
              ),
              GlassMenuItem(
                title: 'مشاركة',
                icon: const Icon(CupertinoIcons.share),
                onTap: () {},
              ),
              GlassMenuDivider(),
              GlassMenuItem(
                title: 'حذف',
                icon: const Icon(CupertinoIcons.delete),
                isDestructive: true,
                onTap: () {},
              ),
            ],
          ),
        ),
        const SizedBox(height: 16),
        GlassGroupedSection(
          surfaceStyle: GlassSurfaceStyle.solid,
          header: const Text('الإعدادات'),
          children: [
            // التوجل
            MergeSemantics(
              child: GlassListTile(
                leading: const Icon(CupertinoIcons.bell_fill),
                title: const Text('الإشعارات'),
                trailing: GlassSwitch(
                  value: _notifications,
                  onChanged: (v) => setState(() => _notifications = v),
                ),
              ),
            ),
            MergeSemantics(
              child: GlassListTile(
                leading: const Icon(CupertinoIcons.moon_fill),
                title: const Text('الوضع الداكن'),
                trailing: GlassSwitch(
                  value: widget.dark,
                  onChanged: widget.onDarkChanged,
                ),
              ),
            ),
            // السلايدر
            Padding(
              padding: const EdgeInsets.all(16),
              child: Column(
                children: [
                  Row(
                    children: [
                      const Text('مستوى الصوت'),
                      const Spacer(),
                      Text('${(_volume * 100).round()}%'),
                    ],
                  ),
                  const SizedBox(height: 8),
                  GlassSlider(
                    value: _volume,
                    onChanged: (v) => setState(() => _volume = v),
                  ),
                ],
              ),
            ),
          ],
        ),
      ],
    );
  }
}
