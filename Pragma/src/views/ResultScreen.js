import React, { useState } from 'react';
import { View, Text, StyleSheet, ScrollView, Modal, TouchableOpacity } from 'react-native';

const ResultScreen = ({ route }) => {
  // Caso não venham dados pela rota (navegação manual de teste), usa o mock
  const mockData = require('../services/mockData').mockSimplifiedDoc;
  const data = route.params?.data || mockData;
  const [selectedTerm, setSelectedTerm] = useState(null);

  const renderText = () => {
    let text = data.textoOriginal;
    const terms = data.termosIdentificados;
    
    // Ordena termos pelo tamanho (maior primeiro) para evitar que partes de uma expressão sejam capturadas antes da expressão completa
    const sortedTerms = [...terms].sort((a, b) => b.termo.length - a.termo.length);

    const parts = [];
    let i = 0;
    while (i < text.length) {
      let matched = false;
      for (const termObj of sortedTerms) {
        const termLen = termObj.termo.length;
        if (text.substring(i, i + termLen).toLowerCase() === termObj.termo.toLowerCase()) {
          parts.push(
            <Text 
              key={i} 
              style={styles.highlight} 
              onPress={() => setSelectedTerm(termObj)}
            >
              {text.substring(i, i + termLen)}
            </Text>
          );
          i += termLen;
          matched = true;
          break;
        }
      }
      if (!matched) {
        parts.push(<Text key={i}>{text[i]}</Text>);
        i++;
      }
    }
    return parts;
  };

  return (
    <View style={styles.container}>
      <ScrollView contentContainerStyle={styles.scrollContent}>
        <Text style={styles.title}>Documento Traduzido</Text>
        <View style={styles.card}>
          <Text style={styles.documentText}>
            {renderText()}
          </Text>
        </View>
        <Text style={styles.hint}>💡 Dica: Toque nas palavras destacadas para ver a tradução simples.</Text>
      </ScrollView>

      {/* Janela Flutuante (Modal) */}
      <Modal
        visible={!!selectedTerm}
        transparent={true}
        animationType="fade"
        onRequestClose={() => setSelectedTerm(null)}
      >
        <TouchableOpacity 
          style={styles.modalOverlay} 
          activeOpacity={1} 
          onPress={() => setSelectedTerm(null)}
        >
          <View style={styles.modalContent}>
            <Text style={styles.modalTerm}>{selectedTerm?.termo}</Text>
            <View style={styles.divider} />
            <Text style={styles.modalExplanation}>{selectedTerm?.explicacao}</Text>
            <TouchableOpacity 
              style={styles.closeButton} 
              onPress={() => setSelectedTerm(null)}
            >
              <Text style={styles.closeButtonText}>Entendi</Text>
            </TouchableOpacity>
          </View>
        </TouchableOpacity>
      </Modal>
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#F9F9F9',
  },
  scrollContent: {
    padding: 20,
    paddingBottom: 40,
  },
  title: {
    fontSize: 24,
    fontWeight: 'bold',
    marginBottom: 20,
    color: '#1A1A1A',
  },
  card: {
    backgroundColor: '#FFF',
    padding: 20,
    borderRadius: 16,
    elevation: 4,
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 4 },
    shadowOpacity: 0.1,
    shadowRadius: 8,
    borderWidth: 1,
    borderColor: '#E0E0E0',
  },
  documentText: {
    fontSize: 18,
    lineHeight: 30,
    color: '#333',
  },
  highlight: {
    backgroundColor: '#FFF59D',
    fontWeight: '700',
    color: '#E65100',
    paddingHorizontal: 2,
    borderRadius: 4,
  },
  hint: {
    marginTop: 20,
    fontSize: 15,
    color: '#666',
    textAlign: 'center',
    backgroundColor: '#E8EAF6',
    padding: 10,
    borderRadius: 8,
  },
  modalOverlay: {
    flex: 1,
    backgroundColor: 'rgba(0,0,0,0.6)',
    justifyContent: 'center',
    alignItems: 'center',
  },
  modalContent: {
    width: '85%',
    backgroundColor: '#FFF',
    borderRadius: 24,
    padding: 30,
    alignItems: 'center',
    elevation: 20,
  },
  modalTerm: {
    fontSize: 22,
    fontWeight: 'bold',
    color: '#6200EE',
    marginBottom: 10,
    textAlign: 'center',
  },
  divider: {
    width: 40,
    height: 4,
    backgroundColor: '#6200EE',
    borderRadius: 2,
    marginBottom: 20,
  },
  modalExplanation: {
    fontSize: 19,
    textAlign: 'center',
    color: '#444',
    lineHeight: 28,
    marginBottom: 25,
  },
  closeButton: {
    backgroundColor: '#6200EE',
    paddingHorizontal: 40,
    paddingVertical: 14,
    borderRadius: 30,
  },
  closeButtonText: {
    color: '#FFF',
    fontSize: 16,
    fontWeight: 'bold',
  },
});

export default ResultScreen;
