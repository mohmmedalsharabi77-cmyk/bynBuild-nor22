# التوثيق الفني ودليل النشر على Google Play — تطبيق نور الهداية (Noor Alhidayah)

## 1. وصف المشروع والهوية
- **الاسم العربي:** نور الهداية
- **الاسم الإنجليزي:** Noor Alhidayah
- **الشعار:** رحلتك المعرفية في القرآن والسنة والسيرة
- **المعرّف الفريد (Application ID):** `com.aistudio.nooralhidayah.kzmptq`
- **طبيعة التطبيق:** موسوعة إسلامية رقمية للقراءة النصية فقط (دون أي صوتيات أو تلاوات أو تحويل نص إلى كلام)، تعمل محلياً بالكامل دون اتصال مع قاعدة بيانات Room وDataStore.

## 2. التقنيات والمكتبات المستخدمة
- **اللغة:** Kotlin
- **الواجهة:** Jetpack Compose + Material Design 3 + دعم كامل للغة العربية واتجاه RTL + الوضع النهاري والليلي ووضع الرقّ (Sepia)
- **الخطوط العربية المدمجة محلياً (`res/font/`):** Amiri، Noto Naskh Arabic، Cairo، Tajawal
- **التنقل:** Jetpack Navigation Compose (`androidx.navigation:navigation-compose:2.8.9`)
- **قاعدة البيانات المحلية:** Room (`androidx.room:room-runtime` + `room-ktx` + KSP)
- **تفضيلات القراءة:** Jetpack DataStore Preferences (`androidx.datastore:datastore-preferences:1.1.7`)
- **التوافق:** `minSdk = 24` (Android 7.0) إلى `targetSdk = 36` (Android 16)

## 3. هيكل المجلدات والملفات
- `app/src/main/java/com/example/MainActivity.kt`: نقطة الدخول، `enableEdgeToEdge()`، شاشة البداية، وشريط التنقل السفلي من 5 أقسام (`الرئيسية`، `القرآن`، `المكتبة`، `البحث`، `حسابي`).
- `app/src/main/java/com/example/ui/theme/`: ملفات الهوية البصرية (`Color.kt`، `Type.kt`، `Theme.kt`).
- `app/src/main/java/com/example/data/model/`: نماذج البيانات (`QuranModels.kt`، `HadithSunnahModels.kt`، `SeerahStoriesModels.kt`، `LibraryAdhkarModels.kt`، `SearchAndUserModels.kt`).
- `app/src/main/java/com/example/data/local/`: جداول Room (`Entities.kt`)، الواجهات (`NoorDaos.kt`)، قاعدة البيانات (`NoorDatabase.kt`)، وتفضيلات القراءة (`ReadingPreferencesManager.kt`).
- `app/src/main/java/com/example/data/content/`: المحتوى العلمي الموثق والمراجع (`QuranSurahsCatalog.kt`، `QuranVerifiedTexts.kt`، `QiraatAndTafsirData.kt`، `HadithAndSunnahData.kt`، `SeerahAndProphetsData.kt`، `CompanionsHistoryAndAdhkarData.kt`، `LibraryJourneysAndCalendarData.kt`).
- `app/src/main/java/com/example/data/repository/NoorRepository.kt`: طبقة المستودع ومحرك البحث الموحد (مع تطبيع الهمزات وتجاهل التشكيل).
- `app/src/main/java/com/example/ui/viewmodel/NoorViewModel.kt`: إدارة الحالة التفاعلية.
- `app/src/main/java/com/example/ui/screens/`: جميع شاشات التطبيق (الصفحة الرئيسية، القرآن والقارئ والتفسير والقراءات العشر، مكتبة الحديث والسنة، السيرة وقصص الأنبياء الـ25 والصحابة والتاريخ، الكتب والأذكار، البحث الموحد، رحلتي مع المعرفة، التقويم الهجري، حسابي وإعداداتي).

## 4. تصميم قاعدة البيانات المحلية (Room)
- `favorites`: المفضلة عبر جميع الأقسام.
- `bookmarks`: العلامات المرجعية للآيات والموضوعات.
- `user_notes`: الملاحظات الشخصية المرتبطة بكل آية أو حديث.
- `reading_history`: سجل القراءة الأخير.
- `book_progress`: حفظ رقم الباب والصفحة ونسبة التقدم لكل كتاب.
- `journey_progress`: تتبع إنجاز محطات «رحلتي مع المعرفة».
- `offline_packs`: حالة حزم المحتوى المحلية دون اتصال.
- `error_reports`: سجل بلاغات الأخطاء العلمية والنصية.

## 5. الأمان والخصوصية وتحليل سياسات Google Play
### أ. المتطلبات العامة:
1. **الأذونات (Permissions):** لا يطلب التطبيق أي أذونات خطرة أو حساسة، ولا يطلب صلاحية التخزين أو الموقع أو الميكروفون أو الكاميرا.
2. **سياسة الخصوصية وأمان البيانات (Data Safety):** لا يجمع التطبيق أو يشارك أي بيانات مستخدم شخصية؛ كافة البيانات (المفضلة، الملاحظات، السجل) محفوظة محلياً فقط، ويمكن للمستخدم مسحها بالكامل من الإعدادات.
3. **الإعلانات والربح:** التطبيق مجاني وخالٍ من أي حزم إعلانات (مثل AdMob) التزاماً بسياسات برنامج Google Play Creator Program وحماية لتجربة قراءة القرآن والحديث.
4. **Target API & App Signing:** يستهدف API 36 ومتوافق مع التوقيع الرقمي لـ Google Play App Signing.
5. **بيانات المتجر:** اسم التطبيق «نور الهداية» (أقل من 30 حرفاً، خالٍ من الرموز التعبيرية أو الكلمات الترويجية)، مع أيقونة تكيفية مخصصة (`ic_launcher`).

### ب. المتطلبات الخاصة بالتطبيقات التعليمية والدينية:
- **أصالة المحتوى الديني:** لا يتم توليد أو اختلاق أي آية أو حديث أو رواية، وعند عدم توفر نص رواية معينة من القراءات العشر محلياً يُعرض تنبيه علمي صريح دون استبدالها بنص حفص.
- **التصنيف العمري والفئة:** الفئة المناسبة هي `Books & Reference` (الكتب والمراجع) أو `Education` (التعليم)، والتصنيف العمري الملائم `Everyone` (أو 18+ إذا نُشر عبر مسار Creator Program المخصص للبالغين).

## 6. تعليمات بناء نسخة الاختبار والإصدار (APK / AAB)
- **نسخة Debug APK:** `./gradlew :app:assembleDebug`
- **اختبارات Robolectric المحلية:** `./gradlew :app:testDebugUnitTest`
- **نسخة Release APK:** `./gradlew :app:assembleRelease` (بعد توفير متغيرات بيئة التوقيع `KEYSTORE_PATH` و`STORE_PASSWORD` و`KEY_PASSWORD`)
- **حزمة النشر Google Play (AAB):** `./gradlew :app:bundleRelease` (بعد توفير مفتاح الرفع الخاص بحساب المطور).
