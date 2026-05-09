const BASE_URL = 'http://192.168.1.8:8080/api'; // IP do host na rede local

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
