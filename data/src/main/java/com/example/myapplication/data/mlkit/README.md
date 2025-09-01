# ML Kit Text Recognition

This module provides on-device text recognition capabilities using Google ML Kit with support for multiple scripts including Urdu, Hindi, and English.

## Features

- **On-Device Processing**: All text recognition happens locally on the device
- **Multi-Script Support**: Automatic detection of Urdu, Hindi, and English scripts
- **Graceful Fallback**: Handles unknown scripts and mixed content gracefully
- **Confidence Scoring**: Provides confidence scores for recognition accuracy
- **Bounding Box Detection**: Extracts text location information
- **Flow-based API**: Reactive programming with Kotlin Flow

## Architecture

### Domain Layer

#### TextRecognitionResult
```kotlin
data class TextRecognitionResult(
    val recognizedText: String,
    val confidence: Float,
    val scriptType: ScriptType,
    val boundingBox: BoundingBox? = null,
    val recognizedAt: Long = System.currentTimeMillis()
)
```

#### RecognitionState
```kotlin
sealed class RecognitionState {
    object Idle : RecognitionState()
    object Processing : RecognitionState()
    data class Success(val result: TextRecognitionResult) : RecognitionState()
    data class Error(val message: String, val scriptType: ScriptType? = null) : RecognitionState()
}
```

#### ScriptType
```kotlin
enum class ScriptType {
    ENGLISH,
    HINDI,
    URDU,
    UNKNOWN
}
```

### Data Layer

#### TextRecognitionManager
The core component that handles ML Kit integration:

```kotlin
@Singleton
class TextRecognitionManager @Inject constructor(
    private val context: Context
) {
    fun recognizeText(imageBytes: ByteArray): Flow<RecognitionState>
    fun recognizeTextFromUri(imageUri: String): Flow<RecognitionState>
    fun isModelDownloaded(): Boolean
    suspend fun downloadModel(): Flow<Boolean>
}
```

#### ScriptDetector
Utility for script detection and analysis:

```kotlin
object ScriptDetector {
    fun detectScriptType(text: String): ScriptType
    fun getScriptConfidence(text: String, detectedScript: ScriptType): Float
    fun hasMixedScripts(text: String): Boolean
    fun getScriptDistribution(text: String): Map<ScriptType, Float>
    fun validateScript(text: String, expectedScript: ScriptType, threshold: Float = 0.6f): Boolean
}
```

## Usage

### Basic Text Recognition

```kotlin
@Inject
lateinit var recognizeTextUseCase: RecognizeTextUseCase

// Recognize text from image bytes
recognizeTextUseCase(imageBytes)
    .collect { state ->
        when (state) {
            is RecognitionState.Processing -> {
                // Show loading indicator
            }
            is RecognitionState.Success -> {
                val result = state.result
                println("Recognized: ${result.recognizedText}")
                println("Script: ${result.scriptType}")
                println("Confidence: ${result.confidence}")
            }
            is RecognitionState.Error -> {
                // Handle error
                println("Error: ${state.message}")
            }
            else -> {
                // Handle other states
            }
        }
    }
```

### Text Recognition from URI

```kotlin
// Recognize text from image URI
recognizeTextUseCase.invokeFromUri("content://image.jpg")
    .collect { state ->
        when (state) {
            is RecognitionState.Success -> {
                val result = state.result
                // Process recognized text
            }
            // Handle other states
        }
    }
```

### Script Detection

```kotlin
// Detect script type
val scriptType = ScriptDetector.detectScriptType("Hello World")
// Returns: ScriptType.ENGLISH

val scriptType = ScriptDetector.detectScriptType("नमस्ते दुनिया")
// Returns: ScriptType.HINDI

val scriptType = ScriptDetector.detectScriptType("سلام دنیا")
// Returns: ScriptType.URDU
```

### Script Validation

```kotlin
// Validate if text is primarily in expected script
val isValid = ScriptDetector.validateScript(
    text = "Hello World",
    expectedScript = ScriptType.ENGLISH,
    threshold = 0.8f
)
// Returns: true
```

### Script Distribution Analysis

```kotlin
// Get script distribution in mixed text
val distribution = ScriptDetector.getScriptDistribution("Hello नमस्ते سلام")
// Returns: Map with percentages for each script type
```

## Script Support

### English
- **Unicode Range**: Basic Latin (a-z, A-Z)
- **Pattern**: `[a-zA-Z]`
- **Examples**: "Hello World", "Text Recognition"

### Hindi
- **Unicode Ranges**:
  - Devanagari: `0x0900-0x097F`
  - Bengali: `0x0980-0x09FF`
  - Gurmukhi: `0x0A00-0x0A7F`
  - Gujarati: `0x0A80-0x0AFF`
  - And more...
