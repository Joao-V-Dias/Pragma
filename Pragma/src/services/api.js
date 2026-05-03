const BASE_URL = 'http://10.0.2.2:8080/api'; // IP padrão para acessar o localhost do host no Android Emulator

export const simplifyDocument = async (file) => {
  const formData = new FormData();
  
  // No React Native, o arquivo precisa ter esse formato para o FormData
  formData.append('file', {
    uri: file.uri,
    name: file.name || 'document.pdf',
    type: file.mimeType || 'application/pdf',
  });

  try {
    const response = await fetch(`${BASE_URL}/documents/simplify`, {
      method: 'POST',
      body: formData,
      headers: {
        'Content-Type': 'multipart/form-data',
      },
    });

    if (!response.ok) {
      throw new Error('Erro ao processar documento');
    }

    return await response.json();
  } catch (error) {
    console.error('API Error:', error);
    throw error;
  }
};
