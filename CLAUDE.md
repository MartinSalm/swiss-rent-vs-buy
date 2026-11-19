Projet
@README.md

Parle en anglais
Pas de commentaire inutile dans le code, seulement lorsque très conmplexe
Git
Commit et push autorisés sans demander, à la fin de chaque étape terminée et vérifiée (build + tests OK).
Jamais de commit ni de push direct sur main. Pour chaque nouvelle série de changements : créer une branche dédiée (sauf si je suis déjà sur une branche que j'ai créée), push, puis ouvrir une PR vers main avec `gh pr create` (description courte : quoi + pourquoi). Ne jamais merger la PR : je la relis et la merge moi-même sur GitHub.
Commits petits et logiques (un sujet par commit), message au format Conventional Commits (feat:, fix:, docs:, chore:, test:, ci:, refactor:).
Ne jamais commit de secrets, d'artefacts de build ou de travail cassé. Jamais de force push, de réécriture d'historique ni de commit antidaté.
Aucune attribution Claude : pas de trailer "Co-Authored-By", pas de mention "Generated with Claude Code" dans les commits ou PR. L'utilisateur est le seul auteur.
Pas de prose. Pas de "now i will.." ou "I have completed"
Pas de suggestions hors scope.

Apprentissage (DevOps)
Le but du projet est d'apprendre le DevOps. Expliquer le "pourquoi" des étapes importantes (build, git, CI/CD, Docker, déploiement, monitoring).
Après chaque étape significative, mettre à jour docs/learning/ en local uniquement, dossier ignoré par git (un fichier par étape) : ce qui a été fait, pourquoi, commandes clés, points de vigilance.
Signaler explicitement les pièges et les bonnes pratiques DevOps rencontrés.

Skills
Utiliser les skills superpowers dès qu'ils s'appliquent à la tache.
Les règles de ce fichier priment sur les skills

Recherche
Tu es autorisé à chercher sur le PC

Code
Clean code, solid principe, solution la plus simple. Pas d'over engineering.
Lire le fichier avant de le modifier.
Toujours mettre des accolades (if/else/for), meme pour une seule ligne.
Ne pas inventer de chemins, noms de fonctions ou endpoints.
Nommage explicite des viarables, jamais de noms génériques comme "result".
Si la cause d'un bug est incertaine : le dire. Ne pas deviner ou inventer des fallbacks