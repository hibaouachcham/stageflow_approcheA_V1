# StageFlow Lite

Application de suivi des offres et candidatures de stage, conforme au besoin fourni. Java 21, Spring Boot 3, Spring Security, Spring Data JPA, Thymeleaf et H2 en mémoire.

## Lancer

Prérequis : JDK 21 et Maven 3.9+.

```bash
mvn spring-boot:run
```

Ouvrir [http://localhost:8080](http://localhost:8080). La base H2 et les comptes fictifs sont initialisés automatiquement au démarrage. La base est recréée à chaque redémarrage. Les mots de passe sont stockés sous forme de hachage BCrypt.

## Comptes de démonstration

Mot de passe commun : `Stage2026!`

| Identifiant | Rôle | Filière / entreprise |
|---|---|---|
| `lea` | Étudiante | Informatique |
| `noah` | Étudiant | Informatique |
| `ines` | Étudiante | Marketing |
| `resp-info` | Responsable | Informatique |
| `resp-marketing` | Responsable | Marketing |
| `tuteur-nova` | Tuteur | NovaTech |
| `tuteur-bleu` | Tuteur | Studio Bleu |

## Tests et couverture

```bash
mvn test
```

Le rapport JaCoCo est produit dans `target/site/jacoco/index.html`. Les tests comprennent les règles métier (accès par rôle, périmètres, transitions, candidature, acceptation, tableau de bord), des tests des vues et routes avec MockMvc, ainsi que des tests de bout en bout sur serveur HTTP réel. La couverture de lignes de `StageService` dépasse 60 % dans la suite incluse ; le pourcentage global inclut également les entités et la configuration.

## Parcours

- Tuteur : crée/modifie des brouillons, soumet les offres à la filière choisie et traite les candidatures reçues.
- Responsable : publie une offre soumise ou la renvoie en brouillon avec motif ; consulte les compteurs et le taux de placement de sa filière.
- Étudiant : recherche des offres publiées de sa filière, candidate, retire une candidature active ou accepte une offre retenue.
- Les transitions de statut sont historisées en base avec l’acteur et l’horodatage.

## Choix d’interprétation

- « Candidatures actives » désigne les statuts soumise, en étude et retenue. Refusée, retirée et acceptée ne consomment plus de place dans la limite de cinq.
- Une acceptation réserve un poste tant que l’offre est publiée ; elle passe à « pourvue » à l’attribution du dernier poste. Les étudiants placés sont dénombrés une seule fois dans le taux, même si plusieurs postes sont proposés sur une offre.
- Le besoin n’indique pas de référentiel de filières. La démonstration fournit Informatique et Marketing ; les tuteurs choisissent parmi ces filières.
- Aucune édition d’offre n’est autorisée après sa soumission. Un refus par le responsable la remet en brouillon et conserve le motif visible au tuteur.
- Les règles d’accès aux objets sont appliquées dans la couche métier pour toutes les requêtes, en complément de l’authentification Spring Security.

## PostgreSQL facultatif

Le profil par défaut utilise H2. Pour PostgreSQL, ajouter le pilote `org.postgresql:postgresql` au projet et définir les propriétés `spring.datasource.url`, `spring.datasource.username`, `spring.datasource.password` ainsi que le dialecte/DDL adaptés à l’environnement. Aucun secret PostgreSQL n’est fourni ni conservé dans le dépôt.
