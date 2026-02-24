# 🔧 Monitoramento de Motor com ESP32
## 📌 Descrição

Projeto desenvolvido com ESP32 para monitoramento de parâmetros de um motor, realizando a leitura de temperatura, vibração e corrente elétrica.
Os dados são exibidos localmente em um display LCD e enviados via MQTT para monitoramento remoto em tempo real.

## 🛠 Tecnologias Utilizadas

ESP32

C++ (Arduino Framework)

Wokwi (Simulação)

MQTT (broker.emqx.io)

Java (backend para recepção dos dados)

## ⚙️ Funcionamento

### O ESP32 conecta-se à rede Wi-Fi.

### Realiza a leitura:

🌡 Temperatura (DHT22)

📳 Vibração (Potenciômetro)

⚡ Corrente (Potenciômetro)

### Exibe os valores no LCD I2C.

### Publica os dados no tópico MQTT configurado.

O sistema em Java recebe e exibe as informações no console.

## 📡 Comunicação

Protocolo: MQTT

Broker: broker.emqx.io

Publicação periódica dos dados a cada ciclo de leitura.

## 🎯 Objetivo

Simular um sistema de monitoramento industrial aplicado a motores elétricos, permitindo acompanhamento remoto e em tempo real dos principais parâmetros operacionais.

## ❀ Desenvolvido por Jhulia Reichardt 𖹭
