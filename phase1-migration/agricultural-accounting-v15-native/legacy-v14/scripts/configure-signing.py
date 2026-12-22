from pathlib import Path
import os, re
root = Path(__file__).resolve().parents[1]
p = root / "android" / "app" / "build.gradle"
s = p.read_text()
required = ["ANDROID_KEYSTORE_PASSWORD", "ANDROID_KEY_ALIAS", "ANDROID_KEY_PASSWORD"]
missing = [k for k in required if not os.environ.get(k)]
if missing:
    raise SystemExit("Missing signing environment variables: " + ", ".join(missing))
if "signingConfigs" not in s:
    marker = "    buildTypes {"
    config = '''    signingConfigs {
        release {
            storeFile file("upload-key.jks")
            storePassword System.getenv("ANDROID_KEYSTORE_PASSWORD")
            keyAlias System.getenv("ANDROID_KEY_ALIAS")
            keyPassword System.getenv("ANDROID_KEY_PASSWORD")
        }
    }

'''
    if marker not in s:
        raise SystemExit("Could not locate buildTypes block in app/build.gradle")
    s = s.replace(marker, config + marker, 1)
pattern = r"(buildTypes\s*\{\s*release\s*\{)"
s, count = re.subn(pattern, r"\1\n            signingConfig signingConfigs.release", s, count=1)
if count == 0:
    raise SystemExit("Could not locate release build type")
p.write_text(s)
print("Release signing configured from GitHub Actions secrets")
