# Charte de collaboration

Cette charte fixe les règles communes pour travailler à plusieurs sur ce dépôt. Elle vise un historique lisible, des changements faciles à relire et une branche `main` toujours stable.

## 1. Convention de nommage des branches

- `main` : branche principale, toujours stable et livrable. Personne ne travaille directement dessus.
- Toute modification passe par une branche courte, créée depuis `main` à jour.
- Format : `type/description-courte`, en minuscules, mots séparés par des tirets, sans accents ni espaces.

| Préfixe | Usage | Exemple |
|---|---|---|
| `feature/` | Nouvelle fonctionnalité ou nouveau contenu | `feature/charte-collaboration` |
| `fix/` | Correction d'une erreur | `fix/lien-readme` |
| `docs/` | Documentation seule | `docs/guide-installation` |
| `chore/` | Maintenance (configuration, nettoyage) | `chore/gitignore` |

- Une branche = un sujet. Elle est supprimée après fusion.

## 2. Règles de commits

- **Atomique** : un commit = une intention. On ne mélange pas une correction et une nouvelle fonctionnalité dans le même commit.
- **Message explicite** : verbe à l'infinitif + objet, 72 caractères maximum sur la première ligne.
  - Bon : `Ajouter les regles de revue a la charte`
  - À éviter : `modif`, `update`, `wip`, `test2`
- Si besoin, une ligne vide puis un paragraphe qui explique le *pourquoi* du changement.
- Vérifier ce qui part avant de valider : `git status` puis `git diff --cached`.
- Aucun secret (mot de passe, token, clé) ni fichier inutile dans un commit.

## 3. Critères de revue

Toute branche est relue par au moins une autre personne avant fusion. Le relecteur part du diff (`git diff main..nom-de-la-branche`) et vérifie :

- [ ] Le changement correspond à l'objectif annoncé, sans modification hors sujet.
- [ ] Les commits sont atomiques et leurs messages sont clairs.
- [ ] Le contenu est compréhensible par une personne qui découvre le projet.
- [ ] La documentation (README, charte) est à jour si le changement l'impose.
- [ ] Aucun secret, aucune donnée personnelle, aucun fichier inutile.

Les remarques portent sur le travail, pas sur la personne. L'auteur répond à chacune avant la fusion.

## 4. Traitement des conflits

1. Avant de pousser, mettre sa branche à jour : `git switch main && git pull`, puis revenir sur sa branche et intégrer `main` (`git merge main`).
2. En cas de conflit, ouvrir les fichiers signalés par `git status` et repérer les marqueurs `<<<<<<<`, `=======`, `>>>>>>>`.
3. Garder la version correcte (ou combiner les deux), supprimer les marqueurs, puis `git add` et terminer la fusion.
4. Si le choix n'est pas évident, contacter l'auteur de l'autre modification avant de trancher : on ne supprime jamais le travail d'un autre sans échange.
5. Ne jamais utiliser `git push --force` sur `main`.
6. Prévenir les conflits : branches courtes, fusions fréquentes, un sujet par branche.

## 5. Definition of Done

Un changement est terminé lorsque :

- [ ] Il est réalisé sur une branche dédiée, nommée selon la convention.
- [ ] Ses commits sont atomiques avec des messages explicites.
- [ ] Les vérifications et tests applicables ont été effectués avant la fusion.
- [ ] Il a été relu et validé par au moins une personne.
- [ ] Il est fusionné dans `main` (fusion `--no-ff`) et `main` est publiée sur le dépôt central.
- [ ] Un clone neuf du dépôt central restitue les fichiers et l'historique.
- [ ] Aucune information sensible n'est exposée.
