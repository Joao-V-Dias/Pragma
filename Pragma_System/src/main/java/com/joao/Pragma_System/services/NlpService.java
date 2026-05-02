package com.joao.Pragma_System.services;

import com.joao.Pragma_System.models.Documento;

public interface NlpService {
    Documento processText(String text);
}
