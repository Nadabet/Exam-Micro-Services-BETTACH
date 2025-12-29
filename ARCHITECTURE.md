# 🏗️ ARCHITECTURE MICROSERVICES - DOCUMENTATION COMPLÈTE

## 📊 Vue d'ensemble

Cette architecture implémente un système de gestion d'inventaire et de commandes utilisant les patterns **CQRS**, **Event Sourcing** et **Saga**.

## 🎯 Services Développés

### 1️⃣ Config Service (Port 8888)
**Rôle**: Configuration centralisée pour tous les microservices

**Technologies**:
- Spring Cloud Config Server
- Profils: dev, prod

**Fichiers de configuration**:
- `inventory-service.yml` - Configuration pour Inventory Service
- `order-service.yml` - Configuration pour Order Service  
- `gateway-service.yml` - Configuration pour Gateway

### 2️⃣ Discovery Service (Port 8761)
**Rôle**: Service Discovery avec Eureka

**Fonctionnalités**:
- Enregistrement automatique des services
- Load balancing côté client
- Health checks
- Dashboard: http://localhost:8761

### 3️⃣ Gateway Service (Port 8080)
**Rôle**: Point d'entrée unique (API Gateway)

**Fonctionnalités**:
- Routing dynamique vers les microservices
- CORS configuré pour Angular (localhost:4200)
- Load balancing via Eureka
- Circuit breaker (Resilience4j)

**Routes**:
```
/api/inventory/** → INVENTORY-SERVICE
/api/orders/**    → ORDER-SERVICE
```

### 4️⃣ Inventory Service (Port 8081)
**Rôle**: Gestion des produits avec CQRS et Event Sourcing

#### 📝 Command Side (Écriture)
**Aggregates**:
- `ProductAggregate` - Gère le cycle de vie des produits

**Commands**:
- `CreateProductCommand` - Créer un produit
- `UpdateProductCommand` - Mettre à jour un produit
- `UpdateStockCommand` - Mettre à jour le stock
- `DeleteProductCommand` - Supprimer un produit

**Events**:
- `ProductCreatedEvent` - Produit créé
- `ProductUpdatedEvent` - Produit mis à jour
- `StockUpdatedEvent` - Stock mis à jour
- `ProductDeletedEvent` - Produit supprimé

**Controller**:
- `ProductCommandController` - Endpoints pour les commandes

#### 🔍 Query Side (Lecture)
**Entities**:
- `ProductView` - Vue en lecture seule des produits
- `CategoryView` - Vue des catégories

**Queries**:
- `GetAllProductsQuery` - Tous les produits
- `GetProductByIdQuery` - Produit par ID
- `GetProductsByCategoryQuery` - Produits par catégorie
- `GetProductsByStatusQuery` - Produits par statut

**Projections**:
- `ProductProjection` - Synchronise les événements vers la base de lecture

**Controller**:
- `ProductQueryController` - Endpoints pour les requêtes

#### 📊 Enums
```java
ProductStatus {
    AVAILABLE,       // Disponible
    OUT_OF_STOCK,    // Rupture de stock
    IN_PRODUCTION,   // En production
    DISCONTINUED     // Discontinué
}
```

### 5️⃣ Order Service (Port 8082)
**Rôle**: Gestion des commandes avec CQRS, Event Sourcing et Saga

#### 📝 Command Side
**Aggregates**:
- `OrderAggregate` - Gère le cycle de vie des commandes

**Commands**:
- `CreateOrderCommand` - Créer une commande
- `ValidateOrderCommand` - Valider une commande
- `CancelOrderCommand` - Annuler une commande

**Events**:
- `OrderCreatedEvent` - Commande créée
- `OrderValidatedEvent` - Commande validée
- `OrderCancelledEvent` - Commande annulée

#### 🔄 Saga Pattern
**OrderSaga**:
- Démarre lors de `OrderCreatedEvent`
- Vérifie la disponibilité du stock
- Valide ou annule la commande selon le résultat

#### 🔍 Query Side
**Entities**:
- `OrderView` - Vue des commandes
- `OrderLineView` - Vue des lignes de commande

**Projections**:
- `OrderProjection` - Synchronise les événements

#### 📊 Enums
```java
OrderStatus {
    PENDING,      // En attente
    VALIDATED,    // Validée
    SHIPPED,      // Expédiée
    DELIVERED,    // Livrée
    CANCELLED     // Annulée
}
```

## 🔗 Communication Inter-Services

### Kafka Topics
- `inventory-events` - Événements du service Inventory
- `order-events` - Événements du service Order

### Event Publishers
- `ProductEventPublisher` (Inventory) - Publie les événements produits
- `OrderEventPublisher` (Order) - Publie les événements commandes

## 💾 Bases de Données

### MySQL Inventory (Port 3306)
```sql
Database: inventory_db
Tables:
  - product_view
  - category_view
  - domain_event_entry (Axon)
  - snapshot_event_entry (Axon)
```

### MySQL Order (Port 3307)
```sql
Database: order_db
Tables:
  - order_view
  - order_line_view
  - domain_event_entry (Axon)
  - snapshot_event_entry (Axon)
```

## 🎨 Patterns Implémentés

✅ **CQRS** (Command Query Responsibility Segregation)
- Séparation complète Command/Query dans chaque service
- Modèles d'écriture et de lecture distincts

✅ **Event Sourcing**
- Tous les changements d'état stockés comme événements
- Event Store géré par Axon Server
- Reconstruction de l'état via Event Replay

✅ **Saga Pattern**
- Orchestration des transactions distribuées
- Gestion de la compensation en cas d'échec
- Implémenté dans OrderSaga

✅ **API Gateway Pattern**
- Point d'entrée unique
- Routing et load balancing

✅ **Service Discovery**
- Enregistrement automatique
- Découverte dynamique des services

✅ **Centralized Configuration**
- Configuration externalisée
- Gestion des profils

✅ **Event-Driven Architecture**
- Communication asynchrone via Kafka
- Découplage des services

## 🚀 Démarrage Rapide

1. **Infrastructure**:
```bash
docker-compose up -d
```

2. **Services** (dans l'ordre):
```bash
start-services.bat
```

3. **Vérification**:
- Eureka: http://localhost:8761
- Axon: http://localhost:8024

## 📡 Endpoints API

### Inventory
- POST   `/api/inventory/commands/products`
- PUT    `/api/inventory/commands/products/{id}`
- PATCH  `/api/inventory/commands/products/{id}/stock`
- DELETE `/api/inventory/commands/products/{id}`
- GET    `/api/inventory/queries/products`
- GET    `/api/inventory/queries/products/{id}`

### Order
- POST `/api/orders/commands/orders`
- PUT  `/api/orders/commands/orders/{id}/validate`
- PUT  `/api/orders/commands/orders/{id}/cancel`

## 📦 Structure des Projets

```
exam-final-micro/
├── config-service/
├── discovery-service/
├── gateway-service/
├── inventory-service/
│   ├── command/
│   │   ├── aggregates/
│   │   ├── commands/
│   │   ├── events/
│   │   └── controllers/
│   ├── query/
│   │   ├── entities/
│   │   ├── repositories/
│   │   ├── projections/
│   │   ├── queries/
│   │   └── controllers/
│   ├── common/
│   │   ├── dtos/
│   │   └── enums/
│   └── kafka/
├── order-service/
│   ├── command/
│   ├── query/
│   ├── saga/
│   ├── common/
│   └── kafka/
├── docker-compose.yml
├── pom.xml
└── start-services.bat
```

