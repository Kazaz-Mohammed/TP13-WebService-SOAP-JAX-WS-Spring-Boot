# TP13 - WebService SOAP avec JAX-WS et Spring Boot

## 📋 Table des matières

- [Objectif du TP](#objectif-du-tp)
- [Prérequis](#prérequis)
- [Structure du Projet](#structure-du-projet)
- [Étapes d'Implémentation](#étapes-dimplémentation)
  - [Étape 1 : Initialisation du Projet](#étape-1--initialisation-du-projet-spring-boot)
  - [Étape 2 : Ajout des Dépendances Apache CXF](#étape-2--ajout-des-dépendances-apache-cxf-pour-soap)
  - [Étape 3 : Configuration de la Base de Données](#étape-3--configuration-de-la-base-de-données)
  - [Étape 4 : Création de l'Entité Compte](#étape-4--création-de-lentité-compte)
  - [Étape 5 : Création du Repository](#étape-5--création-du-repository-compte)
  - [Étape 6 : Création du Service SOAP](#étape-6--création-du-service-soap)
  - [Étape 7 : Configuration d'Apache CXF](#étape-7--configuration-dapache-cxf)
  - [Étape 8 : Test du Service SOAP avec SoapUI](#étape-8--tester-le-service-soap-avec-soapui)
- [Utilisation](#utilisation)
- [Technologies Utilisées](#technologies-utilisées)

---

## 🎯 Objectif du TP

Ce TP a pour objectif de :

- ✅ Mettre en place un service web SOAP avec Spring Boot et Apache CXF
- ✅ Configurer les dépendances nécessaires pour un projet Spring Boot avec support SOAP
- ✅ Gérer des entités JPA dans un contexte de service web
- ✅ Tester le service SOAP avec SoapUI

---

## 📦 Prérequis

Avant de commencer, assurez-vous d'avoir :

- ☕ **Java 21** (ou version supérieure)
- 🔧 **Maven** pour la gestion des dépendances
- 💡 **IDE** compatible (IntelliJ IDEA, Eclipse, VS Code)
- 📚 Connaissance de base en **Spring Boot** et **services SOAP**
- 🧪 **SoapUI** pour tester le service (optionnel mais recommandé)

---

## 📁 Structure du Projet

```
TP13-WebService-SOAP-JAX-WS-Spring-Boot/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/tp13webservicesoapjaxwsspringboot/
│   │   │       ├── config/
│   │   │       │   └── CxfConfig.java
│   │   │       ├── entities/
│   │   │       │   ├── Compte.java
│   │   │       │   └── TypeCompte.java
│   │   │       ├── repositories/
│   │   │       │   └── CompteRepository.java
│   │   │       ├── ws/
│   │   │       │   └── CompteSoapService.java
│   │   │       └── Tp13WebServiceSoapJaxWsSpringBootApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

---

## 🚀 Étapes d'Implémentation

### Étape 1 : Initialisation du Projet Spring Boot

Créer un nouveau projet Spring Boot en utilisant **Spring Initializr** ou votre IDE. Choisir :

- **Maven** comme système de gestion de projet
- **Java 21** comme langage
- **Dépendances à inclure** :
  - 🌐 **Spring Web** : pour les fonctionnalités REST et le support de serveur web
  - 💾 **Spring Data JPA** : pour la gestion des entités et l'intégration de JPA
  - 🗄️ **H2 Database** : pour une base de données en mémoire utilisée pendant le développement
  - ⚡ **Lombok** : pour simplifier le code en générant automatiquement les getters, setters et autres méthodes
  - 🔄 **Spring Boot DevTools** : pour activer le redémarrage automatique du serveur pendant le développement

---

### Étape 2 : Ajout des Dépendances Apache CXF pour SOAP

Pour intégrer le support de SOAP dans le projet Spring Boot, ajouter les dépendances suivantes dans le fichier `pom.xml` :

```xml
<!-- Apache CXF Core pour le support SOAP -->
<dependency>
    <groupId>org.apache.cxf</groupId>
    <artifactId>cxf-core</artifactId>
    <version>4.0.2</version>
</dependency>

<!-- Apache CXF Starter pour JAX-WS avec Spring Boot -->
<dependency>
    <groupId>org.apache.cxf</groupId>
    <artifactId>cxf-spring-boot-starter-jaxws</artifactId>
    <version>4.0.2</version>
</dependency>
```

#### 📝 Explication des Dépendances

- **`cxf-core`** : Inclut les composants principaux d'Apache CXF nécessaires pour implémenter les services SOAP. Elle fournit les classes et interfaces de base pour la création de services web SOAP et RESTful.

- **`cxf-spring-boot-starter-jaxws`** : Simplifie l'intégration de CXF avec Spring Boot, en ajoutant un support pour JAX-WS (Java API for XML Web Services). Elle permet de définir et publier des services web SOAP dans l'application Spring Boot. La version 4.0.2 est compatible avec Jakarta EE et garantit le support des dernières fonctionnalités SOAP.

> ⚠️ **Remarque** : Ces dépendances sont indispensables pour créer et configurer un service web SOAP avec Apache CXF dans un projet Spring Boot.

---

### Étape 3 : Configuration de la Base de Données

La base de données **H2** est utilisée dans ce projet pour stocker les données de manière temporaire pendant le développement. H2 est une base de données en mémoire légère et intégrée, idéale pour les tests et le développement rapide.

#### Configuration dans `application.properties`

Ajouter les paramètres suivants dans le fichier `src/main/resources/application.properties` :

```properties
spring.application.name=TP13-WebService-SOAP-JAX-WS-Spring-Boot

# Change the server port
server.port=8081

# URL de la base de données H2 en mémoire
spring.datasource.url=jdbc:h2:mem:testdb

# Nom d'utilisateur de la base de données
spring.datasource.username=sa

# Mot de passe de la base de données (vide pour H2)
spring.datasource.password=

# Driver de la base de données H2
spring.datasource.driverClassName=org.h2.Driver

# Configuration de JPA pour la création automatique des tables
spring.jpa.hibernate.ddl-auto=update

# Activer la console H2 pour visualiser les données pendant le développement
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

#### 📝 Explication des Paramètres

| Paramètre | Description |
|-----------|-------------|
| `spring.datasource.url=jdbc:h2:mem:testdb` | Spécifie l'URL de la base de données H2 en mémoire |
| `spring.datasource.username=sa` | Nom d'utilisateur par défaut pour H2 |
| `spring.datasource.password=` | Mot de passe vide pour H2 |
| `spring.jpa.hibernate.ddl-auto=update` | Crée ou met à jour automatiquement les tables en fonction des entités |
| `spring.h2.console.enabled=true` | Active la console H2 pour visualiser les données |
| `server.port=8081` | Configure le port du serveur (8081 pour éviter les conflits avec Jenkins sur 8080) |

#### 🔍 Accès à la Console H2

Pour vérifier les données stockées dans la base H2 :

1. Lancer l'application Spring Boot
2. Dans un navigateur, accéder à : `http://localhost:8081/h2-console`
3. Dans la page de connexion, renseigner :
   - **JDBC URL** : `jdbc:h2:mem:testdb`
   - **User Name** : `sa`
   - **Password** : laisser vide
4. Cliquer sur **Connect** pour accéder aux tables de la base de données

> ⚠️ **Remarque** : La configuration de H2 en mode en mémoire permet de supprimer toutes les données une fois l'application arrêtée, ce qui est pratique pour le développement.

---

### Étape 4 : Création de l'Entité Compte

Définir l'entité `Compte` pour représenter un compte bancaire. Cette classe utilise des annotations JPA pour la persistance et des annotations JAXB pour la sérialisation XML lors de la communication SOAP.

#### Entité `Compte`

```java
package com.example.tp13webservicesoapjaxwsspringboot.entities;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double solde;
    
    @Temporal(TemporalType.DATE)
    private Date dateCreation;
    
    @Enumerated(EnumType.STRING)
    private TypeCompte type;
}
```

#### Entité `TypeCompte` (Enum)

```java
package com.example.tp13webservicesoapjaxwsspringboot.entities;

public enum TypeCompte {
    COURANT,
    EPARGNE
}
```

#### 📝 Explication des Annotations JAXB

- **`@XmlRootElement`** : Indique que la classe `Compte` peut être la racine d'un document XML. Elle est utilisée pour marquer la classe en tant qu'élément racine lors de la sérialisation en XML.

- **`@XmlAccessorType(XmlAccessType.FIELD)`** : Spécifie le niveau d'accès pour la sérialisation XML. En utilisant `XmlAccessType.FIELD`, tous les champs de la classe sont inclus dans la sérialisation XML, même s'ils ne possèdent pas de méthodes getter ou setter publiques.

> 💡 **Remarque** : Les annotations JAXB sont essentielles pour les services web SOAP, car elles permettent de contrôler la façon dont les objets Java sont convertis en XML et inversement.

---

### Étape 5 : Création du Repository Compte

Créer un repository en étendant `JpaRepository` pour fournir des méthodes CRUD sur l'entité `Compte`.

```java
package com.example.tp13webservicesoapjaxwsspringboot.repositories;

import com.example.tp13webservicesoapjaxwsspringboot.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {
}
```

---

### Étape 6 : Création du Service SOAP

Définir un service SOAP pour exposer des méthodes permettant la gestion des comptes bancaires. Ce service permet de récupérer la liste des comptes, d'obtenir un compte par ID, de créer un nouveau compte, et de supprimer un compte existant.

```java
package com.example.tp13webservicesoapjaxwsspringboot.ws;

import com.example.tp13webservicesoapjaxwsspringboot.entities.Compte;
import com.example.tp13webservicesoapjaxwsspringboot.entities.TypeCompte;
import com.example.tp13webservicesoapjaxwsspringboot.repositories.CompteRepository;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
@WebService(serviceName = "BanqueWS")
public class CompteSoapService {
    
    @Autowired
    private CompteRepository compteRepository;
    
    @WebMethod
    public List<Compte> getComptes() {
        return compteRepository.findAll();
    }
    
    @WebMethod
    public Compte getCompteById(@WebParam(name = "id") Long id) {
        return compteRepository.findById(id).orElse(null);
    }
    
    @WebMethod
    public Compte createCompte(@WebParam(name = "solde") double solde,
                               @WebParam(name = "type") TypeCompte type) {
        Compte compte = new Compte(null, solde, new Date(), type);
        return compteRepository.save(compte);
    }
    
    @WebMethod
    public boolean deleteCompte(@WebParam(name = "id") Long id) {
        if (compteRepository.existsById(id)) {
            compteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
```

#### 📝 Explication des Annotations SOAP

| Annotation | Description |
|------------|-------------|
| `@WebService(serviceName = "BanqueWS")` | Indique que la classe représente un service web SOAP. Le paramètre `serviceName` définit le nom du service dans le WSDL. |
| `@Component` | Annotation Spring qui enregistre la classe en tant que bean dans le contexte de l'application. |
| `@WebMethod` | Marque une méthode comme étant accessible via le service web SOAP. |
| `@WebParam(name = "...")` | Permet de renommer les paramètres d'entrée dans le message SOAP. |

#### 🔧 Détails des Méthodes Exposées

- **`getComptes()`** : Retourne la liste de tous les comptes disponibles dans la base de données.
- **`getCompteById(Long id)`** : Retourne un compte spécifique en fonction de son identifiant.
- **`createCompte(double solde, TypeCompte type)`** : Crée un nouveau compte bancaire avec un solde initial et un type de compte (COURANT ou EPARGNE).
- **`deleteCompte(Long id)`** : Supprime un compte en fonction de son identifiant. Retourne `true` si la suppression a réussi, `false` sinon.

---

### Étape 7 : Configuration d'Apache CXF

Pour rendre le service SOAP accessible aux clients, il est nécessaire de configurer un endpoint (point d'accès) pour le service en définissant un bean dans une classe de configuration dédiée.

```java
package com.example.tp13webservicesoapjaxwsspringboot.config;

import com.example.tp13webservicesoapjaxwsspringboot.ws.CompteSoapService;
import lombok.AllArgsConstructor;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class CxfConfig {
    
    private CompteSoapService compteSoapService;
    private Bus bus;
    
    @Bean
    public EndpointImpl endpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, compteSoapService);
        endpoint.publish("/ws");
        return endpoint;
    }
}
```

#### 📝 Explication des Composants

- **`@Configuration`** : Indique à Spring que la classe est une classe de configuration.
- **`@AllArgsConstructor`** : Annotation Lombok qui génère automatiquement un constructeur prenant en paramètre tous les attributs de la classe.
- **`Bus`** : Composant central d'Apache CXF qui gère la configuration et les extensions pour CXF.
- **`EndpointImpl`** : Classe de CXF utilisée pour configurer et publier un endpoint pour le service SOAP.
- **`endpoint.publish("/ws")`** : Publie le service SOAP sur le chemin `/ws`, accessible à l'URL `http://localhost:8081/services/ws`.

> 💡 **Remarque** : La configuration de CXF via un `EndpointImpl` est essentielle pour exposer le service SOAP. Elle fournit un point d'accès stable et structuré pour les clients SOAP.

---

### Étape 8 : Tester le Service SOAP avec SoapUI

SoapUI est un outil populaire pour tester les services web SOAP. Cette étape explique comment récupérer le fichier WSDL du service, puis utiliser SoapUI pour envoyer des requêtes et tester les différentes méthodes exposées.

#### 📄 Récupération du WSDL

Le WSDL (Web Services Description Language) est un document XML qui décrit les services web, les opérations qu'ils exposent, et les paramètres qu'ils attendent. Le WSDL est généré automatiquement par Apache CXF et peut être récupéré depuis l'URL suivante :

**URL du WSDL** : `http://localhost:8081/services/ws?wsdl`

#### 🧪 Configuration de SoapUI pour Tester le Service

1. **Lancer SoapUI** : Ouvrir l'application SoapUI.

2. **Créer un Nouveau Projet SOAP** : Dans SoapUI, sélectionner `File > New SOAP Project` pour créer un nouveau projet.

3. **Saisir le Nom du Projet** : Donner un nom au projet, comme `TestBanqueSOAP`.

4. **Fournir l'URL du WSDL** : Dans le champ `Initial WSDL`, entrer l'URL du WSDL : `http://localhost:8081/services/ws?wsdl`.

5. **Valider la Création du Projet** : Cliquer sur `OK`. SoapUI va automatiquement analyser le WSDL et générer les requêtes SOAP pour chaque méthode exposée par le service.

#### 📸 Captures d'Écran

##### 1. Création d'un Compte (createCompte)

![Création d'un Compte](images/cap1.png)

**Exemple de requête SOAP pour créer un compte :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ws="http://ws.tp13webservicesoapjaxwsspringboot.example.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <ws:createCompte>
         <solde>1000.0</solde>
         <type>COURANT</type>
      </ws:createCompte>
   </soapenv:Body>
</soapenv:Envelope>
```

##### 2. Récupération d'un Compte par ID (getCompteById)

![Récupération d'un Compte par ID](images/cap2.png)

**Exemple de requête SOAP pour récupérer un compte :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ws="http://ws.tp13webservicesoapjaxwsspringboot.example.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <ws:getCompteById>
         <id>1</id>
      </ws:getCompteById>
   </soapenv:Body>
</soapenv:Envelope>
```

##### 3. Récupération de Tous les Comptes (getComptes)

![Récupération de Tous les Comptes](images/cap3.png)

**Exemple de requête SOAP pour récupérer tous les comptes :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ws="http://ws.tp13webservicesoapjaxwsspringboot.example.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <ws:getComptes/>
   </soapenv:Body>
</soapenv:Envelope>
```

##### 4. Suppression d'un Compte (deleteCompte)

![Suppression d'un Compte](images/cap4.png)

**Exemple de requête SOAP pour supprimer un compte :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ws="http://ws.tp13webservicesoapjaxwsspringboot.example.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <ws:deleteCompte>
         <id>1</id>
      </ws:deleteCompte>
   </soapenv:Body>
</soapenv:Envelope>
```

#### 📋 Guide de Test des Méthodes

| Méthode | Paramètres | Description |
|---------|------------|-------------|
| `getComptes` | Aucun | Retourne la liste de tous les comptes |
| `getCompteById` | `id` (Long) | Retourne un compte spécifique par son ID |
| `createCompte` | `solde` (double), `type` (TypeCompte) | Crée un nouveau compte avec un solde et un type |
| `deleteCompte` | `id` (Long) | Supprime un compte par son ID |

#### 💡 Exemples de Requêtes

**Créer un compte COURANT avec un solde de 5000.50 :**
```xml
<ws:createCompte>
   <solde>5000.50</solde>
   <type>COURANT</type>
</ws:createCompte>
```

**Créer un compte EPARGNE avec un solde de 10000.0 :**
```xml
<ws:createCompte>
   <solde>10000.0</solde>
   <type>EPARGNE</type>
</ws:createCompte>
```

---

## 🚀 Utilisation

### Lancer l'Application

1. **Compiler le projet** :
   ```bash
   mvn clean install
   ```

2. **Lancer l'application** :
   ```bash
   mvn spring-boot:run
   ```

3. **Vérifier que le service est accessible** :
   - WSDL : `http://localhost:8081/services/ws?wsdl`
   - Console H2 : `http://localhost:8081/h2-console`

### Endpoints Disponibles

| Endpoint | Description |
|----------|-------------|
| `http://localhost:8081/services/ws` | Point d'accès principal du service SOAP |
| `http://localhost:8081/services/ws?wsdl` | WSDL du service SOAP |
| `http://localhost:8081/h2-console` | Console H2 pour visualiser les données |

---

## 🛠️ Technologies Utilisées

- ☕ **Java 21**
- 🌱 **Spring Boot 4.0.1**
- 🔧 **Apache CXF 4.0.2** (pour les services SOAP)
- 💾 **Spring Data JPA** (pour la persistance)
- 🗄️ **H2 Database** (base de données en mémoire)
- ⚡ **Lombok** (pour simplifier le code)
- 📦 **Maven** (gestion des dépendances)

---

## 📚 Ressources

- [Documentation Spring Boot](https://spring.io/projects/spring-boot)
- [Documentation Apache CXF](https://cxf.apache.org/)
- [Documentation JAX-WS](https://jakarta.ee/specifications/xml-web-services/)
- [Documentation H2 Database](https://www.h2database.com/html/main.html)

---

## 👤 Auteur

Projet réalisé dans le cadre du TP13 - WebService SOAP avec JAX-WS et Spring Boot.

---

## 📝 Licence

Ce projet est à des fins éducatives.

---

**Bon développement ! 🚀**

