# ASTRA AI – Android Foundation 0.1.0

هذه هي النسخة التأسيسية للمشروع. تحتوي حالياً على:
- واجهة رئيسية مستقبلية.
- بطاقات الأدوات الست.
- تنقل تجريبي بين الرئيسية وصفحات الأدوات.
- إعداد GitHub Actions لبناء APK تلقائياً.

## البناء من Termux

ملاحظة: بناء Android محلياً داخل Termux قد يتطلب إعداد Android SDK وBuild Tools يدوياً، وقد يواجه قيود توافق. لذلك أعددنا GitHub Actions ليقوم بالبناء على خادم Ubuntu، بينما تستخدم Termux لتحرير المشروع ورفعه.

### 1) تثبيت الأدوات
```bash
pkg update && pkg upgrade -y
pkg install git unzip nano -y
```

### 2) فك ضغط المشروع
```bash
unzip ASTRA_AI_Starter.zip
cd ASTRA_AI_Starter
```

### 3) إنشاء مستودع GitHub
أنشئ مستودعاً فارغاً باسم ASTRA-AI على GitHub، ثم نفّذ:
```bash
git init
git add .
git commit -m "ASTRA AI foundation 0.1.0"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/ASTRA-AI.git
git push -u origin main
```
استبدل YOUR_USERNAME باسم حسابك.

### 4) تنزيل APK
في GitHub افتح المستودع ثم Actions ثم Build ASTRA AI APK. بعد نجاح العملية افتح نتيجة التشغيل ونزّل Artifact باسم ASTRA-AI-debug.

## الخطوة التالية
سنضيف خدمة Screen Capture باستخدام MediaProjection، ثم OCR، ثم النسخ والتحليل. لا نطلب صلاحيات الشاشة أو الميكروفون قبل تنفيذ الوظيفة التي تحتاجها.
