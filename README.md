# API Bibliothèque

**`./run.sh`** ou **`mvnw.cmd exec:java -Dexec.mainClass=com.bibliotheque.Main`**

→ **http://localhost:8080/api/**

`GET /livres` · `GET /livres?auteur=` · `GET /livres/{id}` · `POST /livres` · `PUT /livres/{id}` · `DELETE /livres/{id}`

JSON : `titre`, `auteur` requis ; `annee` ou `anneePublication`, `isbn`, `disponible` optionnels.
