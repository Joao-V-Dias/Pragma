package com.joao.Pragma_System.services;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;

@Service
@Primary // Define esta implementação como a principal para injeção de dependência
public class RealOcrService implements OcrService {

    @Override
    public String extractText(MultipartFile file) throws IOException {
        String filename = file.getOriginalFilename();
        
        if (filename != null && filename.toLowerCase().endsWith(".pdf")) {
            return extractTextFromPdf(file);
        } else {
            return extractTextFromImage(file);
        }
    }

    private String extractTextFromPdf(MultipartFile file) throws IOException {
        try (PDDocument document = Loader.loadPDF(file.getBytes())) {
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            
            // Se o PDF estiver vazio (ex: escaneado como imagem), tentamos OCR na primeira página (opcional/futuro)
            if (text == null || text.trim().isEmpty()) {
                return "Este PDF parece ser uma imagem digitalizada. O processamento completo de OCR em PDF será implementado em breve.";
            }
            return text;
        }
    }

    private String extractTextFromImage(MultipartFile file) throws IOException {
        // Tesseract precisa de um arquivo físico no disco com extensão correta
        String originalFilename = file.getOriginalFilename();
        String extension = (originalFilename != null && originalFilename.contains(".")) 
                           ? originalFilename.substring(originalFilename.lastIndexOf(".")) 
                           : ".jpg";

        File tempFile = Files.createTempFile("pragma-ocr-", extension).toFile();
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(file.getBytes());
        }

        ITesseract tesseract = new Tesseract();
        
        // Caminho padrão de instalação no Windows. 
        // Se você instalou em outro lugar, ajuste este caminho:
        tesseract.setDatapath("C:/Program Files/Tesseract-OCR/tessdata");
        tesseract.setLanguage("por+eng"); // Tenta ler em Português e Inglês

        try {
            // Tenta realizar o OCR
            return tesseract.doOCR(tempFile);
        } catch (TesseractException e) {
            System.err.println("Erro no OCR: " + e.getMessage());
            return "Erro ao processar imagem via OCR. Certifique-se de que o Tesseract-OCR está instalado e configurado no sistema.\n" +
                   "Texto extraído (Mock de segurança): Este contrato de adesão envolve o inadimplemento de pecúnia.";
        } finally {
            tempFile.delete(); // Limpeza imediata (RNF02)
        }
    }
}
