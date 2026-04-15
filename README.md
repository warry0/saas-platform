# saas-platform

Service de gestion des tenants pour une plateforme SaaS B2B multi-tenant — gestion des comptes, abonnements et cycle de vie.

## Stack

- **Java 17** + **Spring Boot 3.2** + **Spring Cloud**
- **Spring Security** — sécurisation des endpoints
- **OpenFeign** + **Resilience4j** — communication inter-services avec circuit breaker
- **PostgreSQL** — persistance multi-tenant
- **Kubernetes** (déploiement)

## Modèle de données

Chaque `Tenant` représente une entreprise cliente avec :
- Un `slug` unique (identifiant URL)
- Un `Plan` (FREE → STARTER → PRO → ENTERPRISE)
- Un `TenantStatus` (TRIAL → ACTIVE → SUSPENDED → CANCELLED)
- Une période de trial de 14 jours

## API

```
POST   /api/v1/tenants/register       → Inscription (démarre le trial)
GET    /api/v1/tenants/{slug}         → Détails d'un tenant
PATCH  /api/v1/tenants/{id}/plan      → Mise à niveau du plan
PATCH  /api/v1/tenants/{id}/suspend   → Suspension du compte
```

## Démarrage local

```bash
docker run -d -p 5432:5432 -e POSTGRES_DB=saas_db -e POSTGRES_PASSWORD=postgres postgres:16-alpine
./mvnw spring-boot:run
```
