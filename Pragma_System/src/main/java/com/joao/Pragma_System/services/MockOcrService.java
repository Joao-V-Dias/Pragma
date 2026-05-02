package com.joao.Pragma_System.services;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@Service
public class MockOcrService implements OcrService {

    @Override
    public String extractText(MultipartFile file) throws IOException {
        // Mocked extracted text
        return "Este é um contrato de adesão padrão. O CONTRATANTE obriga-se a pagar o montante devido através de pecúnia. Em caso de inadimplemento, haverá rescisão contratual imediata e aplicação de multa moratória de 2%. O foro eleito é a comarca da capital. Cláusula leonina presente.";
    }
}
