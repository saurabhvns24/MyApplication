package com.example.myapplication.domain.usecase.textrecognition

import com.example.myapplication.domain.model.RecognitionState
import com.example.myapplication.domain.model.ScriptType
import com.example.myapplication.domain.model.TextRecognitionResult
import com.example.myapplication.domain.repository.TextRecognitionRepository
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class RecognizeTextUseCaseTest {
    
    private lateinit var textRecognitionRepository: TextRecognitionRepository
    private lateinit var recognizeTextUseCase: RecognizeTextUseCase
    
    @Before
    fun setUp() {
        textRecognitionRepository = mockk()
        recognizeTextUseCase = RecognizeTextUseCase(textRecognitionRepository)
    }
    
    @Test
    fun `recognizeText returns processing state then success`() = runTest {
        // Given
        val imageBytes = "test image bytes".toByteArray()
        val expectedResult = TextRecognitionResult(
            recognizedText = "Hello World",
            confidence = 0.95f,
            scriptType = ScriptType.ENGLISH
        )
        
        every { textRecognitionRepository.recognizeText(imageBytes) } returns flowOf(
            RecognitionState.Processing,
            RecognitionState.Success(expectedResult)
        )
        
        // When
        val result = recognizeTextUseCase(imageBytes)
        
        // Then
        val states = mutableListOf<RecognitionState>()
        result.collect { state ->
            states.add(state)
        }
        
        assertEquals(2, states.size)
        assertTrue(states[0] is RecognitionState.Processing)
        assertTrue(states[1] is RecognitionState.Success)
        assertEquals(expectedResult, (states[1] as RecognitionState.Success).result)
    }
    
    @Test
    fun `recognizeTextFromUri returns success for valid URI`() = runTest {
        // Given
        val imageUri = "content://test/image.jpg"
        val expectedResult = TextRecognitionResult(
            recognizedText = "नमस्ते दुनिया",
            confidence = 0.88f,
            scriptType = ScriptType.HINDI
        )
        
        every { textRecognitionRepository.recognizeTextFromUri(imageUri) } returns flowOf(
            RecognitionState.Processing,
            RecognitionState.Success(expectedResult)
        )
        
        // When
        val result = recognizeTextUseCase.invokeFromUri(imageUri)
        
        // Then
        val states = mutableListOf<RecognitionState>()
        result.collect { state ->
            states.add(state)
        }
        
        assertEquals(2, states.size)
        assertTrue(states[0] is RecognitionState.Processing)
        assertTrue(states[1] is RecognitionState.Success)
        assertEquals(expectedResult, (states[1] as RecognitionState.Success).result)
    }
    
    @Test
    fun `recognizeText returns error state on failure`() = runTest {
        // Given
        val imageBytes = "invalid image bytes".toByteArray()
        val errorMessage = "Failed to process image"
        
        every { textRecognitionRepository.recognizeText(imageBytes) } returns flowOf(
            RecognitionState.Processing,
            RecognitionState.Error(errorMessage)
        )
        
        // When
        val result = recognizeTextUseCase(imageBytes)
        
        // Then
        val states = mutableListOf<RecognitionState>()
        result.collect { state ->
            states.add(state)
        }
        
        assertEquals(2, states.size)
        assertTrue(states[0] is RecognitionState.Processing)
        assertTrue(states[1] is RecognitionState.Error)
        assertEquals(errorMessage, (states[1] as RecognitionState.Error).message)
    }
    
    @Test
    fun `isModelDownloaded returns true when model is available`() {
        // Given
        every { textRecognitionRepository.isModelDownloaded() } returns true
        
        // When
        val result = recognizeTextUseCase.isModelDownloaded()
        
        // Then
        assertTrue(result)
    }
    
    @Test
    fun `downloadModel returns success flow`() = runTest {
        // Given
        coEvery { textRecognitionRepository.downloadModel() } returns flowOf(true)
        
        // When
        val result = recognizeTextUseCase.downloadModel()
        
        // Then
        val downloadResult = mutableListOf<Boolean>()
        result.collect { success ->
            downloadResult.add(success)
        }
        
        assertEquals(1, downloadResult.size)
        assertTrue(downloadResult[0])
    }
    
    @Test
    fun `recognizeText handles Urdu script correctly`() = runTest {
        // Given
        val imageBytes = "urdu text image".toByteArray()
        val expectedResult = TextRecognitionResult(
            recognizedText = "سلام دنیا",
            confidence = 0.92f,
            scriptType = ScriptType.URDU
        )
        
        every { textRecognitionRepository.recognizeText(imageBytes) } returns flowOf(
            RecognitionState.Success(expectedResult)
        )
        
        // When
        val result = recognizeTextUseCase(imageBytes)
        
        // Then
        val states = mutableListOf<RecognitionState>()
        result.collect { state ->
            states.add(state)
        }
        
        assertEquals(1, states.size)
        assertTrue(states[0] is RecognitionState.Success)
        val successState = states[0] as RecognitionState.Success
        assertEquals(ScriptType.URDU, successState.result.scriptType)
        assertEquals("سلام دنیا", successState.result.recognizedText)
    }
    
    @Test
    fun `recognizeText handles unknown script gracefully`() = runTest {
        // Given
        val imageBytes = "mixed script image".toByteArray()
        val expectedResult = TextRecognitionResult(
            recognizedText = "Mixed123!@#",
            confidence = 0.75f,
            scriptType = ScriptType.UNKNOWN
        )
        
        every { textRecognitionRepository.recognizeText(imageBytes) } returns flowOf(
            RecognitionState.Success(expectedResult)
        )
        
        // When
        val result = recognizeTextUseCase(imageBytes)
        
        // Then
        val states = mutableListOf<RecognitionState>()
        result.collect { state ->
            states.add(state)
        }
        
        assertEquals(1, states.size)
        assertTrue(states[0] is RecognitionState.Success)
        val successState = states[0] as RecognitionState.Success
        assertEquals(ScriptType.UNKNOWN, successState.result.scriptType)
        assertTrue(successState.result.confidence < 0.8f) // Lower confidence for unknown script
    }
}
