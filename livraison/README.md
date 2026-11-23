# Jeu de Stratégie au Tour par Tour (L3 Informatique - SINFL5A1)

**Auteurs :** Gaëtan PAWLUS, Paul ALATERRE, Israël KAKANOU

---

## 1. Structure du dossier `livraison/`

- `dist/JeuStrategieL3.jar` : Archive exécutable (`.jar`) de l'application.
- `src/` : Code source Java complet et commenté du projet.
- `doc/` : Documentation Javadoc générée (ouvrir `doc/index.html` dans un navigateur web).
- `rapport/` : Rapport PDF du projet expliquant l'architecture et les patrons de conception utilisés.
- `diagrammes/` : Diagrammes de classes UML (globaux et par Design Pattern) au format Mermaid (`.md`).

---

## 2. Comment lancer le jeu

### Option A — Exécuter directement l'archive `.jar` (Recommandé)

Depuis ce dossier `livraison/`, exécutez dans un terminal (Java 21+) :

```bash
java -jar dist/JeuStrategieL3.jar
```

### Option B — Compiler, lancer, tester et générer avec Apache Ant

Depuis le dossier du projet NetBeans `../JeuStrategieL3/` (où se trouve `build.xml`) :

- **Lancer l'application :**
  ```bash
  ant run
  ```
- **Générer l'exécutable `.jar` (`dist/JeuStrategieL3.jar`) :**
  ```bash
  ant jar
  ```
- **Générer la Javadoc (`dist/javadoc/index.html`) :**
  ```bash
  ant javadoc
  ```
- **Exécuter les tests unitaires (avec Mocks et assertions `-ea`) :**
  ```bash
  ant test
  ```
- **Tout compiler, tester, générer le `.jar` et la Javadoc :**
  ```bash
  ant
  ```

---

## 3. Comment consulter la Javadoc

Ouvrez simplement le fichier **`doc/index.html`** dans n'importe quel navigateur web (Firefox, Chrome, Edge, etc.).

---

## 4. Comment lire les diagrammes de classes (Mermaid `.md`)

Les fichiers de diagrammes présents dans le dossier des diagrammes sont écrits avec la syntaxe **Mermaid** (` ```mermaid ... ``` `) à l'intérieur de fichiers Markdown (`.md`). Pour les visualiser sous forme graphique :

1. **Dans VS Code / VSCodium** : Ouvrez le fichier `.md` et appuyez sur `Ctrl+Shift+V` (Aperçu Markdown). Si l'extension _Markdown Preview Mermaid Support_ est installée, le diagramme s'affiche directement.
2. **Dans IntelliJ IDEA / NetBeans / GitLab / GitHub** : Ouvrez simplement le fichier `.md`, le rendu Mermaid est pris en charge nativement dans l'aperçu Markdown.
3. **En ligne (sans installation)** : Copiez le contenu situé entre les balises ` ```mermaid ` et ` ``` ` et collez-le sur **[https://mermaid.live](https://mermaid.live)**.
