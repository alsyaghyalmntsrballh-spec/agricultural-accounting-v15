from pathlib import Path
import re, sys
root = Path(__file__).resolve().parents[1]
vars_file = root / "android" / "variables.gradle"
app_gradle = root / "android" / "app" / "build.gradle"
if not vars_file.exists() or not app_gradle.exists():
    raise SystemExit("Android project is not generated. Run: npx cap add android")
text = vars_file.read_text()
for key, value in (("compileSdkVersion", "36"), ("targetSdkVersion", "36")):
    pattern = rf"({key}\s*=\s*)\d+"
    text, count = re.subn(pattern, rf"\g<1>{value}", text, count=1)
    if count == 0:
        raise SystemExit(f"Could not locate {key} in android/variables.gradle")
vars_file.write_text(text)
app = app_gradle.read_text()
app, count = re.subn(r"versionCode\s+\d+", "versionCode 141013", app, count=1)
if count == 0: raise SystemExit("Could not set Android versionCode")
app, count = re.subn(r'versionName\s+"[^"]*"', 'versionName "14.10.13"', app, count=1)
if count == 0: raise SystemExit("Could not set Android versionName")
app_gradle.write_text(app)
print("Configured compileSdk/targetSdk 36 and version 14.10.13")
