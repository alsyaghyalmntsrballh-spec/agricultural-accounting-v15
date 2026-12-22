from pathlib import Path
import json
root = Path(__file__).resolve().parents[1]
main = (root / "index.html").read_bytes()
web = (root / "www" / "index.html").read_bytes()
if main != web:
    raise SystemExit("index.html and www/index.html are not identical")
pkg = json.loads((root / "package.json").read_text())
for required in ["@capacitor/android", "@capacitor/app", "@capgo/capacitor-printer"]:
    if required not in pkg["dependencies"]:
        raise SystemExit(f"Missing dependency: {required}")
if not (root / ".github" / "workflows" / "android-build.yml").exists():
    raise SystemExit("Missing Android build workflow")
if not (root / "scripts" / "prepare-android.py").exists():
    raise SystemExit("Missing Android preparation script")
print("Package structure checks passed")
