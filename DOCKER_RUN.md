# Guía de Ejecución con Docker - MS Monitoreo Analítica V2

Componente del ecosistema encargado de consolidar métricas transaccionales y proveer datos analíticos agregados para la visualización del frontend.

## 1. Puertos e Infraestructura
* **Puerto Interno/Host:** `8084`
* **Red Externa:** Conectado a la red corporativa de Docker `innovatech-net`.

## 2. Ejecución
```bash
docker compose up -d --build ms-monitoreo-analitica