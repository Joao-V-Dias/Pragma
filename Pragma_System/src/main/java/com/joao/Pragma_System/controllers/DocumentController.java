package com.joao.Pragma_System.controllers;

import com.joao.Pragma_System.models.Documento;
import com.joao.Pragma_System.services.DocumentFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "*")
public class DocumentController {

    private final DocumentFacade documentFacade;

    @Autowired
    public DocumentController(DocumentFacade documentFacade) {
        this.documentFacade = documentFacade;
    }

    @PostMapping("/simplify")
    public ResponseEntity<Documento> simplify(@RequestParam("file") MultipartFile file) {
        try {
            // O processamento ocorre em memória, cumprindo o RNF02 (não armazenamento permanente)
            Documento simplifiedDoc = documentFacade.simplifyDocument(file);
            return ResponseEntity.ok(simplifiedDoc);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
