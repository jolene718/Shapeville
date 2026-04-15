# Shapeville

Shapeville is a Java Swing geometry learning game collection with KS1 and KS2 practice activities plus two bonus challenges. It is a good portfolio-ready coursework project because it combines UI design, game logic, image-based exercises, score persistence, and multi-window navigation in a single desktop application.

## Highlights

- Multi-window Java Swing learning game for geometry practice
- Covers shape identification, angle classification, area calculation, and circle formulas
- Uses bundled local assets so the project runs without external services
- Includes Javadoc documentation prepared for GitHub Pages under `docs/`
- Cleaned for public release with generated files and local state excluded

## Tech Stack

- Java
- Swing / AWT
- Local image assets
- File-based score persistence

## Project Structure

```text
.
├── docs/               # Javadoc site for GitHub Pages
├── images/             # Bonus task prompt and solution images
├── resources/          # Shape and angle assets
├── *.java              # Application source files
├── README.md
└── .gitignore
```

## Run Locally

Compile and run from the project root:

```bash
javac *.java
java ShapevilleHomepage
```

## Public Release Notes

- `.class`, `.DS_Store`, and `player_score.txt` are intentionally excluded from the published project.
- The application now uses classpath-based resource loading for better portability.
- Score and progress updates were cleaned up to avoid duplicate accumulation across windows.

## GitHub Pages

The Javadoc site is ready to publish from the `docs/` directory.

Recommended GitHub Pages settings:

1. Open repository `Settings`.
2. Open `Pages`.
3. Set source to `Deploy from a branch`.
4. Choose branch `main`.
5. Choose folder `/docs`.

After publishing, the documentation homepage will be available from your repository's GitHub Pages URL.
