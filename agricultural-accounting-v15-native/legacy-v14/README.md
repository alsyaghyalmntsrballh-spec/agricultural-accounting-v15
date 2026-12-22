# النظام الزراعي المتكامل الذكي — V14.10.7

مصدر التطبيق المبني باستخدام Capacitor 7. يتضمن ملفات الويب، وحدة بوابة المشتريات، إعدادات بناء Android التلقائي، ومعاينة طباعة داخل التطبيق ثم فتح Android PrintManager لحفظ PDF أو الطباعة.

## البناء على GitHub

1. فك ضغط الحزمة وارفع **محتويات** مجلد `agricultural-accounting-v14-main` إلى جذر مستودع GitHub.
2. افتح Actions وشغّل `Build Agricultural Accounting Android` أو ادفع commit إلى `main`/`master`.
3. نزّل artifact باسم `agricultural-accounting-v14.10.7-android-builds`. يحتوي APK تجريبياً وAAB غير موقّع إذا لم تضف إعدادات التوقيع.
4. لا ترفع AAB غير موقّع إلى Google Play. فعّل توقيع إصدار Release بمفتاحك الخاص قبل النشر.

## البناء محلياً

يتطلب Node.js 22 وJava 21 وAndroid SDK.

```bash
npm install
npx cap add android
npx cap sync android
python3 scripts/prepare-android.py
cd android
./gradlew assembleDebug bundleRelease
```

## إعدادات Android

- Application ID: `com.qahim.amanahaccounting14`
- Version name: `14.10.7`
- Version code: `141005`
- compileSdk / targetSdk: `36`
- Capacitor: `7.4.3`
- الطباعة الأصلية: `@capgo/capacitor-printer` المتوافق مع Capacitor 7.

## توقيع Google Play

يجب أن تنشئ مفتاح Upload Key خاصاً بك وتحفظه بأمان. لا تضع ملف keystore أو كلمات المرور داخل Git. لتوقيع AAB تلقائياً، أضف الأسرار التالية في Settings → Secrets and variables → Actions داخل مستودع GitHub:

- `ANDROID_KEYSTORE_BASE64`: محتوى ملف keystore بعد تحويله إلى Base64.
- `ANDROID_KEYSTORE_PASSWORD`: كلمة مرور ملف keystore.
- `ANDROID_KEY_ALIAS`: اسم المفتاح.
- `ANDROID_KEY_PASSWORD`: كلمة مرور المفتاح.

عند وجود الأسرار الأربعة يوقّع سير العمل AAB تلقائياً؛ بدونها ينتج AAB غير موقّع للتجربة فقط. استخدم Play App Signing عند إنشاء التطبيق في Play Console.

## البيانات والنسخ الاحتياطي

لم تُضمّن بيانات المزرعة أو ملفات JSON الاحتياطية في هذا المستودع. احتُفظ بمفاتيح التخزين الحالية وباسم IndexedDB ومخزن البيانات. لا تمسح بيانات التطبيق عند التحديث، وخذ نسخة احتياطية قبل تثبيت أي إصدار جديد.

## ما يجب اختباره قبل النشر

- تثبيت APK على هاتف Android فعلي واختبار الطباعة من كل تقارير بوابة المشتريات.
- التأكد من ظهور نافذة Android Print / Save as PDF.
- اختبار زر الرجوع في النظام الرئيسي وبوابة المشتريات.
- اختبار النسخ الاحتياطي والاستعادة وتحديث التطبيق فوق نسخة سابقة دون فقد البيانات.
- مراجعة سياسة الخصوصية ونموذج Data safety وتصنيف المحتوى ولقطات المتجر في Play Console.

نجاح GitHub Actions يعني أن ملفات البناء نجحت؛ ولا يعني وحده اجتياز اختبار الجهاز أو موافقة Google Play.

## V14.10.8 readability update

This release improves report and procurement-preview typography and adds two-finger spread/pinch font sizing for both teacher conversation surfaces. The gesture changes message text size only (13–24 px); it does not zoom the page. The selected size is stored locally on the device. Run `npm run validate` before building Android.


## V14.10.14 – فريق الإنقاذ
- يظهر خيار الاتصال وواتساب لفريق الإنقاذ بعد أول رقم سري خاطئ.
- يستمر المستخدم في المحاولة حتى 20 محاولة خاطئة.
- بعد 20 محاولة يظهر رقم طلب استعادة، وتتوقف المحاولات العادية.
- تطبيق توليد الرموز المستقل موجود في `rescue-companion/`.

راجع `CHANGELOG-V14.10.13-RESCUE-RECOVERY.md` وملف `rescue-companion/README.md` قبل البناء.


## V14.10.14 – حد محاولات الاستعادة
- تم تغيير الحد الأقصى للمحاولات الخاطئة من 200 إلى 20.
- يبقى خيار التواصل مع فريق الإنقاذ ظاهرًا من أول محاولة خاطئة، مع السماح بالمحاولة حتى بلوغ الحد.
- عند المحاولة الخاطئة العشرين تتوقف المحاولات العادية وتظهر شاشة استعادة الدخول.
