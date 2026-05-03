package com.joao.Pragma_System.services;

import com.joao.Pragma_System.models.Documento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class DocumentFacade {

    private final OcrService ocrService;
    private final NlpService nlpService;

    @Autowired
    public DocumentFacade(OcrService ocrService, NlpService nlpService) {
        this.ocrService = ocrService;
        this.nlpService = nlpService;
    }

    public Documento simplifyDocument(MultipartFile file) throws IOException {
        // 1. OCR: Extrair texto do arquivo usando RealOcrService (Tesseract/PDFBox)
        String extractedText = ocrService.extractText(file);
        
        // 2. NLP: Processar o texto para simplificar jargões usando RealNlpService (IA/Processamento Avançado)
        return nlpService.processText(extractedText);
    }
}
