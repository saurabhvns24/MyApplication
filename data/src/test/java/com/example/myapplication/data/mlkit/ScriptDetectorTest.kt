package com.example.myapplication.data.mlkit

import com.example.myapplication.domain.model.ScriptType
import org.junit.Assert.*
import org.junit.Test

class ScriptDetectorTest {
    
    @Test
    fun `detectScriptType correctly identifies English text`() {
        val englishTexts = listOf(
            "Hello World",
            "Text Recognition",
            "Machine Learning",
            "OCR Processing",
            "A B C D E F G"
        )
        
        englishTexts.forEach { text ->
            val result = ScriptDetector.detectScriptType(text)
            assertEquals("Failed for text: $text", ScriptType.ENGLISH, result)
        }
    }
    
    @Test
    fun `detectScriptType correctly identifies Hindi text`() {
        val hindiTexts = listOf(
            "नमस्ते दुनिया",
            "मेरा नाम है",
            "धन्यवाद",
            "स्वागत है",
            "हिंदी भाषा"
        )
        
        hindiTexts.forEach { text ->
            val result = ScriptDetector.detectScriptType(text)
            assertEquals("Failed for text: $text", ScriptType.HINDI, result)
        }
    }
    
    @Test
    fun `detectScriptType correctly identifies Urdu text`() {
        val urduTexts = listOf(
            "سلام دنیا",
            "میرا نام ہے",
            "شکریہ",
            "خوش آمدید",
            "اردو زبان"
        )
        
        urduTexts.forEach { text ->
            val result = ScriptDetector.detectScriptType(text)
            assertEquals("Failed for text: $text", ScriptType.URDU, result)
        }
    }
    
    @Test
    fun `detectScriptType returns UNKNOWN for empty text`() {
        val result = ScriptDetector.detectScriptType("")
        assertEquals(ScriptType.UNKNOWN, result)
    }
    
    @Test
    fun `detectScriptType returns UNKNOWN for numbers and symbols only`() {
        val mixedTexts = listOf(
            "1234567890",
            "!@#$%^&*()",
            "123!@#456",
            "   ",
            "\n\t\r"
        )
        
        mixedTexts.forEach { text ->
            val result = ScriptDetector.detectScriptType(text)
            assertEquals("Failed for text: $text", ScriptType.UNKNOWN, result)
        }
    }
    
    @Test
    fun `getScriptConfidence returns correct confidence for English text`() {
        val text = "Hello World"
        val confidence = ScriptDetector.getScriptConfidence(text, ScriptType.ENGLISH)
        
        assertTrue("Confidence should be between 0 and 1", confidence in 0.0f..1.0f)
        assertTrue("English text should have high confidence", confidence > 0.8f)
    }
    
    @Test
    fun `getScriptConfidence returns correct confidence for Hindi text`() {
        val text = "नमस्ते दुनिया"
        val confidence = ScriptDetector.getScriptConfidence(text, ScriptType.HINDI)
        
        assertTrue("Confidence should be between 0 and 1", confidence in 0.0f..1.0f)
        assertTrue("Hindi text should have high confidence", confidence > 0.8f)
    }
    
    @Test
    fun `getScriptConfidence returns correct confidence for Urdu text`() {
        val text = "سلام دنیا"
        val confidence = ScriptDetector.getScriptConfidence(text, ScriptType.URDU)
        
        assertTrue("Confidence should be between 0 and 1", confidence in 0.0f..1.0f)
        assertTrue("Urdu text should have high confidence", confidence > 0.8f)
    }
    
    @Test
    fun `hasMixedScripts returns true for mixed script text`() {
        val mixedTexts = listOf(
            "Hello नमस्ते",
            "سلام World",
            "नमस्ते سلام Hello",
            "Text 123 नमस्ते",
            "Hello123नमस्ते"
        )
        
        mixedTexts.forEach { text ->
            val result = ScriptDetector.hasMixedScripts(text)
            assertTrue("Should detect mixed scripts in: $text", result)
        }
    }
    
