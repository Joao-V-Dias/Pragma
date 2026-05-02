package com.joao.Pragma_System.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MockOcrServiceTest {

    private MockOcrService ocrService;

    @BeforeEach
    void setUp() {
        ocrService = new MockOcrService();
    }

    @Test
    void extractText_ShouldReturnMockedText() throws IOException {
        // Arrange
        MultipartFile mockFile = new MockMultipartFile("file", "test.pdf", "application/pdf", "dummy content".getBytes());

        // Act
        String text = ocrService.extractText(mockFile);

        // Assert
        assertNotNull(text);
        assertTrue(text.contains("Este é um contrato de adesão padrão"));
    }
}
