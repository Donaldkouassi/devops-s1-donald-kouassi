# devops-s1-donald-kouassi

Dépôt de l'activité n°1 du cours DevOps (semaine 1) : Installer une culture DevOps — Git collaboratif.

Ce dépôt contient une mini-charte de collaboration et la trace d'un travail mené sur une branche de fonctionnalité, revu puis fusionné dans `main`.

## Contenu

- `README.md` : présentation du projet et commandes de démarrage
- `docs/charte-collaboration.md` : règles de travail en équipe (branches, commits, revue, conflits, Definition of Done)
- `docs/retour-experience.md` : retour d'expérience sur l'activité
- `preuves/` : captures d'écran permettant de vérifier le travail

## Prérequis

- Git 2.x installé (`git --version` pour vérifier)
- Un terminal : Terminal sous macOS ou Linux, Git Bash sous Windows
- Une identité Git configurée (`git config --global user.name` et `user.email`)

## Démarrage

Cloner le dépôt central puis consulter l'historique :

    git clone ~/devops-s1/central/devops-s1-donald-kouassi.git
    cd devops-s1-donald-kouassi
    git log --graph --oneline --all --decorate

Pour contribuer, partir de `main` à jour et créer une branche selon la charte :

    git switch main
    git pull
    git switch -c feature/ma-modification

## Organisation

- Dépôt central (bare) : `~/devops-s1/central/devops-s1-donald-kouassi.git`, point de synchronisation sans répertoire de travail
- Dépôt de travail : `~/devops-s1/dev/devops-s1-donald-kouassi`
- Clone de vérification : `~/devops-s1/verification/devops-s1-donald-kouassi`

## Contributeurs

- Donald KOUASSI — auteur
