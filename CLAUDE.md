Projet
@README.md

Parle en anglais
Pas de prose. Pas de "now i will.." ou "I have completed"
Pas de suggestions hors scope.

Git (règles permanentes)
Jamais de commit ni de push direct sur main. Ne jamais merger une PR : je la relis et la merge moi-même.
Aucune attribution Claude : pas de trailer "Co-Authored-By", pas de mention "Generated with Claude Code" dans les commits ou PR. L'utilisateur est le seul auteur.
Ne jamais commit de secrets, d'artefacts de build ou de travail cassé. Jamais de commit antidaté.
Réécriture d'historique et force push autorisés uniquement sur une branche de feature, avec `git push --force-with-lease`, jamais sur main.
Designs, specs et plans (docs/superpowers/) restent en local, ignorés par git : ne jamais les commit.
Procédure complète (branche, commits, push, PR) : skill `ship-changes`.

Apprentissage (DevOps)
Le but du projet est d'apprendre le DevOps. Expliquer le "pourquoi" des étapes importantes et signaler explicitement les pièges et bonnes pratiques rencontrés.
Notes locales après chaque étape significative : skill `learning-notes`.

Skills
Utiliser les skills superpowers dès qu'ils s'appliquent à la tache.
Les règles de ce fichier priment sur les skills

Recherche
Tu es autorisé à chercher sur le PC

Code
Clean code, solid principe, solution la plus simple. Pas d'over engineering.
Lire le fichier avant de le modifier.
Pas de commentaire inutile dans le code, seulement lorsque très complexe.
Toujours mettre des accolades (if/else/for), meme pour une seule ligne.
Ne pas inventer de chemins, noms de fonctions ou endpoints.
Nommage explicite des variables, jamais de noms génériques comme "result".
Si la cause d'un bug est incertaine : le dire. Ne pas deviner ou inventer des fallbacks
Tests backend en Spock (Groovy), dans src/test/groovy, nommés *Test (ex. CommuneControllerTest). Pas de JUnit Jupiter.
Aucun taux ou seuil métier en dur dans le code : données versionnées en base, avec source officielle.
