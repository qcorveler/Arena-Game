# Arena Game

Shooter 2D à partager sans installer Java. Chaque archive contient son propre runtime.

## Télécharger

Les archives sont produites par l’action GitHub **Packages**, sur la branche `master` ou à la demande. Ouvre l’onglet Actions du dépôt, choisis le dernier passage réussi, puis télécharge l’artefact qui correspond à la machine :

| Machine | Archive |
| --- | --- |
| Mac Apple Silicon | `ArenaGame-macos-aarch64.zip` |
| Windows 64 bits | `ArenaGame-windows-x64.zip` |
| Linux 64 bits | `ArenaGame-linux-x64.zip` |

Décompresse l’archive, puis lance :

- Mac : `ArenaGame.app`
- Windows : `ArenaGame.exe`, dans le dossier décompressé
- Linux : `bin/ArenaGame`, dans le dossier décompressé

Les paquets ne sont pas signés. Sur Mac, au premier lancement : clic droit sur l’application, puis Ouvrir. Windows peut afficher l’avertissement SmartScreen : Informations complémentaires, puis Exécuter quand même.

## Compiler en local

Il faut un JDK 17. Sur ce Mac :

```bash
brew install openjdk@17
./build.sh
```

Le script compile le jeu, vérifie que les images et les sons sont dans le JAR sous le nom exact attendu, puis crée l’application et l’archive dans `dist/`. `jpackage` ne peut fabriquer que le paquet du système sur lequel il tourne. Les paquets Windows et Linux viennent de l’action GitHub.
