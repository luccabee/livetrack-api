# LiveTrack API 📡

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green)
![WebSocket](https://img.shields.io/badge/WebSocket-STOMP-orange)

API para simulação de rastreamento de entregas em tempo real, demonstrando uma arquitetura de eventos com Java, Spring Boot e WebSockets.

## 💡 Conceito do Projeto

Este não é um CRUD genérico. O objetivo é demonstrar uma arquitetura de sistema reativo que usa múltiplos protocolos para comunicação:

1.  Um **endpoint HTTP REST** (`/api/locations/{id}`) recebe atualizações de localização de um "entregador" (simulado via Postman).
2.  Um **servidor WebSocket** (`/ws-tracker`) transmite essas atualizações instantaneamente para qualquer "cliente" (uma página HTML) que esteja inscrito no tópico daquela entrega.

## 🛠️ Tecnologias Utilizadas

* **Java 17** e **Spring Boot 3**
* **Spring Web** (para o endpoint REST)
* **Spring WebSocket** (para a comunicação em tempo real)
* **STOMP** (protocolo de mensagens usado sobre WebSocket)
* **HTML & JavaScript** (com `SockJS` e `Stomp.js` para o cliente de teste)
* **Maven**

## ⚙️ Como Testar (O Fluxo em Tempo Real)

1.  Execute a aplicação (`LivetrackApiApplication.java`). O servidor subirá na porta `8082`.

2.  **Abra o Cliente (Navegador):**
    * Acesse a URL abaixo para "assistir" ao rastreamento do pedido `123`:
    * `http://localhost:8082/tracker.html?id=123`
    * A página deve carregar e mostrar "Status: Conectado!".

3.  **Abra o Entregador (Postman):**
    * Envie uma requisição `POST` para o endpoint da API correspondente ao ID `123`:
    * **URL:** `http://localhost:8082/api/locations/123`
    * **Body (JSON):**
        ```json
        {
            "latitude": -23.5505,
            "longitude": -46.6333
        }
        ```
4.  **Veja a Mágica:**
    * Ao clicar em "Send" no Postman, a página no seu navegador será atualizada instantaneamente com as novas coordenadas, sem precisar recarregar.

---
Desenvolvido por **[Lucca B]**.