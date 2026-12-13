# Retour d'expérience — Activité 1 : Git collaboratif

**Difficulté rencontrée.** Ma principale difficulté est venue du clone de vérification. Lors d'un premier essai, je l'ai créé par erreur à l'intérieur de mon dépôt de travail, ce qui plaçait un dépôt Git dans un autre. Ensuite, dans ce clone, le dossier docs était absent, et j'ai d'abord pensé que mon push avait échoué. J'ai aussi constaté qu'en collant plusieurs commandes à la suite, celles placées après git diff restaient bloquées dans l'affichage paginé.

**Méthode de résolution.** J'ai supprimé le clone mal placé et je l'ai recréé dans un dossier séparé. En comparant les branches, j'ai compris que docs manquait simplement parce que la charte était encore sur feature/charte-collaboration, pas encore fusionnée dans main. Pour le diff, j'utilise désormais git --no-pager et je vérifie l'état du dépôt avec git status.

**Pratique DevOps retenue.** Je retiens la chaîne branche → revue → fusion. Ma charte a été relue par un pair, Baye Issa, via une Pull Request sur GitHub. Sa remarque sur les vérifications avant fusion a été intégrée dans un commit dédié avant la fusion. La revue a donc réellement amélioré le document, et l'historique reste traçable pour une autre personne.
