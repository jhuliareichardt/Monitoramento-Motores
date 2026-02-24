package br.com.senai.automacao;
import org.eclipse.paho.client.mqttv3.*;

public class motorEletrico {
    public static void main(String[] args) {
        String broker = "tcp://broker.emqx.io:1883";
        String topic = "telemetria/motores/jhu";

try {
    MqttClient client = new MqttClient(broker, MqttClient.generateClientId());
       client.connect();
       System.out.println("Conectado! Aguardando dados...");

       client.subscribe(topic, (t, msg) -> {
          String payload = new String(msg.getPayload());
          System.out.println("Dados de Telemetria Coletados com Sucesso: [" + payload + "]");
            });

        } catch (MqttException e) {
            e.printStackTrace();
        }
    }
}