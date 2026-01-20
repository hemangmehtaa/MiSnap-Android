# How to Change the HintView Background Color

This guide explains the different methods available to customize the HintView background color in the MiSnap Android SDK.

## What is the HintView?

The `HintView` is a UI component in the MiSnap SDK that displays real-time feedback messages to users during document capture sessions. It provides guidance on how to improve image quality or what actions need to be performed.

## Methods to Change Background Color

### Method 1: Override Theme Colors (Recommended)

The simplest way is to override the theme colors that HintView uses. Add this to your `styles.xml`:

```xml
<style name="CustomHintViewTheme" parent="MiSnapTheme">
    <!-- Change the background color by overriding colorSurface -->
    <item name="colorSurface">#FF6B6B</item>  <!-- Your custom background color -->
    <item name="colorOnSurface">#FFFFFF</item>  <!-- Your custom text color -->
</style>
```

Then set this theme in your `AndroidManifest.xml`:

```xml
<application
    android:theme="@style/CustomHintViewTheme"
    ...>
```

### Method 2: Override HintView Style Directly

Override the `MiSnapTheme.HintView` style in your `styles.xml`:

```xml
<style name="MiSnapTheme.HintView">
    <item name="android:background">@color/custom_hint_background</item>
    <item name="android:textColor">@color/custom_hint_text</item>
    <item name="android:padding">16dp</item>
</style>

<!-- Define your custom colors -->
<color name="custom_hint_background">#4CAF50</color>  <!-- Green -->
<color name="custom_hint_text">#FFFFFF</color>  <!-- White -->
```

### Method 3: Set Background Programmatically

You can set the background color directly in your code:

```kotlin
// In your Fragment or Activity
binding.hintView.setBackgroundColor(Color.parseColor("#4CAF50"))

// Or use a color resource
binding.hintView.setBackgroundResource(R.color.custom_hint_background)

// Or use a drawable
binding.hintView.setBackgroundResource(R.drawable.custom_hint_background)
```

### Method 4: Use a Semi-Transparent Background

For a semi-transparent effect:

```kotlin
val backgroundColor = Color.parseColor("#4CAF50")
val alpha = 200  // 0-255, where 0 is fully transparent and 255 is fully opaque
val colorWithAlpha = Color.argb(
    alpha,
    Color.red(backgroundColor),
    Color.green(backgroundColor),
    Color.blue(backgroundColor)
)
binding.hintView.setBackgroundColor(colorWithAlpha)
```

### Method 5: Control Background Visibility

You can control whether the background should be shown at all using workflow settings:

```kotlin
val settings = MiSnapSettings(MiSnapSettings.UseCase.ID_FRONT, license).apply {
    workflow.add(
        getString(R.string.misnapWorkflowDocumentAnalysisFlowDocumentAnalysisFragmentLabel),
        DocumentAnalysisFragment.buildWorkflowSettings(
            hintViewShouldShowBackground = true  // or false to hide
        )
    )
}
```

## Complete Example

Here's a complete example showing multiple customization options:

```kotlin
class MyDocumentCaptureFragment : Fragment(R.layout.example_document_analysis) {
    private val binding by ViewBindingUtil.viewBinding(
        this,
        ExampleDocumentAnalysisBinding::bind
    )
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Set background color programmatically
        binding.hintView.setBackgroundColor(Color.parseColor("#4CAF50"))
        
        // Configure workflow settings
        val settings = MiSnapSettings(MiSnapSettings.UseCase.ID_FRONT, license).apply {
            workflow.add(
                getString(R.string.misnapWorkflowDocumentAnalysisFlowDocumentAnalysisFragmentLabel),
                DocumentAnalysisFragment.buildWorkflowSettings(
                    hintViewShouldShowBackground = true,
                    hintDuration = 2500,
                    hintAnimationId = R.anim.my_custom_animation
                )
            )
        }
        
        binding.misnapView.startMiSnapSession(settings, viewLifecycleOwner) {
            // Session started
        }
    }
}
```

## Additional Customization Options

### Customize Text Appearance

```xml
<style name="MiSnapTheme.TextAppearance.HintView" parent="@style/TextAppearance.MaterialComponents.Headline5">
    <item name="android:textColor">#FFFFFF</item>
    <item name="android:fontFamily">sans-serif</item>
    <item name="android:textStyle">bold</item>
    <item name="android:textSize">20sp</item>
</style>
```

### Create a Custom Background Drawable

Create a file `res/drawable/custom_hint_background.xml`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <solid android:color="#4CAF50"/>
    <corners android:radius="8dp"/>
    <padding 
        android:left="16dp"
        android:top="8dp"
        android:right="16dp"
        android:bottom="8dp"/>
</shape>
```

Then use it:

```kotlin
binding.hintView.setBackgroundResource(R.drawable.custom_hint_background)
```

## Best Practices

1. **Contrast**: Ensure sufficient contrast between the background and text colors for readability
2. **Transparency**: Consider using semi-transparent backgrounds so they don't obscure the camera preview
3. **Consistency**: Match your app's design language and color scheme
4. **Accessibility**: Test with accessibility tools to ensure the hint messages are readable
5. **Performance**: Avoid overly complex drawable backgrounds that might impact performance

## See Also

- [Customization Guide](../documentation/customization_guide.md)
- [Example Theme Customizations](../app/src/main/res/values/example_theme_customizations.xml)
- [CustomizeHintViewExample.kt](../app/src/main/java/com/miteksystems/misnap/examples/customization/CustomizeHintViewExample.kt)