- **Examples**: "नमस्ते दुनिया", "मेरा नाम है"

### Urdu
- **Unicode Ranges**:
  - Arabic: `0x0600-0x06FF`
  - Arabic Supplement: `0x0750-0x077F`
  - Arabic Extended-A: `0x08A0-0x08FF`
  - Arabic Presentation Forms: `0xFB50-0xFDFF`, `0xFE70-0xFEFF`
- **Examples**: "سلام دنیا", "میرا نام ہے"

## Confidence Scoring

The system provides confidence scores based on:

1. **Text Quality**: Length and character distribution
2. **Script Purity**: Percentage of characters in detected script
3. **Mixed Script Penalty**: Reduced confidence for mixed content
4. **Special Character Penalty**: Reduced confidence for excessive special characters

### Confidence Calculation

```kotlin
private fun calculateElementConfidence(element: Text.Element): Float {
    var confidence = 1.0f
    
    // Reduce confidence for very short text
    if (text.length < 2) confidence *= 0.8f
    
    // Reduce confidence for text with many special characters
    val specialCharRatio = text.count { !it.isLetterOrDigit() && !it.isWhitespace() }.toFloat() / text.length
    confidence *= (1.0f - specialCharRatio * 0.5f)
    
    // Reduce confidence for text with mixed scripts
    val hasMixedScripts = ScriptDetector.hasMixedScripts(text)
    if (hasMixedScripts) confidence *= 0.7f
    
    return confidence.coerceIn(0.0f, 1.0f)
}
```

## Error Handling

The system provides comprehensive error handling:

```kotlin
sealed class RecognitionState {
    data class Error(
        val message: String, 
        val scriptType: ScriptType? = null
    ) : RecognitionState()
}
```

### Common Error Scenarios

1. **Image Decoding Failure**: "Failed to decode image"
2. **ML Kit Processing Error**: "Recognition failed: [error message]"
3. **Network/Model Issues**: "Model download failed"
4. **Invalid Input**: "Invalid image format"

## Performance Considerations

### On-Device Processing
- All processing happens locally
- No network calls required
- Privacy-preserving
- Works offline

### Model Management
- Latin script model is bundled with the app
- Other script models can be downloaded on-demand
- Automatic model management

### Memory Management
- Proper cleanup of ML Kit resources
- Efficient bitmap handling
- Memory-conscious image processing

## Testing

### Unit Tests
```kotlin
@Test
fun `recognizeText returns processing state then success`() = runTest {
    // Test implementation
}
```

### Script Detection Tests
```kotlin
@Test
fun `detectScriptType correctly identifies English text`() {
    val result = ScriptDetector.detectScriptType("Hello World")
    assertEquals(ScriptType.ENGLISH, result)
}
```

### Integration Tests
- Test with real images
- Test with different script types
- Test error scenarios
- Test performance with large images

## Dependencies

### ML Kit Dependencies
```kotlin
implementation("com.google.mlkit:text-recognition:16.0.0")
implementation("com.google.mlkit:text-recognition-latin:16.0.0")
```

### Additional Dependencies
```kotlin
implementation("androidx.camera:camera-core:1.3.1")
implementation("androidx.camera:camera-camera2:1.3.1")
implementation("androidx.camera:camera-lifecycle:1.3.1")
implementation("androidx.camera:camera-view:1.3.1")
```

## Future Enhancements

### Planned Features
1. **Additional Script Support**: Chinese, Japanese, Korean
2. **Handwriting Recognition**: Support for handwritten text
3. **Real-time Recognition**: Live camera feed processing
4. **Custom Model Training**: Domain-specific models
5. **OCR Post-processing**: Text correction and formatting

### Performance Optimizations
1. **Batch Processing**: Process multiple images simultaneously
2. **Caching**: Cache recognition results
3. **Parallel Processing**: Multi-threaded recognition
4. **Model Optimization**: Quantized models for faster processing

## Troubleshooting

### Common Issues

1. **Low Recognition Accuracy**
   - Ensure good image quality
   - Check lighting conditions
   - Verify text is clearly visible
   - Try different angles

2. **Script Detection Issues**
   - Check Unicode support
   - Verify font rendering
   - Test with known good text

3. **Performance Issues**
   - Reduce image resolution
   - Use appropriate image format
   - Check device capabilities
   - Monitor memory usage

### Debug Information

Enable debug logging to troubleshoot issues:

```kotlin
// Enable ML Kit debug logging
FirebaseApp.initializeApp(context)
```

## Security and Privacy

- **On-Device Processing**: No data leaves the device
- **No Network Calls**: All processing is local
- **No Data Collection**: No user data is collected
- **Privacy Compliant**: Meets GDPR and other privacy requirements
