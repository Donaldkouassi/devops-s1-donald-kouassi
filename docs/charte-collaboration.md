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
