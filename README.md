# INF461 — Patrons de structuration

**Étudiant :** MEBEGUE II JUNIOR  
**Matricule :** 0000

Ce dépôt contient les sources UML PlantUML et les programmes Java des cinq études de cas présentées dans le devoir, ainsi que deux exemples complémentaires.

## Adapter
- [01 — Publication de documents web](Adapter/01-Exemple-cours/) : contrat commun Document et adaptation d'un moteur PDF.
- [02 — Formes géométriques](Adapter/02-Exemple-formes/) : adaptation d'une ancienne classe Rectangle.
- [03 — Importation CSV](Adapter/03-Exemple-conversion/) : adaptation d'un lecteur CSV historique.
- [Exemple complémentaire — Export PDF](Adapter/) : version courte du patron.

## Composite
- [01 — Composition d'un texte](Composite/01-Exemple-cours-texte/) : paragraphes et sections imbriquées.
- [02 — Arborescence de stockage](Composite/02-Exemple-stockage/) : fichiers et dossiers récursifs.
- [Exemple complémentaire — Bibliothèque numérique](Composite/) : documents et collections.

Chaque étude de cas comprend un fichier diagramme.puml et un src/Main.java. Les diagrammes utilisent les relations UML adaptées : réalisation d'interface, dépendance, délégation et composition avec multiplicités.

## Exécution
Dans chaque dossier src, compiler puis exécuter :

    javac Main.java
    java Main

Les fichiers PlantUML peuvent être ouverts avec l'extension PlantUML de VS Code ou le serveur PlantUML.