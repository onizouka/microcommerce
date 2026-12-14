# 🛒 Microcommerce

## 📖 Présentation

Microcommerce est une application de commerce électronique développée
dans le cadre d'un projet scolaire.

L'objectif est de mettre en pratique une architecture microservices
avec Spring Boot, Spring Cloud, Eureka et une API Gateway.

L'application permet de :
- Gérer un catalogue de produits.
- Gérer les stocks des produits.
- Créer et consulter des commandes.
- Vérifier la disponibilité des produits.
- Refuser les commandes lorsque le stock est insuffisant.
- Faire communiquer les microservices avec RestClient.
- Centraliser les requêtes HTTP grâce à une API Gateway.

## 🛠️ Technologies utilisées

| Technologie | Version / Utilisation |
|------------|----------------------|
| Java | 21 |
| Spring Boot | 4.1.2 |
| Spring Cloud | 2025.1.4 |
| Spring Cloud Netflix Eureka | Service Discovery |
| Spring Cloud Gateway MVC | API Gateway |
| Spring Data JPA | Persistance des données |
| H2 Database | Bases de données |
| RestClient | Communication HTTP |
| Spring Cloud LoadBalancer | Répartition et découverte des services |
| Maven | Gestion des dépendances |
| IntelliJ IDEA | Environnement de développement |
| Postman | Tests des API REST |

## 🏗️ Architecture microservices

Le projet est composé de cinq applications Spring Boot.

### 1. Discovery Service

Port : 8761

Serveur Eureka permettant aux microservices de s'enregistrer
et de se découvrir automatiquement.

### 2. API Gateway

Port : 8080

Point d'entrée unique de l'application.

La passerelle redirige les requêtes vers les microservices
Product, Order et Inventory.

### 3. Product Service

Port : 8081

Responsabilités :
- Créer un produit.
- Consulter les produits.
- Modifier un produit.
- Supprimer un produit.
- Initialiser le stock d'un nouveau produit à zéro.

Base de données : productdb

### 4. Order Service

Port : 8082

Responsabilités :
- Créer une commande.
- Consulter les commandes.
- Modifier le statut d'une commande.
- Supprimer une commande.
- Vérifier l'existence du produit.
- Demander la diminution du stock.
- Refuser une commande si le stock est insuffisant.

Base de données : orderdb

### 5. Inventory Service

Port : 8083

Responsabilités :
- Initialiser le stock d'un produit.
- Consulter l'inventaire.
- Modifier la quantité disponible.
- Décrémenter le stock.
- Refuser une opération si le stock est insuffisant.
- Récupérer le nom et la catégorie du produit.

Base de données : inventorydb

## 📁 Structure du projet

microcommerce/
│
├── discovery/
│   ├── pom.xml
│   └── src/
│
├── gateway/
│   ├── pom.xml
│   └── src/
│
├── product/
│   ├── pom.xml
│   └── src/
│
├── order/
│   ├── pom.xml
│   └── src/
│
├── inventory/
│   ├── pom.xml
│   └── src/
│
└── README.md

Chaque microservice possède son propre projet Maven.

## 🚀 Installation et démarrage

### Prérequis

Installer :

- Java JDK 21
- Maven
- IntelliJ IDEA
- Postman
- Git

### 1. Cloner le projet

```bash
git clone https://github.com/VOTRE-PSEUDO/microcommerce.git
```

Remplacer VOTRE-PSEUDO par le nom du compte GitHub.

### 2. Compiler les microservices

Depuis le dossier de chaque service :

```bash
mvn clean package
```

### 3. Démarrer les applications

Respecter l'ordre suivant :

1. Discovery
2. Product
3. Inventory
4. Order
5. Gateway

Dans chaque dossier :

```bash
mvn spring-boot:run
```

Les applications doivent rester démarrées simultanément.

### 4. Vérifier Eureka

Ouvrir :

http://localhost:8761

Les services suivants doivent apparaître avec le statut UP :

- PRODUCT
- ORDER
- INVENTORY
- GATEWAY

## 🌐 API REST

Toutes les API sont accessibles via la passerelle
sur le port 8080.

### Product Service

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | /products | Liste des produits |
| GET | /products/{id} | Détail d'un produit |
| POST | /products | Création d'un produit |
| PUT | /products/{id} | Modification |
| DELETE | /products/{id} | Suppression |

### Inventory Service

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | /inventory/{productId} | Consulter le stock |
| POST | /inventory/{productId} | Initialiser le stock |
| PUT | /inventory/{productId} | Modifier le stock |
| POST | /inventory/{productId}/decrease | Décrémenter le stock |

### Order Service

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | /orders | Liste des commandes |
| GET | /orders/{id} | Détail d'une commande |
| POST | /orders | Créer une commande |
| PATCH | /orders/{id}/status | Modifier le statut |
| DELETE | /orders/{id} | Supprimer une commande |

## 🧪 Tests avec Postman

### Test 1 : création d'un produit

POST http://localhost:8080/products

Body :

```json
{
  "name": "Clavier Logitech",
  "category": "Informatique",
  "price": 49.99
}
```

Résultat attendu :

- HTTP 201 Created.
- Un UUID est généré.
- Le stock est automatiquement initialisé à 0.

### Test 2 : consultation du stock

GET http://localhost:8080/inventory/{productId}

Résultat attendu :

```json
{
  "productId": "550e8400-e29b-41d4-a716-446655440000",
  "name": "Clavier Logitech",
  "category": "Informatique",
  "quantity": 0
}
```

L'UUID présenté est un exemple.

### Test 3 : modification du stock

PUT http://localhost:8080/inventory/{productId}

Body :

```json
{
  "quantity": 10
}
```

Résultat attendu :

Le stock passe de 0 à 10.

### Test 4 : création d'une commande

POST http://localhost:8080/orders

Body :

```json
{
  "productId": "550e8400-e29b