    @Test
    fun `hasMixedScripts returns false for single script text`() {
        val singleScriptTexts = listOf(
            "Hello World",
            "नमस्ते दुनिया",
            "سلام دنیا",
            "123456",
            "!@#$%^"
        )
        
        singleScriptTexts.forEach { text ->
            val result = ScriptDetector.hasMixedScripts(text)
            assertFalse("Should not detect mixed scripts in: $text", result)
        }
    }
    
    @Test
    fun `hasMixedScripts returns false for short text`() {
        val shortTexts = listOf(
            "Hi",
            "न",
            "س",
            "12",
            "!!"
        )
        
        shortTexts.forEach { text ->
            val result = ScriptDetector.hasMixedScripts(text)
            assertFalse("Should not detect mixed scripts in short text: $text", result)
        }
    }
    
    @Test
    fun `getScriptDistribution returns correct distribution for mixed text`() {
        val text = "Hello नमस्ते سلام"
        val distribution = ScriptDetector.getScriptDistribution(text)
        
        assertTrue("Should contain English", distribution.containsKey(ScriptType.ENGLISH))
        assertTrue("Should contain Hindi", distribution.containsKey(ScriptType.HINDI))
        assertTrue("Should contain Urdu", distribution.containsKey(ScriptType.URDU))
        
        val totalPercentage = distribution.values.sum()
        assertEquals("Total percentage should be 1.0", 1.0f, totalPercentage, 0.01f)
    }
    
    @Test
    fun `getScriptDistribution returns empty map for empty text`() {
        val distribution = ScriptDetector.getScriptDistribution("")
        assertTrue("Should return empty map for empty text", distribution.isEmpty())
    }
    
    @Test
    fun `validateScript returns true for valid script with high confidence`() {
        val validations = listOf(
            Triple("Hello World", ScriptType.ENGLISH, 0.8f),
            Triple("नमस्ते दुनिया", ScriptType.HINDI, 0.8f),
            Triple("سلام دنیا", ScriptType.URDU, 0.8f)
        )
        
        validations.forEach { (text, script, threshold) ->
            val result = ScriptDetector.validateScript(text, script, threshold)
            assertTrue("Should validate $script text: $text", result)
        }
    }
    
    @Test
    fun `validateScript returns false for wrong script`() {
        val invalidations = listOf(
            Triple("Hello World", ScriptType.HINDI, 0.8f),
            Triple("नमस्ते दुनिया", ScriptType.ENGLISH, 0.8f),
            Triple("سلام دنیا", ScriptType.HINDI, 0.8f)
        )
        
        invalidations.forEach { (text, script, threshold) ->
            val result = ScriptDetector.validateScript(text, script, threshold)
            assertFalse("Should not validate $script for text: $text", result)
        }
    }
    
    @Test
    fun `validateScript returns false for low confidence`() {
        val text = "Hello123!@#"
        val result = ScriptDetector.validateScript(text, ScriptType.ENGLISH, 0.9f)
        assertFalse("Should not validate text with low confidence", result)
    }
    
    @Test
    fun `script detection handles edge cases correctly`() {
        val edgeCases = listOf(
            "A" to ScriptType.ENGLISH,
            "न" to ScriptType.HINDI,
            "س" to ScriptType.URDU,
            "1" to ScriptType.UNKNOWN,
            "!" to ScriptType.UNKNOWN,
            " " to ScriptType.UNKNOWN
        )
        
        edgeCases.forEach { (text, expectedScript) ->
            val result = ScriptDetector.detectScriptType(text)
            assertEquals("Failed for edge case: '$text'", expectedScript, result)
        }
    }
    
    @Test
    fun `confidence calculation handles edge cases correctly`() {
        val edgeCases = listOf(
            "A" to ScriptType.ENGLISH,
            "न" to ScriptType.HINDI,
            "س" to ScriptType.URDU
        )
        
        edgeCases.forEach { (text, script) ->
            val confidence = ScriptDetector.getScriptConfidence(text, script)
            assertTrue("Confidence should be between 0 and 1 for: $text", confidence in 0.0f..1.0f)
        }
    }
}
