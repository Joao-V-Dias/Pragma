import React, { useState } from 'react';
import { StyleSheet, Text, View, TouchableOpacity, ActivityIndicator } from 'react-native';
import { FileUp, Image as ImageIcon } from 'lucide-react-native';

export default function Home({ navigation }) {
  const [loading, setLoading] = useState(false);

  const handleSimulatedUpload = () => {
    setLoading(true);
    
    // Simula o tempo de processamento conforme RNF01
    setTimeout(() => {
      setLoading(false);
      navigation.navigate('Result');
    }, 2000);
  };

  return (
    <View style={styles.container}>
      <View style={styles.header}>
        <Text style={styles.title}>Pragma</Text>
        <Text style={styles.subtitle}>Sua ponte para entender documentos complexos</Text>
      </View>

      <View style={styles.uploadArea}>
        <Text style={styles.uploadTitle}>Selecione seu documento</Text>
        
        <TouchableOpacity 
          style={styles.uploadButton} 
          onPress={handleSimulatedUpload}
          disabled={loading}
        >
          <FileUp color="#FFF" size={32} />
          <Text style={styles.buttonText}>Enviar PDF</Text>
        </TouchableOpacity>

        <TouchableOpacity 
          style={[styles.uploadButton, styles.secondaryButton]} 
          onPress={handleSimulatedUpload}
          disabled={loading}
        >
          <ImageIcon color="#6200EE" size={32} />
          <Text style={[styles.buttonText, styles.secondaryButtonText]}>Tirar Foto</Text>
        </TouchableOpacity>
      </View>

      {loading && (
        <View style={styles.loadingOverlay}>
          <ActivityIndicator size="large" color="#6200EE" />
          <Text style={styles.loadingText}>Traduzindo juridiquês...</Text>
        </View>
      )}

      <Text style={styles.footerText}>Fase 4: Navegação e Mocks de UI</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#F5F5F5',
    padding: 20,
    justifyContent: 'center',
  },
  header: {
    alignItems: 'center',
    marginBottom: 50,
  },
  title: {
    fontSize: 42,
    fontWeight: 'bold',
    color: '#6200EE',
  },
  subtitle: {
    fontSize: 16,
    color: '#666',
    textAlign: 'center',
    marginTop: 10,
  },
  uploadArea: {
    backgroundColor: '#FFF',
    padding: 30,
    borderRadius: 20,
    elevation: 5,
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 2 },
    shadowOpacity: 0.2,
    shadowRadius: 10,
    alignItems: 'center',
  },
  uploadTitle: {
    fontSize: 20,
    fontWeight: 'bold',
    color: '#333',
    marginBottom: 25,
  },
  uploadButton: {
    backgroundColor: '#6200EE',
    width: '100%',
    height: 70,
    borderRadius: 15,
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: 15,
  },
  secondaryButton: {
    backgroundColor: '#FFF',
    borderWidth: 2,
    borderColor: '#6200EE',
  },
  buttonText: {
    color: '#FFF',
    fontSize: 18,
    fontWeight: 'bold',
    marginLeft: 15,
  },
  secondaryButtonText: {
    color: '#6200EE',
  },
  loadingOverlay: {
    position: 'absolute',
    top: 0,
    left: 0,
    right: 0,
    bottom: 0,
    backgroundColor: 'rgba(255,255,255,0.8)',
    justifyContent: 'center',
    alignItems: 'center',
    zIndex: 10,
  },
  loadingText: {
    marginTop: 15,
    fontSize: 18,
    color: '#6200EE',
    fontWeight: 'bold',
  },
  footerText: {
    position: 'absolute',
    bottom: 20,
    alignSelf: 'center',
    color: '#AAA',
    fontSize: 12,
  }
});
