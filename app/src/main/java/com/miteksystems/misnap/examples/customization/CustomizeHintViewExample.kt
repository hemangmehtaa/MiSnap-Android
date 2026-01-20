package com.miteksystems.misnap.examples.customization

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.miteksystems.misnap.R
import com.miteksystems.misnap.core.MiSnapSettings
import com.miteksystems.misnap.databinding.ExampleDocumentAnalysisBinding
import com.miteksystems.misnap.workflow.fragment.DocumentAnalysisFragment
import com.miteksystems.misnap.workflow.util.ViewBindingUtil

/**
 * This example demonstrates how to customize the HintView background color.
 *
 * There are multiple ways to change the HintView background color:
 *
 * 1. **Through XML styles/themes**: Override MiSnapTheme.HintView style or theme colors
 *    (see example_theme_customizations.xml)
 *
 * 2. **Programmatically**: Set the background color directly on the view
 *
 * 3. **Through workflow settings**: Control whether the background should be shown
 *
 * @see com.miteksystems.misnap.workflow.view.HintView
 */
class CustomizeHintViewExample : Fragment(R.layout.example_document_analysis) {
    // NOTE: In production, fetch the license from your server, not hardcoded
    // For this example, we use a placeholder string resource
    private val license by lazy { requireContext().getString(R.string.misnapSampleAppLicense) }

    private val binding by ViewBindingUtil.viewBinding(
        this,
        ExampleDocumentAnalysisBinding::bind
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Method 1: Programmatically set the background color
        binding.hintView.setBackgroundColor(Color.parseColor("#4CAF50")) // Green background

        // Method 2: Use a drawable resource as background
        // binding.hintView.setBackgroundResource(R.drawable.my_custom_hint_background)

        // Method 3: Control background visibility through workflow settings
        val settings = MiSnapSettings(MiSnapSettings.UseCase.ID_FRONT, license).apply {
            workflow.add(
                getString(R.string.misnapWorkflowDocumentAnalysisFlowDocumentAnalysisFragmentLabel),
                DocumentAnalysisFragment.buildWorkflowSettings(
                    // Show/hide the background
                    hintViewShouldShowBackground = true,
                    // Customize hint duration
                    hintDuration = 2500
                )
            )
        }

        // Start the MiSnap session with custom settings
        binding.misnapView.startMiSnapSession(settings, viewLifecycleOwner) {
            // Session started callback
        }

        // Observe feedback to update hint text
        binding.misnapView.feedbackResult.observe(viewLifecycleOwner) { feedback ->
            binding.hintView.text = feedback.userAction.toString()
        }
    }

    companion object {
        /**
         * Alternative approach: Set background color with alpha for semi-transparent effect
         */
        fun setHintViewBackgroundWithAlpha(hintView: View, color: Int, alpha: Int) {
            val colorWithAlpha = Color.argb(
                alpha,
                Color.red(color),
                Color.green(color),
                Color.blue(color)
            )
            hintView.setBackgroundColor(colorWithAlpha)
        }
    }
}
