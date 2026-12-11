# كل المكونات العامة وتواقيعها (مولّدة من الكود)


## glasmio-core/src/main/java/io/github/neoruaa/glasmio/core/GlasmioDisplayCutoutFix.kt
```kotlin
fun ProvideGlasmioDisplayCutoutFix()
```

## glasmio-core/src/main/java/io/github/neoruaa/glasmio/core/GlasmioTheme.kt
```kotlin
fun GlasmioTheme( isDark: Boolean = isSystemInDarkTheme(), colorScheme: ColorScheme = remember(isDark) { glasmioColorScheme(isDark) }, typography: Typography = glasmioTypography(), colors: GlassColors = defaultGlassColors(isDark, colorScheme.primary), appearance: GlassAppearance = GlassAppearance(), dimensions: GlassDimensions = GlassDimensions(), shapes: GlasmioShapes = GlasmioShapes(), spacing: GlasmioSpacing = GlasmioSpacing(), dynamicTypeSize: IosDynamicTypeSize? = null, letterSpacing: TextUnit = TextUnit.Unspecified, content: @Composable () -> Unit, )
```

## glasmio-core/src/main/java/io/github/neoruaa/glasmio/core/GlasmioTypography.kt
```kotlin
fun rememberGlasmioTextStyles( dynamicTypeSize: IosDynamicTypeSize? = null, typography: Typography = MaterialTheme.typography, letterSpacing: TextUnit = TextUnit.Unspecified, )
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/BottomNavigationContact.kt
```kotlin
fun BottomNavigationContact( backdrop: Backdrop, modifier: Modifier = Modifier, mergedProgress: State<Float>? = null, content: @Composable RowScope.() -> Unit, )
fun GlasmioToolbarContactRow( modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, enabled: Boolean = true, content: @Composable RowScope.() -> Unit, )
fun GlasmioToolbarContactRow( modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, enabled: Boolean = true, horizontalArrangement: Arrangement.Horizontal, content: @Composable RowScope.() -> Unit, )
fun rememberBottomControlContactMember( visualBounds: (Size) -> Rect, materialPressProgress: () -> Float, highlight: (Size) -> GlassPressHighlight, lensSourceActive: (() -> Boolean)? = null, lensSourceScale: ((Size) -> Offset)? = null, lensSourcePressProgress: (() -> Float)? = null, )
fun rememberBottomControlContactMember( visualBounds: (Size) -> Rect, materialPressProgress: () -> Float, highlight: (Size) -> GlassPressHighlight, lensSourceActive: (() -> Boolean)? = null, lensSourceScale: ((Size) -> Offset)? = null, lensSourcePressProgress: (() -> Float)? = null, sourceSize: (() -> Size)?, )
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/GlassBackdrop.kt
```kotlin
fun GlasmioBackdropProvider( backdrop: Backdrop, content: @Composable () -> Unit, )
fun GlasmioBackdropHost( modifier: Modifier = Modifier, sampledContent: @Composable BoxScope.(LayerBackdrop) -> Unit, overlayContent: @Composable BoxScope.(LayerBackdrop) -> Unit, )
fun GlasmioBackdropHost( sampledContentClipped: Boolean, modifier: Modifier = Modifier, sampledContent: @Composable BoxScope.(LayerBackdrop) -> Unit, overlayContent: @Composable BoxScope.(LayerBackdrop) -> Unit, )
fun GlasmioBackdropHost( sampledColor: Color, modifier: Modifier = Modifier, overlayContent: @Composable BoxScope.(LayerBackdrop) -> Unit, )
fun rememberCrossWindowBackdrop(backdrop: Backdrop)
fun rememberStationaryBackdrop( backdrop: Backdrop, samplingCoordinates: () -> LayoutCoordinates?, )
fun rememberRasterizedBackdrop(source: LayerBackdrop, enabled: Boolean = true)
fun rememberSharedGlassBackdrop(base: Backdrop, source: LayerBackdrop)
fun rememberDetachedSharedGlassBackdrop(backdrop: Backdrop, enabled: () -> Boolean)
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/GlassMorphRenderer.kt
```kotlin
fun rememberGlassMorphRenderer( backdrop: Backdrop, active: Boolean, blurRadius: Dp = 5.dp, renderScale: Float = DefaultGlassRenderScale, programs: LiquidMenuShaderPrograms? = null, materialPreset: NavigationGlassMaterial? = null, isDark: Boolean = false, darkFraction: Float = if (isDark) 1f else 0f, )
fun rememberMorphingNavigationGlass( backdrop: Backdrop, active: Boolean, shape: Shape, tint: Color, navigationMaterial: Boolean, pressProgress: () -> Float, layerBlock: GraphicsLayerScope.() -> Unit, isDark: Boolean = false, tintMultiplier: Float = 1.25f, lensSource: Boolean = false, captureWidth: Dp? = null, verticalTravel: Dp = 0.dp, morphProgress: () -> Float = { 0f }, backdropPosition: (() -> Offset)? = null, material: NavigationGlassMaterial? = null, materialTint: Color? = null, refractionHeight: Dp = Dp.Unspecified, refractionAmount: Dp = Dp.Unspecified, frostRadius: Dp? = null, darkFraction: Float = if (isDark) 1f else 0f, )
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/GlassSurface.kt
```kotlin
fun rememberNavigationInnerShadows( enabled: Boolean, renderScale: Float = 1f, )
fun GlassSurface( modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, shape: Shape = ContinuousRoundedRectangle(LocalGlassDimensions.current.regularCornerRadius), style: GlassSurfaceStyle = LocalGlassSurfaceStyle.current, navigationSurfaceColor: Color? = null, navigationSurfaceAlphaMultiplier: Float = 1.25f, emphasis: GlassEmphasis = GlassEmphasis.Regular, enabled: Boolean = true, refractionHeight: Dp = Dp.Unspecified, refractionAmount: Dp = Dp.Unspecified, opticalHighlightBoost: Float = 0f, sampleBackdrop: Boolean = true, exportedBackdrop: LayerBackdrop? = null, onVisualBoundsChanged: ((Rect, GlassPressHighlight) -> Unit)? = null, pressHighlight: (() -> GlassPressHighlight?)? = null, cancelPressFeedback: Boolean = false, pressResetKey: Any? = null, groupSurfaceSeparation: (() -> Float)? = LocalToolbarActionSeparation.current, morphProgress: androidx.compose.runtime.State<Float>? = null, morphCaptureWidth: Dp? = null, morphVerticalTravel: Dp = 0.dp, nativeNavigationFlex: Boolean = false, onClick: (() -> Unit)? = null, onLongClick: (() -> Unit)? = null, contentAlignment: Alignment = Alignment.Center, detailAction: Boolean = false, material: NavigationGlassMaterial? = null, frostRadius: Dp? = null, preserveBackdropColors: Boolean = false, content: @Composable BoxScope.() -> Unit, )
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/IosToolbarActionGroup.kt
```kotlin
fun rememberGlasmioMenuAnchorState()
fun Modifier.glasmioMenuAnchor(state: GlasmioMenuAnchorState)
fun Modifier.glasmioMenuAnchor( state: GlasmioMenuAnchorState, onOpenMenu: (() -> Unit)?, )
fun GlasmioToolbarActionGroup( modifier: Modifier = Modifier, style: GlasmioToolbarActionStyle = GlasmioToolbarActionStyle.Merged, separationProgress: Float? = null, content: @Composable RowScope.() -> Unit, )
fun GlasmioToolbarActionHost( modifier: Modifier = Modifier, style: GlasmioToolbarActionStyle = GlasmioToolbarActionStyle.Merged, separationProgress: Float? = null, presentationBounds: (() -> Rect)? = null, presentationTransform: (() -> ToolbarActionTransform)? = null, content: @Composable () -> Unit, )
fun rememberToolbarActionMember( eligible: Boolean, material: ToolbarActionMaterial, separation: (() -> Float)?, highlight: InteractiveHighlight, )
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/LiquidMenuMorphSurface.kt
```kotlin
fun LiquidMenuMorphSurface( motion: LiquidMenuMorphMotion, screenOrigin: Offset, backdrop: Backdrop, exportChildBackdrop: Boolean, sourcePortal: ToolbarMenuPortal?, shaderPrograms: LiquidMenuShaderPrograms?, menuScale: () -> Float, transformOrigin: TransformOrigin, highlight: InteractiveHighlight, sourceHasGlassBackground: Boolean = true, sourceMaterial: NavigationGlassMaterial? = null, sourceFrostRadius: Dp? = null, sourceMaterialPaint: (DrawScope.(Float) -> Unit)? = null, sourceUsesShadowLift: Boolean = true, sourceUsesInnerShadows: Boolean = true, sourceMaterialEffect: ((Float) -> RenderEffect)? = null, materialContext: GlassMaterialContext? = null, sourceNativeMaterial: GlassMaterialSource? = null, sourceBackdrop: Backdrop? = null, contentModifier: Modifier = Modifier, panelTransform: (GraphicsLayerScope.() -> Unit)? = null, menuScaleOrigin: TransformOrigin = transformOrigin, content: @Composable ColumnScope.(LayerBackdrop) -> Unit, )
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/MenuAnchorGesture.kt
```kotlin
fun Modifier.glasmioMenuGesture( state: GlasmioMenuAnchorState, onOpenMenu: () -> Unit, )
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/SettledBackdrop.kt
```kotlin
fun rememberSettledBackdrop( backdrop: Backdrop, sourceView: View, isSettled: () -> Boolean, )
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/SheetBackdropRenderer.kt
```kotlin
fun rememberSheetBackdropRenderer(backdrop: Backdrop, blurRadius: Dp)
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/render/AdaptiveGlass.kt
```kotlin
fun rememberGlassMaterialContext( sampleBackdrop: Boolean = true, inheritLuminance: Boolean = true, )
fun ProvideGlassMaterialContext(context: GlassMaterialContext, content: @Composable () -> Unit)
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/render/BackdropLuminance.kt
```kotlin
fun rememberBackdropLuminance()
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/render/backdrops/Backdrop.kt
```kotlin
fun rememberBackdrop( backdrop: Backdrop, onDraw: DrawScope.(drawBackdrop: DrawScope.() -> Unit) -> Unit )
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/render/backdrops/CanvasBackdrop.kt
```kotlin
fun rememberCanvasBackdrop( onDraw: DrawScope.() -> Unit )
fun rememberCanvasBackdrop(color: Color)
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/render/backdrops/CombinedBackdrop.kt
```kotlin
fun rememberCombinedBackdrop( backdrop1: Backdrop, backdrop2: Backdrop )
fun rememberCombinedBackdrop( backdrop1: Backdrop, backdrop2: Backdrop, backdrop3: Backdrop )
fun rememberCombinedBackdrop(vararg backdrops: Backdrop)
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/render/backdrops/LayerBackdrop.kt
```kotlin
fun rememberLayerBackdrop( graphicsLayer: GraphicsLayer = rememberGraphicsLayer(), onDraw: ContentDrawScope.() -> Unit = DefaultOnDraw )
fun rememberStaticLayerBackdrop()
```

## glasmio-glass/src/main/java/io/github/neoruaa/glasmio/glass/render/backdrops/SidebarBackgroundExtensionBackdrop.kt
```kotlin
fun rememberSidebarBackgroundExtensionBackdrop( source: Backdrop, contentBoundsInWindow: () -> Rect, consumerBoundsInWindow: () -> Rect, isLeftEdge: Boolean = true, )
```

## glasmio-icons/src/main/java/io/github/neoruaa/glasmio/icons/GlasmioIcons.kt
```kotlin
fun GlasmioIconProvider( resolver: GlasmioIconResolver = MaterialGlasmioIconResolver, symbolTypeface: Typeface? = null, defaultTint: @Composable () -> Color = { LocalContentColor.current }, content: @Composable () -> Unit, )
fun GlasmioIcon( systemName: String, contentDescription: String?, modifier: Modifier = Modifier, tint: Color = LocalGlasmioIconTint.current(), size: Dp = 24.dp, )
```

## glasmio-icons/src/main/java/io/github/neoruaa/glasmio/icons/SfSymbol.kt
```kotlin
fun SfIcon( symbol: SfSymbol, contentDescription: String?, modifier: Modifier = Modifier, tint: Color = LocalGlasmioIconTint.current(), size: Dp = 24.dp, fontSize: TextUnit = TextUnit.Unspecified, weight: FontWeight? = null, mirrored: Boolean = false, fontFeatureSettings: String = "'ss16' 1", fitGlyphToBounds: Boolean = true, inkHeight: Dp? = null, )
fun SfIcon( systemName: String, contentDescription: String?, modifier: Modifier = Modifier, tint: Color = LocalGlasmioIconTint.current(), size: Dp = 24.dp, fontSize: TextUnit = TextUnit.Unspecified, weight: FontWeight? = null, mirrored: Boolean = false, fontFeatureSettings: String = "'ss16' 1", fitGlyphToBounds: Boolean = true, inkHeight: Dp? = null, )
fun SfLeadingCheckmark(size: Dp, weight: FontWeight, tint: Color, modifier: Modifier = Modifier)
```

## glasmio-preference/src/main/java/io/github/neoruaa/glasmio/preference/Preference.kt
```kotlin
fun GlasmioPreferenceEntry( modifier: Modifier = Modifier, title: @Composable () -> Unit, description: String? = null, content: (@Composable () -> Unit)? = null, icon: (@Composable () -> Unit)? = null, trailingContent: (@Composable () -> Unit)? = null, onClick: (() -> Unit)? = null, isEnabled: Boolean = true, showTopSeparator: Boolean = true, )
fun <T> GlasmioListPreference( modifier: Modifier = Modifier, title: @Composable () -> Unit, description: String? = null, icon: (@Composable () -> Unit)? = null, selectedValue: T, values: List<T>, valueText: @Composable (T) -> String, onValueSelected: (T) -> Unit, isEnabled: Boolean = true, showTopSeparator: Boolean = true, )
fun GlasmioSwitchPreference( modifier: Modifier = Modifier, title: @Composable () -> Unit, description: String? = null, icon: (@Composable () -> Unit)? = null, checked: Boolean, onCheckedChange: (Boolean) -> Unit, isEnabled: Boolean = true, showTopSeparator: Boolean = true, )
fun GlasmioSwitchPreference( modifier: Modifier = Modifier, title: @Composable () -> Unit, description: String? = null, icon: (@Composable () -> Unit)? = null, checked: Boolean, onCheckedChange: (Boolean) -> Unit, isEnabled: Boolean = true, showTopSeparator: Boolean = true, rowClickable: Boolean = false, switchContentDescription: String? = null, )
fun GlasmioEditTextPreference( modifier: Modifier = Modifier, title: @Composable () -> Unit, icon: (@Composable () -> Unit)? = null, value: String, onValueChange: (String) -> Unit, singleLine: Boolean = true, isInputValid: (String) -> Boolean = { it.isNotEmpty() }, isEnabled: Boolean = true, showTopSeparator: Boolean = true, )
fun GlasmioPreferenceGroupTitle( title: String, modifier: Modifier = Modifier, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/AppBar.kt
```kotlin
fun rememberGlasmioAppBarScrollBehavior( state: TopAppBarState = rememberTopAppBarState(), canScroll: () -> Boolean = { true }, snapAnimationSpec: AnimationSpec<Float>? = spring(stiffness = Spring.StiffnessMediumLow), flingAnimationSpec: DecayAnimationSpec<Float>? = rememberSplineBasedDecay(), )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/BottomSheetState.kt
```kotlin
fun rememberGlasmioBottomSheetState( dismissedBound: Dp, expandedBound: Dp, collapsedBound: Dp = dismissedBound, initialAnchor: Int = dismissedAnchor, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioAdaptiveNavigation.kt
```kotlin
fun glasmioNavigationLayout()
fun glasmioNavigationBarStyle()
fun rememberGlasmioAdaptiveNavigationState(initiallyExpanded: Boolean = false)
fun Modifier.glasmioAdaptiveContent()
fun GlasmioAdaptiveNavigationScaffold( state: GlasmioAdaptiveNavigationState, sidebar: @Composable () -> Unit, modifier: Modifier = Modifier, layout: GlasmioNavigationLayout = glasmioNavigationLayout(), sidebarEnabled: Boolean = true, sidebarWidth: Dp = Dp.Unspecified, sidebarTransition: GlasmioSidebarTransition = GlasmioSidebarTransition.Automatic, extendContentUnderSidebar: Boolean = false, contentBackdrop: LayerBackdrop? = null, overlay: @Composable BoxScope.() -> Unit = {}, content: @Composable BoxScope.() -> Unit, )
fun GlasmioAdaptiveNavigationScaffold( state: GlasmioAdaptiveNavigationState, sidebar: @Composable () -> Unit, modifier: Modifier = Modifier, layout: GlasmioNavigationLayout = glasmioNavigationLayout(), hideStatusBarInHorizontalLayout: Boolean, sidebarEnabled: Boolean = true, sidebarWidth: Dp = Dp.Unspecified, sidebarTransition: GlasmioSidebarTransition = GlasmioSidebarTransition.Automatic, extendContentUnderSidebar: Boolean = false, contentBackdrop: LayerBackdrop? = null, overlay: @Composable BoxScope.() -> Unit = {}, content: @Composable BoxScope.() -> Unit, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioFloatingSearch.kt
```kotlin
fun GlasmioFloatingSearch( active: Boolean, query: TextFieldValue, onQueryChange: (TextFieldValue) -> Unit, onSearch: (String) -> Unit, onDismiss: () -> Unit, placeholder: String, cancelLabel: String, modifier: Modifier = Modifier, autoFocus: Boolean = true, backdrop: Backdrop = LocalGlassBackdrop.current, extraBottomSpacing: Dp = 0.dp, resultsBottomSpacing: Dp = LocalGlassDimensions.current.iconButtonSize + 8.dp, handleBack: Boolean = false, transition: GlasmioSearchTransition? = null, sourceBoundsInWindow: Rect? = null, results: @Composable BoxScope.(PaddingValues) -> Unit = {}, glassFusion: Boolean = true, content: @Composable BoxScope.() -> Unit, )
fun <T> GlasmioNavigationBarWithTrailingItem( items: List<GlasmioTabItem<T>>, trailingItem: GlasmioTabItem<T>, selectedKey: T, onSelected: (T) -> Unit, onExpand: () -> Unit, compactProgress: State<Float>, modifier: Modifier = Modifier, detachTrailingItem: Boolean = true, compactSize: Dp = CompactBottomControlSize, backdrop: Backdrop = LocalGlassBackdrop.current, onItemBoundsChanged: ((T, Rect) -> Unit)? = null, )
fun <T> GlasmioNavigationBarWithTrailingItem( items: List<GlasmioTabItem<T>>, trailingItem: GlasmioTabItem<T>, selectedKey: T, onSelected: (T) -> Unit, onReselect: ((T) -> Unit)?, onExpand: () -> Unit, compactProgress: State<Float>, modifier: Modifier = Modifier, detachTrailingItem: Boolean = true, compactSize: Dp = CompactBottomControlSize, backdrop: Backdrop = LocalGlassBackdrop.current, onItemBoundsChanged: ((T, Rect) -> Unit)? = null, )
fun <T> GlasmioNavigationBarWithTrailingItem( items: List<GlasmioTabItem<T>>, trailingItem: GlasmioTabItem<T>, selectedKey: T, onSelected: (T) -> Unit, onExpand: () -> Unit, compactProgress: State<Float>, style: GlasmioNavigationBarStyle, onReselect: ((T) -> Unit)? = null, modifier: Modifier = Modifier, detachTrailingItem: Boolean = true, compactSize: Dp = CompactBottomControlSize, backdrop: Backdrop = LocalGlassBackdrop.current, onItemBoundsChanged: ((T, Rect) -> Unit)? = null, )
fun GlasmioFloatingSearchButton( compactProgress: State<Float>, onClick: () -> Unit, contentDescription: String, modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioHeaderSearch.kt
```kotlin
fun rememberGlasmioHeaderSearch( active: Boolean, initialQuery: TextFieldValue, onQueryChange: (TextFieldValue) -> Unit, onSearch: (String) -> Unit, onDismiss: () -> Unit, placeholder: String, cancelLabel: String, autoFocus: Boolean = true, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioHorizontalScroller.kt
```kotlin
fun Modifier.glasmioHorizontalEdgeToEdge( insets: WindowInsets = WindowInsets.safeDrawing, includeSidebar: Boolean = true, )
fun glasmioHorizontalContentPadding( contentPadding: PaddingValues = PaddingValues(), insets: WindowInsets = WindowInsets.safeDrawing, includeSidebar: Boolean = true, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioNavigationBackMenu.kt
```kotlin
fun <T : Any> GlasmioNavigationBackMenu( backStack: List<T>, pageTitle: (T) -> String, onBackStackChange: (List<T>) -> Unit, backdrop: Backdrop = LocalBlurBackdrop.current, backLabel: String = "Back", pageIcon: (T) -> String? = { null }, content: @Composable (backAction: (T) -> GlasmioHeaderAction) -> Unit, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioNavigationScaffold.kt
```kotlin
fun GlasmioPageTitle(entryKey: Any, modifier: Modifier = Modifier)
fun GlasmioNavigationScaffold( motion: GlasmioHeaderMotion, header: @Composable (entryKey: Any) -> GlasmioHeaderSpec, modifier: Modifier = Modifier, bottomBar: @Composable BoxScope.() -> Unit = {}, topBar: (@Composable (availableWidth: Dp) -> Unit)? = null, topBarPreferredWidth: Dp? = null, contentBackdrop: LayerBackdrop = rememberLayerBackdrop(), content: @Composable (PaddingValues) -> Unit, )
fun GlasmioPageBody( contentPadding: PaddingValues, modifier: Modifier = Modifier, backgroundColor: androidx.compose.ui.graphics.Color = LocalGlassColors.current.groupedBackground, backgroundBrush: androidx.compose.ui.graphics.Brush? = null, topBarBlurProgress: Float = 0f, backdrop: LayerBackdrop? = null, background: (@Composable BoxScope.() -> Unit)? = null, content: @Composable BoxScope.(PaddingValues) -> Unit, )
fun GlasmioPageBody( contentPadding: PaddingValues, topBarBlurProgress: () -> Float, modifier: Modifier = Modifier, backgroundColor: androidx.compose.ui.graphics.Color = LocalGlassColors.current.groupedBackground, backgroundBrush: androidx.compose.ui.graphics.Brush? = null, backdrop: LayerBackdrop? = null, background: (@Composable BoxScope.() -> Unit)? = null, content: @Composable BoxScope.(PaddingValues) -> Unit, )
fun GlasmioPageBody( contentPadding: PaddingValues, scrollBarState: ScrollableState?, topBarBlurProgress: () -> Float = { 0f }, modifier: Modifier = Modifier, backgroundColor: Color = LocalGlassColors.current.groupedBackground, backgroundBrush: Brush? = null, backdrop: LayerBackdrop? = null, background: (@Composable BoxScope.() -> Unit)? = null, reverseScrolling: Boolean = false, content: @Composable BoxScope.(PaddingValues) -> Unit, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioNavigationScrollState.kt
```kotlin
fun rememberGlasmioNavigationScrollState( listState: LazyListState, enabled: Boolean = true, scrollableRangePx: (() -> Float)? = null, )
fun rememberGlasmioNavigationScrollState( scrollState: ScrollableState?, enabled: Boolean = true, scrollableRangePx: (() -> Float)? = null, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioPageSafeArea.kt
```kotlin
fun glasmioNavigationBarBottomMargin(insets: WindowInsets = WindowInsets.navigationBars)
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioPullToRefreshBox.kt
```kotlin
fun GlasmioPullToRefreshBox( isRefreshing: Boolean, onRefresh: () -> Unit, modifier: Modifier = Modifier, indicatorPadding: PaddingValues = PaddingValues(0.dp), content: @Composable BoxScope.() -> Unit, )
fun GlasmioProgressIndicator( modifier: Modifier = Modifier, color: Color = LocalGlassColors.current.content, size: Dp = RefreshRingSize, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioScaffold.kt
```kotlin
fun GlasmioScaffold( modifier: Modifier = Modifier, topBar: @Composable () -> Unit = {}, bottomBar: @Composable () -> Unit = {}, contentWindowInsets: WindowInsets = WindowInsets.glasmioPageSafeDrawing, containerColor: Color = LocalGlassColors.current.groupedBackground, content: @Composable (PaddingValues) -> Unit, )
fun GlasmioScaffold( modifier: Modifier = Modifier, topBar: @Composable () -> Unit = {}, bottomBar: @Composable () -> Unit = {}, contentWindowInsets: WindowInsets = WindowInsets.glasmioPageSafeDrawing, containerColor: Color = LocalGlassColors.current.groupedBackground, edgeBlur: Boolean, content: @Composable (PaddingValues) -> Unit, )
fun GlasmioListPage( modifier: Modifier = Modifier, contentPadding: PaddingValues = PaddingValues(0.dp), state: LazyListState = rememberLazyListState(), content: LazyListScope.() -> Unit, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioSearchTransition.kt
```kotlin
fun rememberGlasmioSearchTransition(active: Boolean)
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/GlasmioVerticalScrollBar.kt
```kotlin
fun GlasmioVerticalScrollBar( state: ScrollableState, modifier: Modifier = Modifier, trackPadding: PaddingValues = PaddingValues(0.dp), reverseScrolling: Boolean = false, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/IosPinnedListPage.kt
```kotlin
fun rememberGlasmioHeaderScrollEdge( state: LazyListState, distance: Dp = GlasmioHeaderCollapseDefaults.EnterBreakpoint, )
fun rememberGlasmioHeaderScrollEdgeState( state: LazyListState, distance: Dp = GlasmioHeaderCollapseDefaults.EnterBreakpoint, )
fun rememberGlasmioHeaderScrollEdge( state: LazyGridState, distance: Dp = GlasmioHeaderCollapseDefaults.EnterBreakpoint, )
fun rememberGlasmioHeaderScrollEdgeState( state: LazyGridState, distance: Dp = GlasmioHeaderCollapseDefaults.EnterBreakpoint, )
fun rememberGlasmioHeaderCollapse( state: LazyListState, enterBreakpoint: Dp = GlasmioHeaderCollapseDefaults.EnterBreakpoint, exitBreakpoint: Dp = GlasmioHeaderCollapseDefaults.ExitBreakpoint, animationSpec: AnimationSpec<Float> = GlasmioHeaderCollapseDefaults.Spring, )
fun rememberGlasmioHeaderCollapseState( state: LazyListState, enterBreakpoint: Dp = GlasmioHeaderCollapseDefaults.EnterBreakpoint, exitBreakpoint: Dp = GlasmioHeaderCollapseDefaults.ExitBreakpoint, animationSpec: AnimationSpec<Float> = GlasmioHeaderCollapseDefaults.Spring, )
fun rememberGlasmioHeaderCollapse( state: LazyGridState, enterBreakpoint: Dp = GlasmioHeaderCollapseDefaults.EnterBreakpoint, exitBreakpoint: Dp = GlasmioHeaderCollapseDefaults.ExitBreakpoint, animationSpec: AnimationSpec<Float> = GlasmioHeaderCollapseDefaults.Spring, )
fun rememberGlasmioGridCollapseProgress( gridState: LazyGridState, collapseDistance: Dp = GlasmioHeaderCollapseDefaults.EnterBreakpoint, exitBreakpoint: Dp = GlasmioHeaderCollapseDefaults.ExitBreakpoint, )
fun GlasmioPinnedListPage( title: String, bottomPadding: Dp = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding(), horizontalContentPadding: Dp = IosPageHorizontalPadding, modifier: Modifier = Modifier, subtitle: String? = null, listState: LazyListState = rememberLazyListState(), showsLargeTitle: Boolean = true, collapseEnterBreakpoint: Dp = GlasmioHeaderCollapseDefaults.EnterBreakpoint, collapseExitBreakpoint: Dp = GlasmioHeaderCollapseDefaults.ExitBreakpoint, collapseAnimationSpec: AnimationSpec<Float> = GlasmioHeaderCollapseDefaults.Spring, largeTitleHorizontalPadding: Dp = 4.dp, verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(10.dp), onNavigateBack: (() -> Unit)? = null, navigateBackContentDescription: String = "Back", actions: @Composable RowScope.() -> Unit = {}, actionsStyle: GlasmioToolbarActionStyle = GlasmioToolbarActionStyle.Merged, actionsSeparationProgress: Float? = null, backgroundColor: Color? = null, backgroundBrush: Brush? = null, bottomPaddingValues: PaddingValues? = null, content: LazyListScope.() -> Unit, )
fun GlasmioPinnedPage( title: String, bottomPadding: Dp = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding(), modifier: Modifier = Modifier, subtitle: String? = null, onNavigateBack: (() -> Unit)? = null, navigateBackContentDescription: String = "Back", actions: @Composable RowScope.() -> Unit = {}, actionsStyle: GlasmioToolbarActionStyle = GlasmioToolbarActionStyle.Merged, actionsSeparationProgress: Float? = null, collapseProgress: Float = 1f, collapseProgressProvider: (() -> Float)? = null, backgroundColor: Color? = null, topBarBlurProgress: Float = 0f, topBarBlurProgressProvider: (() -> Float)? = null, backgroundBrush: Brush? = null, background: (@Composable BoxScope.() -> Unit)? = null, content: @Composable BoxScope.(PaddingValues) -> Unit, )
fun GlasmioPinnedPage( title: String, scrollBarState: ScrollableState?, bottomPadding: Dp = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding(), modifier: Modifier = Modifier, subtitle: String? = null, onNavigateBack: (() -> Unit)? = null, navigateBackContentDescription: String = "Back", actions: @Composable RowScope.() -> Unit = {}, actionsStyle: GlasmioToolbarActionStyle = GlasmioToolbarActionStyle.Merged, actionsSeparationProgress: Float? = null, collapseProgress: Float = 1f, collapseProgressProvider: (() -> Float)? = null, backgroundColor: Color? = null, topBarBlurProgress: Float = 0f, topBarBlurProgressProvider: (() -> Float)? = null, backgroundBrush: Brush? = null, background: (@Composable BoxScope.() -> Unit)? = null, bottomPaddingValues: PaddingValues? = null, reverseScrolling: Boolean = false, content: @Composable BoxScope.(PaddingValues) -> Unit, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/PageOverscrollHost.kt
```kotlin
fun GlasmioOverscrollHost( modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/PullToRefreshRebound.kt
```kotlin
fun Modifier.pullToRefreshRebound( state: PullToRefreshState, isRefreshing: Boolean, enabled: Boolean = true, )
```

## glasmio-scaffold/src/main/java/io/github/neoruaa/glasmio/scaffold/navigation/GlasmioNavDisplay.kt
```kotlin
fun <T : Any> GlasmioNavDisplay( backStack: List<T>, motion: GlasmioNavHeaderMotion, modifier: Modifier = Modifier, contentAlignment: Alignment = Alignment.TopStart, onBack: () -> Unit = { if (backStack is MutableList<T>) { backStack.removeLastOrNull() } }, entryDecorators: List<NavEntryDecorator<T>> = listOf(rememberSaveableStateHolderNavEntryDecorator()), sizeTransform: SizeTransform? = null, transitionSpec: AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = iosTransitionSpec(LocalLayoutDirection.current, LocalDensity.current.density), popTransitionSpec: AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = iosPopTransitionSpec(LocalLayoutDirection.current, LocalDensity.current.density), predictivePopTransitionSpec: AnimatedContentTransitionScope<Scene<T>>.(@NavigationEvent.SwipeEdge Int) -> ContentTransform = iosPredictivePopTransitionSpec(LocalLayoutDirection.current, LocalDensity.current.density), transitionEffects: NavDisplayTransitionEffects = IosNavigationTransitionEffects, swipeBackEnabled: Boolean = true, retainedTabKeys: Set<Any> = emptySet(), entryProvider: (key: T) -> NavEntry<T>, )
fun <T : Any> GlasmioDecoratedNavDisplay( entries: List<NavEntry<T>>, motion: GlasmioNavHeaderMotion, modifier: Modifier = Modifier, contentAlignment: Alignment = Alignment.TopStart, sizeTransform: SizeTransform? = null, transitionSpec: AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = iosTransitionSpec(LocalLayoutDirection.current, LocalDensity.current.density), popTransitionSpec: AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = iosPopTransitionSpec(LocalLayoutDirection.current, LocalDensity.current.density), predictivePopTransitionSpec: AnimatedContentTransitionScope<Scene<T>>.(@NavigationEvent.SwipeEdge Int) -> ContentTransform = iosPredictivePopTransitionSpec(LocalLayoutDirection.current, LocalDensity.current.density), transitionEffects: NavDisplayTransitionEffects = IosNavigationTransitionEffects, swipeBackEnabled: Boolean = true, retainedTabKeys: Set<Any> = emptySet(), onBack: () -> Unit, )
fun <T : Any> GlasmioNavDisplay( sceneState: SceneState<T>, motion: GlasmioNavHeaderMotion, navigationEventState: NavigationEventState<SceneInfo<T>>, modifier: Modifier = Modifier, contentAlignment: Alignment = Alignment.TopStart, sizeTransform: SizeTransform? = null, transitionSpec: AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = iosTransitionSpec(LocalLayoutDirection.current, LocalDensity.current.density), popTransitionSpec: AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = iosPopTransitionSpec(LocalLayoutDirection.current, LocalDensity.current.density), predictivePopTransitionSpec: AnimatedContentTransitionScope<Scene<T>>.(@NavigationEvent.SwipeEdge Int) -> ContentTransform = iosPredictivePopTransitionSpec(LocalLayoutDirection.current, LocalDensity.current.density), transitionEffects: NavDisplayTransitionEffects = IosNavigationTransitionEffects, swipeBackEnabled: Boolean = true, retainedTabKeys: Set<Any> = emptySet(), onBack: (() -> Unit)? = null, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/ControlLensBackground.kt
```kotlin
fun Modifier.glasmioControlBackground(color: Color, shape: Shape = RectangleShape)
fun Modifier.glasmioControlBackground(brush: Brush, shape: Shape = RectangleShape, alpha: Float = 1f)
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlasmioAdaptiveSlider.kt
```kotlin
fun GlasmioAdaptiveSlider( value: Float?, onValueChange: (Float) -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, deferSelection: Boolean = false, onValueChangeFinished: (() -> Unit)? = null, backdrop: Backdrop = LocalGlassBackdrop.current, showLabels: Boolean = false, labels: List<String> = listOf("0%", "50%", "100%"), captionOverride: String? = null, discrete: Boolean = false, thumbContent: (@Composable () -> Unit)? = null, )
fun <T> GlasmioSegmentedControl( items: List<Pair<T, String>>, selected: T?, onSelected: (T) -> Unit, adaptiveItem: T, adaptiveValue: Float?, onAdaptiveValueChange: (Float) -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, adaptiveEnabled: Boolean = enabled, deferSelection: Boolean = false, hiddenItems: Set<T> = emptySet(), onAdaptiveValueChangeFinished: (() -> Unit)? = null, backdrop: Backdrop = LocalGlassBackdrop.current, showLabels: Boolean = false, captionOverride: String? = null, adaptiveLabels: List<String> = listOf("0%", "50%", "100%"), itemContent: (@Composable BoxScope.(value: T, selected: Boolean) -> Unit)? = null, adaptiveDiscrete: Boolean = false, thumbContent: (@Composable () -> Unit)? = null, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlasmioMessageBubble.kt
```kotlin
fun GlasmioMessageBubble( outgoing: Boolean, modifier: Modifier = Modifier, color: Color = Color.Unspecified, contentColor: Color = Color.Unspecified, showTail: Boolean = true, contentPadding: PaddingValues = MessageBubbleDefaults.contentPadding(outgoing, showTail), content: @Composable ColumnScope.() -> Unit, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlasmioMessageContextMenu.kt
```kotlin
fun GlasmioMessageContextMenu( outgoing: Boolean, expanded: Boolean, onExpandedChange: (Boolean) -> Unit, actions: List<GlasmioCascadingMenuItem>, modifier: Modifier = Modifier, reactions: List<GlasmioMessageReaction> = emptyList(), onReaction: ((GlasmioMessageReaction) -> Unit)? = null, selectedReaction: String? = null, onMoreReactions: (() -> Unit)? = null, shape: Shape = MessageBubbleDefaults.shape(outgoing), backdrop: Backdrop = LocalBlurBackdrop.current, anchor: @Composable (open: () -> Unit) -> Unit, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlasmioSheetState.kt
```kotlin
fun rememberGlasmioSheetState( skipPartiallyExpanded: Boolean = true, initialValue: GlasmioSheetValue = if (skipPartiallyExpanded) GlasmioSheetValue.Large else GlasmioSheetValue.Medium, confirmValueChange: (GlasmioSheetValue) -> Boolean = { true }, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlasmioSidebar.kt
```kotlin
fun GlasmioSidebar( modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, backgroundAlpha: () -> Float = { 1f }, contentAlpha: () -> Float = { 1f }, pressResetKey: Any? = null, onContentPreview: ((GraphicsLayer, IntSize) -> Unit)? = null, drawContentInPlace: Boolean = true, content: @Composable () -> Unit, )
fun GlasmioSidebarToolbar( modifier: Modifier = Modifier, leading: @Composable RowScope.() -> Unit = {}, trailing: @Composable RowScope.() -> Unit = {}, )
fun GlasmioSidebarRow( title: String, symbol: SfSymbol, selected: Boolean = false, detail: String? = null, onClick: () -> Unit, modifier: Modifier = Modifier, )
fun GlasmioSidebarRow( title: String, selected: Boolean = false, onClick: (() -> Unit)? = null, modifier: Modifier = Modifier, leading: @Composable () -> Unit, trailing: @Composable () -> Unit = {}, leadingControl: @Composable () -> Unit = {}, contentIndent: Dp = 0.dp, )
fun GlasmioSidebarSectionHeader( title: String, expanded: Boolean = true, onExpandedChange: ((Boolean) -> Unit)? = null, detail: String? = null, modifier: Modifier = Modifier, )
fun GlasmioSidebarSearchField( query: String, onQueryChange: (String) -> Unit, onSearch: (() -> Unit)? = null, placeholder: String = "Search", modifier: Modifier = Modifier, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlasmioSidebarMorphSurface.kt
```kotlin
fun GlasmioSidebarMorphSurface( backdrop: Backdrop, bounds: () -> Rect, cornerRadius: () -> Float, sidebarMaterialProgress: () -> Float, modifier: Modifier = Modifier, sidebarBackdrop: Backdrop = backdrop, tabsColors: GlassColors = LocalGlassColors.current, tabsAppearance: GlassAppearance = LocalGlassAppearance.current, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlasmioSidebarToggleIcon.kt
```kotlin
fun GlasmioSidebarToggleIcon( modifier: Modifier = Modifier, tint: Color = LocalGlassColors.current.content, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlasmioTabBar.kt
```kotlin
fun <T> GlasmioTabBar( items: List<GlasmioTabItem<T>>, selectedKey: T, onSelected: (T) -> Unit, onSearchClick: () -> Unit, searchKey: T, modifier: Modifier = Modifier, searchLabel: String = "Search", onSidebarToggle: (() -> Unit)? = null, sidebarToggleLabel: String = "Show Sidebar", backdrop: Backdrop = LocalGlassBackdrop.current, onSearchBoundsChanged: ((Rect) -> Unit)? = null, )
fun <T> GlasmioTabBar( items: List<GlasmioTabItem<T>>, selectedKey: T, onSelected: (T) -> Unit, onReselect: ((T) -> Unit)?, onSearchClick: () -> Unit, searchKey: T, modifier: Modifier = Modifier, searchLabel: String = "Search", onSidebarToggle: (() -> Unit)? = null, sidebarToggleLabel: String = "Show Sidebar", backdrop: Backdrop = LocalGlassBackdrop.current, onSearchBoundsChanged: ((Rect) -> Unit)? = null, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlasmioVolumeSlider.kt
```kotlin
fun GlasmioVolumeSlider( value: Float, onValueChange: (Float) -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, onValueChangeFinished: (() -> Unit)? = null, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlassBottomBar.kt
```kotlin
fun <T> GlasmioNavigationBar( items: List<GlasmioTabItem<T>>, selectedKey: T, onSelected: (T) -> Unit, onExpand: () -> Unit, compactProgress: State<Float>, compactSize: Dp, modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, onItemBoundsChanged: ((T, Rect) -> Unit)? = null, compactItem: GlasmioTabItem<T>? = null, onItemIconBoundsChanged: ((T, Rect) -> Unit)? = null, )
fun <T> GlasmioNavigationBar( items: List<GlasmioTabItem<T>>, selectedKey: T, onSelected: (T) -> Unit, onReselect: ((T) -> Unit)?, onExpand: () -> Unit, compactProgress: State<Float>, compactSize: Dp, modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, onItemBoundsChanged: ((T, Rect) -> Unit)? = null, compactItem: GlasmioTabItem<T>? = null, onItemIconBoundsChanged: ((T, Rect) -> Unit)? = null, )
fun <T> GlasmioNavigationBar( items: List<GlasmioTabItem<T>>, selectedKey: T, onSelected: (T) -> Unit, onReselect: ((T) -> Unit)? = null, onExpand: () -> Unit, compactProgress: State<Float>, compactSize: Dp, modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, onItemBoundsChanged: ((T, Rect) -> Unit)? = null, compactItem: GlasmioTabItem<T>? = null, onItemIconBoundsChanged: ((T, Rect) -> Unit)? = null, style: GlasmioNavigationBarStyle, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlassButtons.kt
```kotlin
fun GlasmioButton( onClick: () -> Unit, modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, style: GlassSurfaceStyle = LocalGlassSurfaceStyle.current, navigationSurfaceColor: Color? = null, enabled: Boolean = true, emphasis: GlassEmphasis = GlassEmphasis.Regular, navigationSurfaceAlphaMultiplier: Float = 1.25f, sampleBackdrop: Boolean = true, detailAction: Boolean = false, size: GlasmioButtonSize? = null, destructive: Boolean = false, content: @Composable RowScope.() -> Unit, )
fun GlasmioIconButton( onClick: () -> Unit, modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, style: GlassSurfaceStyle = LocalGlassSurfaceStyle.current, navigationSurfaceColor: Color? = null, navigationSurfaceAlphaMultiplier: Float = 1.25f, enabled: Boolean = true, emphasis: GlassEmphasis = GlassEmphasis.Regular, sampleBackdrop: Boolean = true, morphProgress: androidx.compose.runtime.State<Float>? = null, morphCaptureWidth: Dp? = null, nativeNavigationFlex: Boolean = false, groupSurfaceSeparation: (() -> Float)? = LocalToolbarActionSeparation.current, onLongClick: (() -> Unit)? = null, detailAction: Boolean = false, size: Dp? = null, content: @Composable BoxScope.() -> Unit, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlassControls.kt
```kotlin
fun GlasmioSwitch( checked: Boolean, onCheckedChange: (Boolean) -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, backdrop: Backdrop = LocalGlassBackdrop.current, onTintColor: Color = Color.Unspecified, )
fun GlasmioSlider( value: Float, onValueChange: (Float) -> Unit, modifier: Modifier = Modifier, valueRange: ClosedFloatingPointRange<Float> = 0f..1f, enabled: Boolean = true, backdrop: Backdrop = LocalGlassBackdrop.current, onValueChangeFinished: (() -> Unit)? = null, )
fun GlasmioCard( modifier: Modifier = Modifier, @Suppress("UNUSED_PARAMETER") backdrop: Backdrop = LocalGlassBackdrop.current, onClick: (() -> Unit)? = null, content: @Composable BoxScope.() -> Unit, )
fun <T> GlasmioSegmentedControl( items: List<Pair<T, String>>, selected: T?, onSelected: (T) -> Unit, modifier: Modifier = Modifier, backdrop: Backdrop = LocalGlassBackdrop.current, positionAnimation: Animatable<Float, AnimationVector1D>? = null, height: Dp = 32.dp, enabled: Boolean = true, deferSelection: Boolean = false, itemContent: (@Composable BoxScope.(value: T, selected: Boolean) -> Unit)? = null, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/GlassSearchBar.kt
```kotlin
fun GlasmioSearchBar( query: TextFieldValue, onQueryChange: (TextFieldValue) -> Unit, active: Boolean, onActiveChange: (Boolean) -> Unit, onClose: () -> Unit, placeholder: String, closeContentDescription: String, modifier: Modifier = Modifier, onSearch: (String) -> Unit = {}, backdrop: Backdrop = LocalGlassBackdrop.current, style: GlassSurfaceStyle = GlassSurfaceStyle.Navigation, controlHeight: Dp = LocalGlassDimensions.current.iconButtonSize, searchIconSize: Dp = 16.dp, focusRequester: FocusRequester = remember { FocusRequester() }, enabled: Boolean = true, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosAlerts.kt
```kotlin
fun GlasmioAlertDialog( onDismissRequest: () -> Unit, title: String, message: String? = null, modifier: Modifier = Modifier, backdrop: Backdrop = LocalBlurBackdrop.current, buttonLayout: GlasmioAlertButtonLayout = GlasmioAlertButtonLayout.SideBySide, buttons: List<GlasmioAlertButtonSpec> = emptyList(), properties: DialogProperties = DialogProperties( dismissOnBackPress = true, dismissOnClickOutside = true, usePlatformDefaultWidth = false, ), titleContent: (@Composable () -> Unit)? = null, visible: Boolean = true, content: @Composable ColumnScope.() -> Unit = {}, )
fun GlasmioAlertSurface( modifier: Modifier = Modifier, backdrop: Backdrop = LocalBlurBackdrop.current, title: String, message: String? = null, dimAmount: Float? = null, titleContent: (@Composable () -> Unit)? = null, content: @Composable ColumnScope.() -> Unit = {}, )
fun GlasmioAlertButton( text: String, onClick: () -> Unit, modifier: Modifier = Modifier, role: GlasmioAlertButtonRole = GlasmioAlertButtonRole.Default, enabled: Boolean = true, content: @Composable RowScope.() -> Unit = { Text( text, style = IosTypography.headline, color = when (role) { GlasmioAlertButtonRole.Default -> Color.White GlasmioAlertButtonRole.Cancel -> LocalGlassColors.current.content GlasmioAlertButtonRole.Destructive -> LocalGlassColors.current.destructive }, ) }, )
fun GlasmioAlertFieldGroup( modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit, )
fun GlasmioAlertTextField( value: TextFieldValue, onValueChange: (TextFieldValue) -> Unit, placeholder: String? = null, modifier: Modifier = Modifier, singleLine: Boolean = true, maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE, keyboardOptions: KeyboardOptions = KeyboardOptions.Default, keyboardActions: KeyboardActions = KeyboardActions.Default, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosAnchoredPresentations.kt
```kotlin
fun GlasmioTooltip( text: String, modifier: Modifier = Modifier, anchor: @Composable () -> Unit, )
fun GlasmioPopover( visible: Boolean, onDismissRequest: () -> Unit, modifier: Modifier = Modifier, adaptToSheet: Boolean = true, maxWidth: Dp = 296.dp, title: String = "Popover", backdrop: Backdrop? = null, anchor: @Composable () -> Unit, content: @Composable ColumnScope.() -> Unit, )
fun GlasmioPopover( visible: Boolean, onDismissRequest: () -> Unit, preferBelowAnchor: Boolean, modifier: Modifier = Modifier, adaptToSheet: Boolean = true, maxWidth: Dp = 296.dp, title: String = "Popover", backdrop: Backdrop? = null, anchorBoundsInWindow: Rect? = null, anchorBoundsProvider: (() -> Rect?)? = null, anchor: @Composable () -> Unit, content: @Composable ColumnScope.() -> Unit, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosCascadingMenu.kt
```kotlin
fun GlasmioCascadingMenu( anchorBounds: Rect?, items: List<GlasmioCascadingMenuItem>, title: String, expandedDescription: String, collapsedDescription: String, onDismiss: () -> Unit, backdrop: Backdrop = LocalBlurBackdrop.current, headerActions: List<GlasmioCascadingMenuItem> = emptyList(), onTriggerAlphaChanged: ((Float) -> Unit)? = null, menuAnchorState: GlasmioMenuAnchorState? = null, useAccentIcons: Boolean = true, centerHorizontally: Boolean = false, expandFromAnchor: Alignment.Horizontal? = null, forceBelowAnchor: Boolean = false, morphFromAnchor: Boolean = true, headerContentHeight: Dp = 0.dp, headerContent: (@Composable (execute: (() -> Unit) -> Unit) -> Unit)? = null, viewportBounds: Rect? = null, itemHeight: Dp = DefaultMenuItemHeight, separatorHeight: Dp = MenuSeparatorHeight, )
fun GlasmioMenuSeparator( modifier: Modifier = Modifier, height: Dp = MenuSeparatorHeight, horizontalInset: Dp = MenuItemHorizontalInset, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosColorPicker.kt
```kotlin
fun GlasmioColorPicker( visible: Boolean, selectedColor: Color, onColorSelected: (Color) -> Unit, onDismiss: () -> Unit, title: String, labels: GlasmioColorPickerLabels = GlasmioColorPickerLabels(), )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosInputs.kt
```kotlin
fun GlasmioTextField( value: String, onValueChange: (String) -> Unit, modifier: Modifier = Modifier, placeholder: String = "", enabled: Boolean = true, trailing: (@Composable () -> Unit)? = null, visualTransformation: VisualTransformation = VisualTransformation.None, keyboardOptions: KeyboardOptions = KeyboardOptions.Default, keyboardActions: KeyboardActions = KeyboardActions.Default, )
fun GlasmioTextField( value: TextFieldValue, onValueChange: (TextFieldValue) -> Unit, modifier: Modifier = Modifier, placeholder: String = "", enabled: Boolean = true, trailing: (@Composable () -> Unit)? = null, visualTransformation: VisualTransformation = VisualTransformation.None, keyboardOptions: KeyboardOptions = KeyboardOptions.Default, keyboardActions: KeyboardActions = KeyboardActions.Default, )
fun GlasmioStepper( value: Int, onValueChange: (Int) -> Unit, modifier: Modifier = Modifier, range: IntRange = Int.MIN_VALUE..Int.MAX_VALUE, enabled: Boolean = true, decreaseContentDescription: String = "Decrease", increaseContentDescription: String = "Increase", )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosLists.kt
```kotlin
fun GlasmioOptionRow( modifier: Modifier, bodySizing: Modifier, contentAlpha: Float, showTopSeparator: Boolean, leading: (@Composable () -> Unit)? = null, icon: (@Composable () -> Unit)? = null, bodyVerticalPadding: Dp = 0.dp, labelVerticalPadding: Dp = 0.dp, labels: @Composable () -> Unit, trailing: @Composable RowScope.() -> Unit, )
fun Modifier.glasmioGroupedListRowBackground()
fun Modifier.glasmioGroupedListRowBackground(first: Boolean, last: Boolean)
fun Modifier.glasmioGroupedListRowBackground(groupHeight: Dp, rowTop: Dp)
fun Modifier.glasmioGroupedListSeparator( color: Color, visible: Boolean = true, horizontalInset: Dp = 0.dp, )
fun Modifier.glasmioGroupedListBackground( shape: Shape = GroupedListShape, )
fun GlasmioGroupedList( modifier: Modifier = Modifier, framed: Boolean = true, content: @Composable ColumnScope.() -> Unit, )
fun GlasmioListRowText( text: String, modifier: Modifier = Modifier, secondary: Boolean = false, color: Color = Color.Unspecified, textAlign: TextAlign? = null, maxLines: Int = 1, )
fun GlasmioListRow( title: String, modifier: Modifier = Modifier, subtitle: String? = null, detail: String? = null, systemName: String? = null, leading: (@Composable () -> Unit)? = null, onClick: (() -> Unit)? = null, trailing: (@Composable () -> Unit)? = null, showTopSeparator: Boolean = true, enabled: Boolean = true, showDisclosure: Boolean = onClick != null && trailing == null, titleColor: Color = Color.Unspecified, titleAlignment: TextAlign = TextAlign.Start, )
fun GlasmioListRow( titleContent: @Composable () -> Unit, modifier: Modifier = Modifier, subtitleContent: (@Composable () -> Unit)? = null, detail: String? = null, systemName: String? = null, leading: (@Composable () -> Unit)? = null, onClick: (() -> Unit)? = null, trailing: (@Composable () -> Unit)? = null, showTopSeparator: Boolean = true, enabled: Boolean = true, showDisclosure: Boolean = onClick != null && trailing == null, )
fun GlasmioSectionTitle(title: String, modifier: Modifier = Modifier)
fun GlasmioGroupedTableFooter(text: String, modifier: Modifier = Modifier)
fun GlasmioListValuePill( text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, )
fun GlasmioListSwipeActions( revealed: Boolean, onRevealedChange: (Boolean) -> Unit, modifier: Modifier = Modifier, actionsAtStart: Boolean = false, actions: @Composable RowScope.() -> Unit, content: @Composable () -> Unit, )
fun GlasmioListSwipeAction( systemName: String, onClick: () -> Unit, containerColor: Color, modifier: Modifier = Modifier, label: String? = null, contentDescription: String? = label, style: GlasmioSwipeActionStyle = if (label == null) GlasmioSwipeActionStyle.SymbolOnly else GlasmioSwipeActionStyle.SymbolAndLabelTall, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosLoupeMotion.kt
```kotlin
fun rememberGlasmioLoupeFollow( target: Offset, motion: GlasmioLoupeMotion = GlasmioLoupeMotion(), snapDistance: Float = Float.POSITIVE_INFINITY, enabled: Boolean = true, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosMagnifier.kt
```kotlin
fun GlasmioMagnifier( visible: Boolean, sourcePosition: Offset, backdrop: Backdrop, originSize: DpSize, modifier: Modifier = Modifier, viewportBounds: Rect? = null, lensSize: DpSize = DpSize(115.dp, GlasmioLoupeBodyHeight), verticalOffset: Dp = 75.dp, orientation: GlasmioLoupeOrientation = GlasmioLoupeOrientation.Horizontal, magnification: Float = 1.25f, collapsedMagnification: Float = 0.125f, horizontalInset: Dp = 8.dp, motion: GlasmioLoupeMotion = GlasmioLoupeMotion(), tracking: Boolean = visible, identity: Any? = Unit, dismissalProgress: Float = 0f, backgroundColor: Color = if (LocalGlassColors.current.isDark) Color.Black else Color.White, onDismissed: (() -> Unit)? = null, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosMenus.kt
```kotlin
fun GlasmioContextMenu( visible: Boolean, modifier: Modifier = Modifier, backdrop: Backdrop = LocalBlurBackdrop.current, animationProgress: Float = 1f, transformOriginProgress: Float = animationProgress, menuAlpha: Float = animationProgress, contentAlpha: Float = animationProgress, shadowAlpha: Float = animationProgress, highlightAlpha: Float? = null, opensAbove: Boolean = false, itemCount: Int = 1, compact: Boolean = false, heightOverride: androidx.compose.ui.unit.Dp? = null, menuWidth: androidx.compose.ui.unit.Dp = PopupMenuWidth, menuScale: () -> Float = { 1f }, exportChildBackdrop: Boolean = true, initialTransformOrigin: TransformOrigin? = null, onMenuBoundsChanged: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null, morphMotion: LiquidMenuMorphMotion? = null, morphSourceAcquired: Boolean = true, morphSourcePortal: ToolbarMenuPortal? = null, morphSourceHasGlassBackground: Boolean = true, morphShaderPrograms: LiquidMenuShaderPrograms? = null, onMorphReady: ((Rect) -> Unit)? = null, morphSourceMaterial: NavigationGlassMaterial? = null, morphSourceFrostRadius: androidx.compose.ui.unit.Dp? = null, morphSourceMaterialPaint: (androidx.compose.ui.graphics.drawscope.DrawScope.(Float) -> Unit)? = null, morphSourceMaterialEffect: ((Float) -> android.graphics.RenderEffect)? = null, morphSourceUsesShadowLift: Boolean = true, morphSourceUsesInnerShadows: Boolean = true, morphSourceNativeMaterial: GlassMaterialSource? = null, morphSourceBackdrop: Backdrop? = null, content: @Composable ColumnScope.(LayerBackdrop) -> Unit, )
fun GlasmioMenu( expanded: Boolean, onExpandedChange: (Boolean) -> Unit, itemCount: Int, modifier: Modifier = Modifier, backdrop: Backdrop = LocalBlurBackdrop.current, keepAnchorVisible: Boolean = false, forceBelowAnchor: Boolean = false, fullScreen: Boolean = false, centerHorizontally: Boolean = false, alignToAnchorStart: Boolean = false, expandFromAnchor: Alignment.Horizontal? = null, externalAnchorBounds: androidx.compose.ui.geometry.Rect? = null, menuWidth: androidx.compose.ui.unit.Dp = PopupMenuWidth, menuScale: () -> Float = { 1f }, exportChildBackdrop: Boolean = true, heightOverride: androidx.compose.ui.unit.Dp? = null, onMenuBoundsChanged: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null, onMenuAlphaChanged: ((Float) -> Unit)? = null, menuAnchorState: GlasmioMenuAnchorState? = null, onClosed: (() -> Unit)? = null, overlayContent: @Composable BoxScope.(() -> Float) -> Unit = {}, anchor: @Composable (onClick: () -> Unit) -> Unit, morphFromAnchor: Boolean = true, viewportBounds: Rect? = null, anchorEnabled: Boolean = true, separatorCount: Int = 0, reserveCheckmarkSpace: Boolean = false, content: @Composable ColumnScope.(LayerBackdrop, close: () -> Unit) -> Unit, )
fun <T> GlasmioPopUpButton( selected: T, items: List<T>, onSelected: (T) -> Unit, label: @Composable (T) -> String, modifier: Modifier = Modifier, enabled: Boolean = true, backdrop: Backdrop = LocalBlurBackdrop.current, )
fun GlasmioMenuItem( title: String, onClick: () -> Unit, modifier: Modifier = Modifier, systemName: String? = null, destructive: Boolean = false, backdrop: Backdrop = LocalGlassBackdrop.current, enabled: Boolean = true, iconTint: Color? = null, fontWeight: FontWeight? = null, subtitle: String? = null, rowHeight: androidx.compose.ui.unit.Dp? = null, reserveIconSpace: Boolean = false, trailing: (@Composable () -> Unit)? = null, )
fun GlasmioMenuItem( title: String, onClick: () -> Unit, modifier: Modifier = Modifier, systemName: String? = null, destructive: Boolean = false, backdrop: Backdrop = LocalGlassBackdrop.current, enabled: Boolean = true, iconTint: Color? = null, fontWeight: FontWeight? = null, subtitle: String? = null, rowHeight: androidx.compose.ui.unit.Dp? = null, icon: (@Composable () -> Unit)?, trailing: (@Composable () -> Unit)? = null, )
fun GlasmioMenuItem( title: String, onClick: () -> Unit, checked: Boolean?, modifier: Modifier = Modifier, systemName: String? = null, destructive: Boolean = false, backdrop: Backdrop = LocalGlassBackdrop.current, enabled: Boolean = true, iconTint: Color? = null, fontWeight: FontWeight? = null, subtitle: String? = null, rowHeight: androidx.compose.ui.unit.Dp? = null, icon: (@Composable () -> Unit)? = null, reserveIconSpace: Boolean = false, trailing: (@Composable () -> Unit)? = null, )
fun GlasmioMenuSwitchItem( title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosOverlays.kt
```kotlin
fun GlasmioModalOverlay( visible: Boolean, modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit, )
fun GlasmioSheetSurface( modifier: Modifier = Modifier, backdrop: Backdrop = LocalBlurBackdrop.current, shape: Shape = ContinuousRoundedRectangle(38.dp), interactiveHighlight: InteractiveHighlight? = null, applyDragScale: Boolean = true, interactive: Boolean = true, glassFraction: Float = 1f, content: @Composable BoxScope.() -> Unit, )
fun GlasmioActionSheet( title: String, modifier: Modifier = Modifier, message: String? = null, backdrop: Backdrop = LocalBlurBackdrop.current, shape: Shape = GlasmioModalSheetShape, showHandle: Boolean = false, content: @Composable ColumnScope.() -> Unit, )
fun GlasmioActionSheetContent( title: String, modifier: Modifier = Modifier, message: String? = null, showHandle: Boolean = false, content: @Composable ColumnScope.() -> Unit, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosReorderableGroup.kt
```kotlin
fun <T> GlasmioReorderableGroup( items: List<T>, onReorder: (List<T>) -> Unit, dragHandleContentDescription: String, moveUpLabel: String, moveDownLabel: String, modifier: Modifier = Modifier, itemContent: @Composable RowScope.(T) -> Unit, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosSheets.kt
```kotlin
fun GlasmioBottomSheet( onDismissRequest: () -> Unit, modifier: Modifier = Modifier, skipPartiallyExpanded: Boolean = true, backdrop: Backdrop = LocalBlurBackdrop.current, contentWindowInsets: @Composable () -> WindowInsets = { WindowInsets.statusBars.union(WindowInsets.ime) }, sheetState: GlasmioSheetState = rememberGlasmioSheetState(skipPartiallyExpanded), contentNavigationBarInsets: @Composable () -> WindowInsets = { WindowInsets.navigationBars }, visible: Boolean = true, fitContent: Boolean = false, dismissOnClickOutside: Boolean = true, dismissOnBackPress: Boolean = true, prefersScrollingExpandsWhenScrolledToEdge: Boolean = true, title: String = "Sheet", topBar: (@Composable () -> Unit)? = null, topBarBlurProgress: Float = 0f, contentBackground: (@Composable BoxScope.() -> Unit)? = null, content: @Composable ColumnScope.() -> Unit, )
fun GlasmioBottomSheet( onDismissRequest: () -> Unit, modifier: Modifier = Modifier, skipPartiallyExpanded: Boolean = true, backdrop: Backdrop = LocalBlurBackdrop.current, contentWindowInsets: @Composable () -> WindowInsets = { WindowInsets.statusBars.union(WindowInsets.ime) }, sheetState: GlasmioSheetState = rememberGlasmioSheetState(skipPartiallyExpanded), contentNavigationBarInsets: @Composable () -> WindowInsets = { WindowInsets.navigationBars }, visible: Boolean = true, fitContent: Boolean = false, dismissOnClickOutside: Boolean = true, dismissOnBackPress: Boolean = true, prefersScrollingExpandsWhenScrolledToEdge: Boolean = true, title: String = "Sheet", topBar: (@Composable () -> Unit)? = null, topBarBlurProgress: Float = 0f, contentBackground: (@Composable BoxScope.() -> Unit)? = null, edgeAttachedInCompactHeight: Boolean, content: @Composable ColumnScope.() -> Unit, )
fun GlasmioBottomSheet( onDismissRequest: () -> Unit, modifier: Modifier = Modifier, skipPartiallyExpanded: Boolean = true, backdrop: Backdrop = LocalBlurBackdrop.current, contentWindowInsets: @Composable () -> WindowInsets = { WindowInsets.statusBars.union(WindowInsets.ime) }, sheetState: GlasmioSheetState = rememberGlasmioSheetState(skipPartiallyExpanded), contentNavigationBarInsets: @Composable () -> WindowInsets = { WindowInsets.navigationBars }, visible: Boolean = true, fitContent: Boolean = false, dismissOnClickOutside: Boolean = true, dismissOnBackPress: Boolean = true, prefersScrollingExpandsWhenScrolledToEdge: Boolean = true, title: String = "Sheet", topBar: (@Composable () -> Unit)? = null, topBarBlurProgress: Float = 0f, contentBackground: (@Composable BoxScope.() -> Unit)? = null, edgeAttachedInCompactHeight: Boolean = false, windowOverlay: (@Composable BoxScope.() -> Unit)?, content: @Composable ColumnScope.() -> Unit, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosTextEditing.kt
```kotlin
fun GlasmioEditableText( value: TextFieldValue, onValueChange: (TextFieldValue) -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, readOnly: Boolean = false, textStyle: TextStyle = IosTypography.body, singleLine: Boolean = true, maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE, visualTransformation: VisualTransformation = VisualTransformation.None, keyboardOptions: KeyboardOptions = KeyboardOptions.Default, keyboardActions: KeyboardActions = KeyboardActions.Default, cursorBrush: Brush = SolidColor(LocalGlassColors.current.accent), onTextLayout: (TextLayoutResult) -> Unit = {}, decorationBox: @Composable (innerTextField: @Composable () -> Unit) -> Unit = { it() }, )
fun GlasmioEditableText( value: TextFieldValue, onValueChange: (TextFieldValue) -> Unit, scrollState: ScrollState, modifier: Modifier = Modifier, enabled: Boolean = true, readOnly: Boolean = false, textStyle: TextStyle = IosTypography.body, singleLine: Boolean = true, maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE, visualTransformation: VisualTransformation = VisualTransformation.None, keyboardOptions: KeyboardOptions = KeyboardOptions.Default, keyboardActions: KeyboardActions = KeyboardActions.Default, cursorBrush: Brush = SolidColor(LocalGlassColors.current.accent), onTextLayout: (TextLayoutResult) -> Unit = {}, decorationBox: @Composable (innerTextField: @Composable () -> Unit) -> Unit = { it() }, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosTextSelection.kt
```kotlin
fun GlasmioTextSelectionMenu( selectionBounds: Rect, primaryActions: List<GlasmioCascadingMenuItem>, onDismiss: () -> Unit, modifier: Modifier = Modifier, additionalItems: List<GlasmioCascadingMenuItem> = emptyList(), labels: GlasmioTextSelectionLabels = GlasmioTextSelectionLabels(), backdrop: Backdrop = LocalGlassBackdrop.current, onToolbarBoundsChanged: ((Rect) -> Unit)? = null, expanded: Boolean = true, onClosed: () -> Unit = {}, )
fun GlasmioTextSelectionHost( modifier: Modifier = Modifier, labels: GlasmioTextSelectionLabels = GlasmioTextSelectionLabels(), additionalItems: List<GlasmioCascadingMenuItem> = emptyList(), backdrop: Backdrop = LocalGlassBackdrop.current, content: @Composable () -> Unit, )
```

## glasmio-ui/src/main/java/io/github/neoruaa/glasmio/ui/IosToolbars.kt
```kotlin
fun <T> GlasmioScrollableTabRow( items: List<Pair<T, String>>, selected: T, onSelected: (T) -> Unit, modifier: Modifier = Modifier, contentPadding: PaddingValues = PaddingValues(), )
fun GlasmioToolbarTitle( text: String, style: TextStyle, modifier: Modifier = Modifier, color: Color = LocalGlassColors.current.content, textAlign: TextAlign = TextAlign.Center, )
fun GlasmioTopBar( title: String, modifier: Modifier = Modifier, subtitle: String? = null, style: GlasmioTopBarStyle = GlasmioTopBarStyle.Default, collapseProgress: Float = 1f, collapseProgressProvider: (() -> Float)? = null, navigation: (@Composable () -> Unit)? = null, actions: @Composable RowScope.() -> Unit = {}, navigationStyle: GlasmioToolbarActionStyle = GlasmioToolbarActionStyle.Merged, actionsStyle: GlasmioToolbarActionStyle = GlasmioToolbarActionStyle.Merged, actionsSeparationProgress: Float? = null, )
fun GlasmioSheetTopToolbar( title: String, modifier: Modifier = Modifier, navigation: (@Composable () -> Unit)? = null, actions: @Composable RowScope.() -> Unit = {}, )
fun GlasmioSheetToolbarButton( onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, onLongClick: (() -> Unit)? = null, content: @Composable BoxScope.() -> Unit, )
fun GlasmioSheetButton( onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, content: @Composable RowScope.() -> Unit, )
fun GlasmioBottomToolbar( modifier: Modifier = Modifier, style: GlasmioBottomToolbarStyle = GlasmioBottomToolbarStyle.Symbols, backdrop: Backdrop = LocalGlassBackdrop.current, content: @Composable RowScope.() -> Unit, )
fun GlasmioSearchToolbar( query: TextFieldValue, onQueryChange: (TextFieldValue) -> Unit, onSearch: (String) -> Unit, onCancel: () -> Unit, cancelLabel: String, placeholder: String, modifier: Modifier = Modifier, style: GlassSurfaceStyle = GlassSurfaceStyle.Navigation, focusRequester: FocusRequester = remember { FocusRequester() }, autoFocus: Boolean = true, morphProgress: Float = 1f, collapsedContent: (@Composable BoxScope.() -> Unit)? = null, enabled: Boolean = true, glassFusion: Boolean = true, )
```
