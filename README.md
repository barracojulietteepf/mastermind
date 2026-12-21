# Mastermind (Java)

## Contexte
Projet réalisé en binôme (Agathe Plane et Juliette Barraco) dans le cadre du cours de Conception et Programmation Objet de 2e année à l'EPF (2026-2027).
Le développement est suivi avec Git et GitHub : chaque jalon du sujet correspond à un commit.

## Objectifs
- Programmer le jeu Mastermind en Java : l'ordinateur cache 4 pions de couleur, le joueur doit retrouver la combinaison en 10 essais au maximum.
- Séparer le modèle du jeu, l'interface console et l'interface graphique.
- Utiliser Git et GitHub pour travailler à deux et garder l'historique du projet.

## Fonctionnalités réalisées
- Six couleurs : R (rouge), B (bleu), V (vert), J (jaune), O (orange), M (mauve), répétitions autorisées.
- Saisie normalisée et vérifiée (« r b r v » devient RBRV, une saisie invalide ne consomme pas d'essai).
- Tirage aléatoire du secret, ou secret fixe RBRV avec l'argument `--demo`.
- Calcul des bien placés (BP) et mal placés (MP) avec une gestion correcte des doublons.
- Historique complet des essais : chaque ligne garde sa proposition et son résultat.
- Victoire avec 4 bien placés, défaite après 10 essais, révélation du secret en fin de partie.
- Jeu au clavier en console, avec le plateau complet affiché à chaque tour.
- Interface graphique Swing : composer une ligne à la souris, la corriger, la valider et relire les lignes précédentes.
- Classe `Verification` qui teste les jalons 1 à 4.

## Technologies utilisées
- Java (JDK 26)
- Swing pour l'interface graphique
- Apache NetBeans (projet Java with Ant)
- Git et GitHub

## Organisation du code
```
src/mastermind/
  modele/   Combinaison, Resultat, Evaluateur, Essai, Partie, Verification
  console/  MainConsole (jeu au clavier)
  ihm/      MainGraphique, FenetreJeu, LigneGraphique, PionGraphique
```

## Lancer le jeu
- Interface graphique : ouvrir le projet dans NetBeans puis Run (classe principale `mastermind.ihm.MainGraphique`).
- Console : clic droit sur `MainConsole.java` puis Run File (ajouter `--demo` dans les arguments pour le secret RBRV).
