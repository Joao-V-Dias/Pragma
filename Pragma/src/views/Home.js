import React, { useEffect, useState } from 'react';
import { StyleSheet, Text, View, ActivityIndicator } from 'react-native';

export default function Home() {
  const [status, setStatus] = useState('Verificando API...');

  useEffect(() => {
    // Phase 1 test: Disparar requisição GET para o /api/status
    // Note: Emuladores Android geralmente acessam localhost do host via 10.0.2.2
    fetch('http://10.0.2.2:8080/api/status')
      .then(response => response.json())
      .then(data => {
        setStatus(`API Online: v${data.version}`);
      })
      .catch(error => {
        setStatus('API Offline ou não acessível (verifique a rede/emulador)');
      });
  }, []);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Pragma App</Text>
      <Text style={styles.subtitle}>Simplifique a burocracia</Text>
      
      <View style={styles.statusBox}>
        <Text style={styles.statusText}>{status}</Text>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#f5f5f5',
    alignItems: 'center',
    justifyContent: 'center',
    padding: 20,
  },
  title: {
    fontSize: 28,
    fontWeight: 'bold',
    color: '#333',
    marginBottom: 10,
  },
  subtitle: {
    fontSize: 16,
    color: '#666',
    marginBottom: 40,
  },
  statusBox: {
    padding: 15,
    backgroundColor: '#e0e0e0',
    borderRadius: 8,
  },
  statusText: {
    fontSize: 14,
    color: '#444',
  }
});
