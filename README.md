# Sistema de alquiler de vestuario - IntelliJ + Maven

Proyecto para el caso "Los Atuendos".

## Incluye
- Registro de clientes, empleados y prendas
- Registro de servicio de alquiler con validaciones
- Consulta por número de servicio
- Consulta de servicios vigentes por cliente, ordenados por fecha
- Consulta de servicios por fecha de alquiler
- Consulta de prendas por talla agrupadas por tipo
- Registro de prendas para lavandería con prioridad
- Visualización de lavandería pendiente
- Envío por tandas a lavandería

## Patrones usados
- Factory Method
- Builder
- Composite
- Facade
- Adapter

## Cómo usar
1. Ejecuta schema.sql en MySQL
2. Ajusta application.properties
3. Abre el proyecto en IntelliJ como Maven
4. Ejecuta com.atuendos.app.Main
