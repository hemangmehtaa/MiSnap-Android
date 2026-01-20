# HintView Customization Examples

This directory contains examples demonstrating how to customize the HintView component in the MiSnap Android SDK.

## Files

- **`CustomizeHintViewExample.kt`**: A comprehensive example showing multiple methods to customize the HintView background color programmatically

## Quick Links

- **[Complete HintView Customization Guide](../../../documentation/hint_view_customization.md)** - Detailed documentation on all available customization methods
- **[Theme Customization Examples](../../res/values/example_theme_customizations.xml)** - XML examples for styling the HintView through themes

## Overview

The HintView displays real-time feedback messages during document capture. You can customize its appearance in several ways:

### 1. Programmatically

```kotlin
binding.hintView.setBackgroundColor(Color.parseColor("#4CAF50"))
```

### 2. Through XML Styles

```xml
<style name="MiSnapTheme.HintView">
    <item name="android:background">@color/custom_hint_background</item>
</style>
```

### 3. Through Theme Colors

```xml
<style name="CustomTheme" parent="MiSnapTheme">
    <item name="colorSurface">#FF6B6B</item>
</style>
```

### 4. Through Workflow Settings

```kotlin
DocumentAnalysisFragment.buildWorkflowSettings(
    hintViewShouldShowBackground = true
)
```

## See Also

- [AnalysisFragment.kt](../views/AnalysisFragment.kt) - Shows basic HintView usage with customization comments
- [Main Customization Guide](../../../../../../../../../documentation/customization_guide.md) - Complete SDK customization documentation
