package com.example.myapplication.data.mlkit

import com.example.myapplication.domain.model.ScriptType

object ScriptDetector {
    
    // Unicode ranges for different scripts
    private val URDU_RANGES = listOf(
        0x0600..0x06FF,  // Arabic
        0x0750..0x077F,  // Arabic Supplement
        0x08A0..0x08FF,  // Arabic Extended-A
        0xFB50..0xFDFF,  // Arabic Presentation Forms-A
        0xFE70..0xFEFF   // Arabic Presentation Forms-B
    )
    
    private val HINDI_RANGES = listOf(
        0x0900..0x097F,  // Devanagari
        0x0980..0x09FF,  // Bengali
        0x0A00..0x0A7F,  // Gurmukhi
        0x0A80..0x0AFF,  // Gujarati
        0x0B00..0x0B7F,  // Oriya
        0x0B80..0x0BFF,  // Tamil
        0x0C00..0x0C7F,  // Telugu
        0x0C80..0x0CFF,  // Kannada
        0x0D00..0x0D7F,  // Malayalam
        0x0D80..0x0DFF,  // Sinhala
        0x0E00..0x0E7F,  // Thai
        0x0E80..0x0EFF,  // Lao
        0x0F00..0x0FFF   // Tibetan
    )
    
    private val ENGLISH_PATTERN = Regex("[a-zA-Z]")
    
    /**
     * Detects the primary script type in the given text
     */
    fun detectScriptType(text: String): ScriptType {
        if (text.isEmpty()) return ScriptType.UNKNOWN
        
        val urduCount = countCharactersInRanges(text, URDU_RANGES)
        val hindiCount = countCharactersInRanges(text, HINDI_RANGES)
        val englishCount = ENGLISH_PATTERN.findAll(text).count()
        
        return when {
            urduCount > hindiCount && urduCount > englishCount -> ScriptType.URDU
            hindiCount > urduCount && hindiCount > englishCount -> ScriptType.HINDI
            englishCount > 0 -> ScriptType.ENGLISH
            else -> ScriptType.UNKNOWN
        }
    }
    
    /**
     * Gets confidence score for script detection
     */
    fun getScriptConfidence(text: String, detectedScript: ScriptType): Float {
        if (text.isEmpty()) return 0.0f
        
        val totalChars = text.length
        val urduCount = countCharactersInRanges(text, URDU_RANGES)
        val hindiCount = countCharactersInRanges(text, HINDI_RANGES)
        val englishCount = ENGLISH_PATTERN.findAll(text).count()
        
        val confidence = when (detectedScript) {
            ScriptType.URDU -> urduCount.toFloat() / totalChars
            ScriptType.HINDI -> hindiCount.toFloat() / totalChars
            ScriptType.ENGLISH -> englishCount.toFloat() / totalChars
            ScriptType.UNKNOWN -> {
                val maxCount = maxOf(urduCount, hindiCount, englishCount)
                if (maxCount > 0) maxCount.toFloat() / totalChars else 0.0f
            }
        }
        
        return confidence.coerceIn(0.0f, 1.0f)
    }
    
    /**
     * Checks if text contains mixed scripts
     */
    fun hasMixedScripts(text: String): Boolean {
        if (text.length < 3) return false
        
        val urduCount = countCharactersInRanges(text, URDU_RANGES)
        val hindiCount = countCharactersInRanges(text, HINDI_RANGES)
        val englishCount = ENGLISH_PATTERN.findAll(text).count()
        
        val nonZeroCounts = listOf(urduCount, hindiCount, englishCount).count { it > 0 }
        return nonZeroCounts > 1
    }
    
    /**
     * Gets script distribution in the text
     */
    fun getScriptDistribution(text: String): Map<ScriptType, Float> {
        if (text.isEmpty()) return emptyMap()
        
        val totalChars = text.length
        val urduCount = countCharactersInRanges(text, URDU_RANGES)
        val hindiCount = countCharactersInRanges(text, HINDI_RANGES)
        val englishCount = ENGLISH_PATTERN.findAll(text).count()
        
        return mapOf(
            ScriptType.URDU to (urduCount.toFloat() / totalChars),
            ScriptType.HINDI to (hindiCount.toFloat() / totalChars),
            ScriptType.ENGLISH to (englishCount.toFloat() / totalChars),
            ScriptType.UNKNOWN to ((totalChars - urduCount - hindiCount - englishCount).toFloat() / totalChars)
        )
    }
    
    private fun countCharactersInRanges(text: String, ranges: List<IntRange>): Int {
        return text.count { char ->
            val codePoint = char.code
            ranges.any { range -> codePoint in range }
        }
    }
    
    /**
     * Validates if the text is primarily in the expected script
     */
    fun validateScript(text: String, expectedScript: ScriptType, threshold: Float = 0.6f): Boolean {
        val detectedScript = detectScriptType(text)
        if (detectedScript != expectedScript) return false
        
        val confidence = getScriptConfidence(text, detectedScript)
        return confidence >= threshold
    }
}
