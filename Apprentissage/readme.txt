# Projet : Conception et Développement d'une Entité Intelligente dans un Environnement Évolutif « Apprentissage »

## Description
Ce projet a été réalisé dans le cadre d'un projet universitaire à CY Paris Université en Janvier 2025.Il met en œuvre des concepts fondamentaux de l'intelligence artificielle à travers une plateforme interactive simulant deux agents autonomes, Alice et Bob, évoluant dans une grille 2D dynamique. L'objectif est de démontrer l'utilisation de trois algorithmes complémentaires :  

- **A* ** pour la navigation optimale.  
- **MinMax** pour la prise de décision stratégique.  
- **Q-learning** pour l'apprentissage par renforcement.

La plateforme permet de visualiser le fonctionnement des algorithmes en temps réel, d'ajuster leurs paramètres et de comprendre leurs mécanismes via une interface graphique intuitive.

--- 

## Contenu de l'application
L'application est structurée autour des fonctionnalités suivantes :  

- **Interface principale** : Menu permettant de sélectionner les algorithmes à visualiser ou de lancer la simulation complète.  
- **Zone de simulation** : Affichage en temps réel de la grille 2D avec les agents, obstacles, ressources et objectifs.  
- **Panneau de paramètres** : Interface pour ajuster les paramètres des algorithmes (heuristiques pour A*, profondeur de recherche pour MinMax, taux d'apprentissage pour Q-learning).  
- **Tutoriels interactifs** : Guides expliquant les algorithmes et l'utilisation de l'application.  
- **Documentation intégrée** : Explications détaillées des mécanismes des algorithmes et FAQ pour optimiser l'expérience utilisateur.

---

## Fonctionnalités mises en œuvre

## **Navigation optimale (A)* **

- Calcul de chemins optimaux dans une grille 2D en utilisant une heuristique (distance Manhattan).  
- Adaptation dynamique aux changements de l'environnement (apparition/disparition d'obstacles).  
- Visualisation en temps réel des nœuds explorés et du chemin calculé.

---

## **Prise de décision stratégique (MinMax)**

- Construction d’un arbre de décision pour anticiper les actions adverses.  
- Évaluation des choix stratégiques (compétition ou coopération) en fonction de la proximité des ressources et des risques.  
- Visualisation des options évaluées et des réactions des agents.

---

## **Apprentissage par renforcement (Q-learning)**

- Apprentissage progressif des agents via une fonction de récompense/pénalité.  
- Mise à jour des valeurs Q selon la formule :Q(s, a) ← Q(s, a) + α × [r + γ × max Q(s', a') - Q(s, a)].  
- Affichage de l’évolution des valeurs Q pour illustrer l’adaptation des stratégies.

---

## **Interactivité et accessibilité**

- Interface graphique intuitive avec des contrôles pour modifier les paramètres en temps réel.  
- Tutoriels interactifs et documentation intégrée pour guider les utilisateurs.  
- Visualisation dynamique des processus algorithmiques pour une meilleure compréhension.

---

## **Technologies utilisées**

- **Java** : Langage principal pour le développement orienté objet.  
- **JavaFX** : Framework pour la création d’une interface graphique interactive et moderne.  
- **IDE** : Eclipse, IntelliJ IDEA ou équivalent pour le développement et la maintenance.  
- **Markdown** : Utilisé pour rédiger ce fichier README.md.

---

## **Installation**

- Assurez-vous d’avoir Java (JDK 17 ou supérieur) installé.  
- Clonez le dépôt :  git clone <URL-du-dépôt>


Importez le projet dans un IDE (Eclipse, IntelliJ IDEA, etc.).  
Configurez JavaFX :  
Téléchargez JavaFX depuis openjfx.io ou utilisez Maven/Gradle.  
Ajoutez les arguments VM :  --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml




Compilez et exécutez le projet.

---

## **Utilisation**

- Lancez l’application via votre IDE ou en exécutant le fichier principal.  
- Utilisez le menu pour sélectionner un algorithme ou la simulation complète.  
- Ajustez les paramètres via le panneau dédié pour observer leurs impacts.  
- Suivez les tutoriels interactifs pour comprendre les algorithmes.  
- Analysez les visualisations pour voir les processus en action.

---

## **Structure du projet**
├── src/                    # Code source Java
├── lib/                    # Bibliothèques externes (JavaFX, etc.)
├── resources/              # Fichiers de configuration, images, etc.
├── docs/                   # Documentation et tutoriels
└── README.md               # Ce fichier

---

## Contact
**Email** : [contact@projetgl.com](mailto:contact@projetgl.com)  
**Adresse** : 2 avenue Adolphe-Chauvin, 95302 Cergy-Pontoise, France  
**Telephone** : +33 1 34 25 60 00  

---

## Auteurs
Etudiants en **Licence 2 Informatique** :  
- **MOUSSAOUI Imane**  
- **SAMAH Yanis**  
- **HAMITOUCHE Dania** 

Dans le cadre du projet universitaire Conception et Développement d'une Entité Intelligente.

---

© 2025 **Projet Genie Logiciel** - Tous droits reserves.