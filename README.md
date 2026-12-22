# 🎯 Devine le nombre

Jeu en console, écrit en Java, dans lequel le joueur doit deviner un nombre secret
compris entre **1 et 100** grâce à des **indices mathématiques**.

---

## 📌 Contexte du projet

Ce projet a été réalisé dans le cadre du TP *« Utiliser GitHub pour gérer et suivre un
projet informatique »* (CN3, 2026). L'objectif du TP est d'utiliser **Git** et **GitHub**
pour sauvegarder, organiser et suivre l'évolution d'un projet tout au long de son
développement, à l'aide de commits réguliers.

Le projet choisi est un jeu de devinette : le programme choisit un nombre au hasard et
aide le joueur à le trouver en lui donnant des indices (pair/impair, multiple de…,
divisible par…, nombre premier…).

## 🎯 Objectifs

- Mettre en pratique la gestion de versions avec Git et GitHub (dépôt, commits, push).
- Développer un programme Java fonctionnel, organisé en plusieurs classes.
- Utiliser des notions d'arithmétique (divisibilité, nombres premiers, carrés parfaits,
  diviseurs) pour générer des indices.
- Gérer correctement les saisies de l'utilisateur (erreurs, valeurs hors limites).

## ✅ Fonctionnalités réalisées

- **Tirage aléatoire** d'un nombre secret entre 1 et 100.
- **Trois niveaux de difficulté** qui limitent le nombre de tentatives :
  | Niveau    | Tentatives | Bonus de score |
  |-----------|-----------:|---------------:|
  | Facile    | 15         | ×1             |
  | Normal    | 10         | ×2             |
  | Difficile | 6          | ×3             |
- **Indice « plus grand / plus petit »** après chaque proposition.
- **Un nouvel indice mathématique** au début de la partie puis après chaque erreur :
  - le nombre est pair ou impair ;
  - il est (ou non) divisible par 3, multiple de 4, multiple de 5, divisible par 7 ;
  - c'est (ou non) un nombre premier ;
  - c'est (ou non) un carré parfait ;
  - son nombre de diviseurs ;
  - la somme de ses chiffres puis son chiffre des unités (les indices les plus
    révélateurs sont gardés pour la fin).
- **Calcul du score** : plus le nombre est trouvé rapidement, plus le score est élevé,
  avec un bonus selon le niveau.
- **Saisies sécurisées** : le jeu redemande la valeur si le joueur tape autre chose qu'un
  nombre ou un nombre hors de l'intervalle.
- **Rejouer** autant de fois que l'on veut, avec **meilleur score** et nombre de parties
  gagnées.

## 🛠️ Technologies utilisées

- **Langage :** Java (JDK 17 ou plus récent ; testé avec Java 21)
- **Bibliothèques :** uniquement la bibliothèque standard (`java.util.Scanner`,
  `java.util.Random`, `java.util.Collections`)
- **Gestion de versions :** Git et GitHub
- **Environnement :** n'importe quel IDE Java (IntelliJ IDEA, Eclipse, VS Code) ou un
  simple terminal

## 📁 Organisation des fichiers

```
JeuDevineNombre/
├── src/
│   ├── Main.java        → point d'entrée : menu, niveaux, rejouer, meilleur score
│   ├── Jeu.java         → déroulement d'une partie et calcul du score
│   ├── Indices.java     → génération des indices mathématiques
│   ├── Difficulte.java  → niveaux de difficulté (énumération)
│   └── Saisie.java      → lecture sécurisée des saisies du joueur
├── .gitignore
└── README.md
```

## ▶️ Lancer le jeu

Depuis le dossier du projet, dans un terminal :

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Ou, dans un IDE : ouvrir le dossier, marquer `src` comme dossier source et exécuter
`Main.java`.

## 💡 Exemple de partie

```
Niveau Normal : tu as 10 tentatives.
J'ai choisi un nombre entre 1 et 100. À toi de le deviner !
Premier indice : Le nombre est PAIR.
Tentative 1/10 - ta proposition : 50
Raté, c'est plus grand.
Nouvel indice : Le nombre est divisible par 7.
Tentative 2/10 - ta proposition : 70
Raté, c'est plus grand.
Nouvel indice : Le nombre n'est PAS un carré parfait.
Tentative 3/10 - ta proposition : 84
Bravo ! Tu as trouvé 84 en 3 tentative(s).
Score : 340 points.
```

## 🕓 Étapes du développement (historique des commits)

1. Initialisation du projet : structure, `Main` et README de base
2. Classe `Jeu` : tirage aléatoire du nombre et propositions du joueur
3. Système d'indices : pair/impair, multiples, diviseurs, nombre premier…
4. Niveaux de difficulté, nombre de tentatives limité et score
5. Validation des saisies, option rejouer et meilleur score
6. Rédaction complète du README

Une capture d'écran de l'historique des commits est disponible dans
[`docs/historique-commits.png`](docs/historique-commits.png).
