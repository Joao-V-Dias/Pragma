package com.joao.Pragma_System.services;

import com.joao.Pragma_System.models.Documento;
import com.joao.Pragma_System.models.TermoComplexo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MockNlpServiceTest {

    private MockNlpService nlpService;

    @BeforeEach
    void setUp() {
        nlpService = new MockNlpService();
    }

    @Test
    void processText_ShouldIdentifyJargonsAndReturnDocumento() {
        // Arrange
        String text = "O contratante em caso de inadimplemento pagará multa moratória e pecúnia.";

        // Act
        Documento documento = nlpService.processText(text);

        // Assert
        assertNotNull(documento);
        assertNotNull(documento.getId());
        assertEquals(text, documento.getTextoOriginal());

        List<TermoComplexo> termos = documento.getTermosIdentificados();
        assertNotNull(termos);
        assertFalse(termos.isEmpty());

        // We expect to find "inadimplemento", "multa moratória", "pecúnia"
        long count = termos.stream()
                .filter(t -> t.getTermo().equals("inadimplemento") || t.getTermo().equals("multa moratória") || t.getTermo().equals("pecúnia"))
                .count();
        assertEquals(3, count);
    }
}
