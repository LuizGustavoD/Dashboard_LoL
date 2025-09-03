# LoL Dashboard

Este projeto é um dashboard visual para exibir o status do League of Legends (LoL), utilizando dados obtidos da API da Riot Games. O objetivo é criar uma interface intuitiva e informativa para jogadores acompanharem estatísticas, partidas e informações relevantes do jogo em tempo real.

## Estado do Projeto
O projeto está em fase inicial de desenvolvimento. Algumas funcionalidades básicas já foram estruturadas, mas ainda há muito a ser implementado, incluindo integração completa com a API da Riot, autenticação, e visualizações avançadas.

## Funcionalidades Planejadas
- Visualização de estatísticas de partidas do LoL
- Consulta de status de jogadores e partidas
- Interface amigável e responsiva
- Integração com a API oficial da Riot Games

## Estrutura do Projeto
O projeto está dividido em duas partes principais:

### Backend
- **Java + Spring Boot**
- Estrutura de serviços, controladores e modelos para manipulação dos dados da API
- Localização: `backend/Dashboard/Dashboard/`

### Frontend
- **React + Vite**
- Interface visual do dashboard
- Localização: `frontend/lolDashboards/`

## Tecnologias Utilizadas
- **Java 17+**
- **Spring Boot**
- **React**
- **Vite**
- **HTML/CSS/JS**
- **API da Riot Games** (planejado)

## Como Executar
### Backend
1. Navegue até `backend/Dashboard/Dashboard/`
2. Execute o comando:
   ```bash
   ./mvnw spring-boot:run
   ```
   Ou, no Windows:
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

### Frontend
1. Navegue até `frontend/lolDashboards/`
2. Instale as dependências:
   ```bash
   npm install
   ```
3. Inicie o servidor de desenvolvimento:
   ```bash
   npm run dev
   ```

## Contribuição
Sinta-se à vontade para abrir issues ou enviar pull requests. Toda contribuição é bem-vinda!

## Licença
Este projeto está sob a licença MIT.

---

> Projeto em desenvolvimento inicial. Fique à vontade para sugerir melhorias!
