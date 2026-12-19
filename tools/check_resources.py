#!/usr/bin/env python3
"""Vérifie que chaque ressource utilisée par le jeu est dans le JAR, à la casse près."""

import re
import sys
import zipfile
from pathlib import Path


def source(path):
    text = Path(path).read_text(encoding="utf-8", errors="replace")
    text = re.sub(r"/\*.*?\*/", "", text, flags=re.S)
    return "\n".join(line.split("//")[0] for line in text.splitlines())


def main():
    root = Path(sys.argv[1])
    jar = Path(sys.argv[2])
    src = root / "src"

    with zipfile.ZipFile(jar) as archive:
        entries = {"/" + name for name in archive.namelist() if not name.endswith("/")}

    expected = set()

    def add(path):
        expected.add(path)

    for java in src.rglob("*.java"):
        code = source(java)
        for path in re.findall(r'getResource\(\s*"(/[^"]+)"\s*\)', code):
            add(path)
        for sound in re.findall(r'playSound\(\s*"([^"]+)"\s*\)', code):
            add(f"/audio/{sound}.wav")
        for name in re.findall(r'new Particule\(\s*"([^"]+)"', code):
            if name == "impact":
                for frame in range(1, 6):
                    add(f"/images/particles/impact{frame}.png")
            else:
                add(f"/images/particles/{name}.png")
        for item in re.findall(r'super\(\s*"(chest|healpack|buff)"', code):
            for frame in range(1, 5):
                add(f"/images/items/{item}_{frame}.png")

    map_code = source(src / "shootergame/jeu/Map.java")
    for weapon in re.findall(r"new\s+(\w+)\(stockage\)", map_code):
        weapon_code = source(src / "shootergame/armes" / f"{weapon}.java")
        name = re.search(r'super\(\s*"([^"]+)"', weapon_code).group(1)
        add(f"/images/armes/{name}Droite.png")
        add(f"/images/armes/{name}Gauche.png")
        if re.search(r"new\s+(Grenade|HealBullet)\s*\(", weapon_code):
            add(f"/images/balles/{name}Bullet.png")
        else:
            add(f"/images/balles/{name}BulletDroite.png")
            add(f"/images/balles/{name}BulletGauche.png")

    skin_code = source(src / "shootergame/menus/Skin.java")
    skins = re.findall(r'"([^"]+)"', re.search(r"names\s*=\s*\{([^}]+)\}", skin_code).group(1))
    for skin in skins:
        add(f"/images/skins/{skin}Skin.png")
        add(f"/images/skins/{skin}Name.png")
        if skin == "No":
            continue
        for suffix in ("Droite", "Gauche", "Droite2", "Gauche2"):
            add(f"/images/personnages/{skin}{suffix}.png")

    stage_code = source(src / "shootergame/menus/Stage.java")
    stages = re.findall(r'"([^"]+)"', re.search(r"names\s*=\s*\{([^}]+)\}", stage_code).group(1))
    for stage in stages:
        for suffix in ("STAGE_BG", "STAGE_FG", "NAME", "_BG", "_FG"):
            add(f"/images/maps/{stage}{suffix}.png")

    for index in range(1, 5):
        add(f"/images/menus/team{index}.png")
        add(f"/images/menus/p{index}.png")
        add(f"/images/personnages/shooterteam{index}.png")
        add(f"/images/boutons/Team{index}1.png")
        add(f"/images/boutons/Team{index}2.png")
        add(f"/images/score/t_{index}.png")

    for frame in range(1, 13):
        add(f"/images/vhs/vhs{frame}.png")
    for count in range(1, 4):
        add(f"/images/vhs/{count}.png")

    for name in (
        "arrow_right", "arrow_right1", "arrow_left", "arrow_left1",
        "arrowright", "arrowright1", "arrowleft", "arrowleft1",
    ):
        add(f"/images/boutons/{name}.png")

    missing = sorted(path for path in expected if path not in entries)
    if missing:
        print("Ressources absentes du JAR (la casse doit être exacte) :", file=sys.stderr)
        for path in missing:
            print(f"  {path}", file=sys.stderr)
        return 1

    print(f"{len(expected)} ressources présentes dans le JAR")
    return 0


if __name__ == "__main__":
    sys.exit(main())
