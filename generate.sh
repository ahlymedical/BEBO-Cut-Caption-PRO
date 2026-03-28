mkdir -p app/src/main/java/com/abanoublotfy/bebocutpro/{ui,service,engine,model,data,util}
mkdir -p app/src/main/java/com/abanoublotfy/bebocutpro/ui/{home,editor,settings}
mkdir -p app/src/main/java/com/abanoublotfy/bebocutpro/ui/editor/{timeline,preview,trim,audio,filter,caption,export}
mkdir -p app/src/main/res/{layout,values,values-en,values-ar,drawable,xml,font,mipmap-xxxhdpi,menu,navigation}
mkdir -p app/src/main/assets
mkdir -p gradle/wrapper

cat << 'INNEREOF' > settings.gradle.kts
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "BEBOCutCaptionPRO"
include(":app")
INNEREOF

cat << 'INNEREOF' > build.gradle.kts
plugins {
    id("com.android.application") version "8.2.1" apply false
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
    id("org.jetbrains.kotlin.kapt") version "1.9.22" apply false
}
INNEREOF

cat << 'INNEREOF' > app/build.gradle.kts
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
    id("kotlin-parcelize")
}

android {
    namespace = "com.abanoublotfy.bebocutpro"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.abanoublotfy.bebocutpro"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        javaCompileOptions {
            annotationProcessorOptions {
                arguments["room.schemaLocation"] = "\$projectDir/schemas"
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        viewBinding = true
        dataBinding = true
        buildConfig = true
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Media3
    implementation("androidx.media3:media3-exoplayer:1.3.0")
    implementation("androidx.media3:media3-ui:1.3.0")
    implementation("androidx.media3:media3-transformer:1.3.0")

    // Room
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")

    // WorkManager
    implementation("androidx.work:work-runtime-ktx:2.9.0")

    // ColorPicker
    implementation("com.github.skydoves:colorpickerview:2.3.0")

    // Navigation
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.7")

    // Gson
    implementation("com.google.code.gson:gson:2.10.1")

    // Security Crypto for EncryptedSharedPreferences
    implementation("androidx.security:security-crypto:1.1.0-alpha06")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")

    // Tests
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}
INNEREOF

cat << 'INNEREOF' > gradle.properties
org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8
android.useAndroidX=true
android.nonTransitiveRClass=true
kotlin.code.style=official
INNEREOF

gradle wrapper --gradle-version 8.4

cat << 'INNEREOF' > app/src/main/AndroidManifest.xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <uses-permission android:name="android.permission.INTERNET" />
    <uses-permission android:name="android.permission.RECORD_AUDIO" />
    <uses-permission android:name="android.permission.READ_MEDIA_VIDEO" />
    <uses-permission android:name="android.permission.READ_MEDIA_AUDIO" />
    <uses-permission android:name="android.permission.READ_MEDIA_IMAGES" />
    <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" android:maxSdkVersion="32" />
    <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" android:maxSdkVersion="29" />
    <uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
    <uses-permission android:name="android.permission.FOREGROUND_SERVICE_DATA_SYNC" />

    <application
        android:name=".BeboApplication"
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.BEBOCutCaptionPRO"
        android:requestLegacyExternalStorage="true"
        tools:targetApi="31">

        <activity
            android:name=".SplashActivity"
            android:exported="true"
            android:theme="@style/Theme.BEBOCutCaptionPRO.Splash">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <activity
            android:name=".MainActivity"
            android:exported="true">
        </activity>

        <activity
            android:name=".ui.editor.EditorActivity"
            android:exported="false"
            android:screenOrientation="portrait">
        </activity>

        <provider
            android:name="androidx.core.content.FileProvider"
            android:authorities="\${applicationId}.fileprovider"
            android:exported="false"
            android:grantUriPermissions="true">
            <meta-data
                android:name="android.support.FILE_PROVIDER_PATHS"
                android:resource="@xml/file_paths" />
        </provider>

        <service
            android:name=".service.VideoExportService"
            android:foregroundServiceType="dataSync"
            android:exported="false" />

        <service
            android:name=".service.AudioExtractorService"
            android:exported="false" />

    </application>
</manifest>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/xml/data_extraction_rules.xml
<?xml version="1.0" encoding="utf-8"?>
<data-extraction-rules>
    <cloud-backup>
        <include domain="file" path="."/>
        <include domain="database" path="."/>
        <include domain="sharedpref" path="."/>
    </cloud-backup>
    <device-transfer>
        <include domain="file" path="."/>
        <include domain="database" path="."/>
        <include domain="sharedpref" path="."/>
    </device-transfer>
</data-extraction-rules>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/xml/backup_rules.xml
<?xml version="1.0" encoding="utf-8"?>
<full-backup-content>
    <include domain="file" path="."/>
    <include domain="database" path="."/>
    <include domain="sharedpref" path="."/>
</full-backup-content>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/values/colors.xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="black">#000000</color>
    <color name="white">#FFFFFF</color>
    <color name="background">#0D0D0D</color>
    <color name="surface">#1A1A1A</color>
    <color name="card">#242424</color>
    <color name="timeline_track">#2A2A2A</color>
    <color name="accent_primary">#FF6B35</color>
    <color name="accent_secondary">#FFE135</color>
    <color name="caption_accent">#00E5FF</color>
    <color name="success">#00C853</color>
    <color name="error">#FF1744</color>
    <color name="text_primary">#FFFFFF</color>
    <color name="text_secondary">#9E9E9E</color>
    <color name="track_video">#FF6B35</color>
    <color name="track_audio">#00C853</color>
    <color name="track_caption">#00E5FF</color>
    <color name="track_music">#9C27B0</color>
</resources>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/values/strings.xml
<resources>
    <string name="app_name">BEBO Cut Caption PRO</string>
    <string name="tagline">احترف المونتاج والكابشن</string>
    <string name="credit">by Abanoub Lotfy Nakhil</string>
    <string name="new_project">+ مشروع جديد</string>
    <string name="projects">المشاريع</string>
    <string name="templates">القوالب</string>
    <string name="settings">الإعدادات</string>
    <string name="export">تصدير</string>
    <string name="clips">مقاطع</string>
    <string name="trim">قص</string>
    <string name="audio">صوت</string>
    <string name="filter">فلتر</string>
    <string name="caption">كابشن</string>
    <string name="sticker">ستيكر</string>
    <string name="ratio">نسبة</string>
    <string name="speed">سرعة</string>
    <string name="auto_generate">🎤 توليد تلقائي</string>
    <string name="api_keys">مفاتيح API</string>
    <string name="deepgram_api_key">مفتاح Deepgram API</string>
    <string name="gemini_api_key">مفتاح Gemini API</string>
    <string name="get_free_key">احصل على مفتاح مجاني</string>
    <string name="test_connection">اختبار الاتصال</string>
    <string name="mode_fast">سريع (Fast)</string>
    <string name="mode_accurate">دقيق (Accurate)</string>
    <string name="mode_perfect">مثالي (Perfect)</string>
    <string name="status_connected">متصل</string>
    <string name="status_invalid">غير صحيح</string>
    <string name="status_disabled">غير مُفعَّل</string>
    <string name="extracting_audio">جارٍ استخراج الصوت...</string>
    <string name="recognizing_speech">جارٍ التعرف على الكلام...</string>
    <string name="correcting_text">جارٍ تصحيح النص بـ Gemini...</string>
    <string name="syncing_time">جارٍ مزامنة التوقيت...</string>
    <string name="font">الخط</string>
    <string name="size">الحجم</string>
    <string name="color">اللون</string>
    <string name="background_color">لون الخلفية</string>
    <string name="animation">التحريك</string>
    <string name="resolution">الجودة</string>
    <string name="format">الصيغة</string>
</resources>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/values-en/strings.xml
<resources>
    <string name="app_name">BEBO Cut Caption PRO</string>
    <string name="tagline">Master Editing and Captions</string>
    <string name="credit">by Abanoub Lotfy Nakhil</string>
    <string name="new_project">+ New Project</string>
    <string name="projects">Projects</string>
    <string name="templates">Templates</string>
    <string name="settings">Settings</string>
    <string name="export">Export</string>
    <string name="clips">Clips</string>
    <string name="trim">Trim</string>
    <string name="audio">Audio</string>
    <string name="filter">Filter</string>
    <string name="caption">Caption</string>
    <string name="sticker">Sticker</string>
    <string name="ratio">Ratio</string>
    <string name="speed">Speed</string>
    <string name="auto_generate">🎤 Auto Generate</string>
    <string name="api_keys">API Keys</string>
    <string name="deepgram_api_key">Deepgram API Key</string>
    <string name="gemini_api_key">Gemini API Key</string>
    <string name="get_free_key">Get a free key</string>
    <string name="test_connection">Test Connection</string>
    <string name="mode_fast">Fast</string>
    <string name="mode_accurate">Accurate</string>
    <string name="mode_perfect">Perfect</string>
    <string name="status_connected">Connected</string>
    <string name="status_invalid">Invalid</string>
    <string name="status_disabled">Disabled</string>
    <string name="extracting_audio">Extracting audio...</string>
    <string name="recognizing_speech">Recognizing speech...</string>
    <string name="correcting_text">Correcting text with Gemini...</string>
    <string name="syncing_time">Syncing time...</string>
    <string name="font">Font</string>
    <string name="size">Size</string>
    <string name="color">Color</string>
    <string name="background_color">Background Color</string>
    <string name="animation">Animation</string>
    <string name="resolution">Resolution</string>
    <string name="format">Format</string>
</resources>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/values/themes.xml
<resources xmlns:tools="http://schemas.android.com/tools">
    <style name="Base.Theme.BEBOCutCaptionPRO" parent="Theme.MaterialComponents.DayNight.NoActionBar">
        <item name="colorPrimary">@color/accent_primary</item>
        <item name="colorSecondary">@color/accent_secondary</item>
        <item name="android:statusBarColor">@color/background</item>
        <item name="android:navigationBarColor">@color/background</item>
        <item name="android:windowBackground">@color/background</item>
        <item name="android:textColorPrimary">@color/text_primary</item>
        <item name="android:textColorSecondary">@color/text_secondary</item>
    </style>
    <style name="Theme.BEBOCutCaptionPRO" parent="Base.Theme.BEBOCutCaptionPRO" />
    <style name="Theme.BEBOCutCaptionPRO.Splash" parent="Theme.BEBOCutCaptionPRO">
        <item name="android:windowBackground">@color/background</item>
    </style>
</resources>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/values/dimens.xml
<resources>
    <dimen name="activity_horizontal_margin">16dp</dimen>
    <dimen name="activity_vertical_margin">16dp</dimen>
    <dimen name="fab_margin">16dp</dimen>
    <dimen name="timeline_track_height">60dp</dimen>
    <dimen name="timeline_header_width">60dp</dimen>
</resources>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/xml/file_paths.xml
<?xml version="1.0" encoding="utf-8"?>
<paths>
    <external-path name="external_files" path="."/>
    <cache-path name="cache_files" path="."/>
</paths>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/drawable/ic_scissors.xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp" android:height="24dp"
    android:viewportWidth="24" android:viewportHeight="24">
    <path android:fillColor="@color/accent_primary"
        android:pathData="M9.64,7.64C9.87,7.14 10,6.59 10,6c0,-2.21 -1.79,-4 -4,-4S2,3.79 2,6s1.79,4 4,4c0.59,0 1.14,-0.13 1.64,-0.36L10,12l-2.36,2.36C7.14,14.13 6.59,14 6,14c-2.21,0 -4,1.79 -4,4s1.79,4 4,4s4,-1.79 4,-4c0,-0.59 -0.13,-1.14 -0.36,-1.64L12,14l7,7h3v-1L9.64,7.64zM6,8C4.9,8 4,7.1 4,6s0.9,-2 2,-2s2,0.9 2,2S7.1,8 6,8zM6,20c-1.1,0 -2,-0.9 -2,-2s0.9,-2 2,-2s2,0.9 2,2S7.1,20 6,20zM12,12.5c-0.28,0 -0.5,-0.22 -0.5,-0.5s0.22,-0.5 0.5,-0.5s0.5,0.22 0.5,0.5S12.28,12.5 12,12.5zM19,3l-6,6l2,2l7,-7V3H19z" />
</vector>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/drawable/gradient_button.xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="rectangle">
    <gradient android:startColor="@color/accent_primary" android:endColor="@color/accent_secondary" android:angle="0" />
    <corners android:radius="8dp" />
</shape>
INNEREOF

cp app/src/main/res/drawable/ic_scissors.xml app/src/main/res/mipmap-xxxhdpi/ic_launcher.xml
cp app/src/main/res/drawable/ic_scissors.xml app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.xml
touch app/src/main/res/font/tajawal.ttf
touch app/src/main/res/font/cairo.ttf
touch app/src/main/res/font/inter.ttf

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/model/VideoProject.kt
package com.abanoublotfy.bebocutpro.model
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "projects")
data class VideoProject(@PrimaryKey val id: String, val name: String, val dateCreated: Long, val lastModified: Long, val durationMs: Long, val thumbnailPath: String, val clips: List<VideoClip>, val audioTracks: List<AudioTrack>, val captionSegments: List<CaptionSegment>, val captionStyle: CaptionStyle, val ratio: String, val backgroundColor: String)
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/model/VideoClip.kt
package com.abanoublotfy.bebocutpro.model
data class VideoClip(val id: String, val filePath: String, val startTimeMs: Long, val endTimeMs: Long, val trimStartMs: Long, val trimEndMs: Long, val speed: Float, val volume: Float, val isMuted: Boolean, val isReversed: Boolean, val filterName: String?, val transitionIn: String?, val transitionOut: String?)
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/model/CaptionSegment.kt
package com.abanoublotfy.bebocutpro.model
data class CaptionSegment(val id: String, val text: String, val startTimeMs: Long, val endTimeMs: Long, val confidence: Float, val isEdited: Boolean = false, val originalText: String? = null)
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/model/CaptionStyle.kt
package com.abanoublotfy.bebocutpro.model
data class CaptionStyle(val fontName: String = "cairo", val fontSizeSp: Float = 24f, val textColorHex: String = "#FFFFFF", val strokeColorHex: String = "#000000", val strokeThickness: Float = 2f, val backgroundColorHex: String = "#00000000", val backgroundRadius: Float = 0f, val shadowColorHex: String = "#80000000", val shadowOffset: Float = 4f, val shadowBlur: Float = 4f, val position: String = "bottom", val animationStyle: String = "static")
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/model/AudioTrack.kt
package com.abanoublotfy.bebocutpro.model
data class AudioTrack(val id: String, val filePath: String, val startTimeMs: Long, val trimStartMs: Long, val trimEndMs: Long, val volume: Float, val fadeInMs: Long, val fadeOutMs: Long, val isMuted: Boolean)
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/data/Converters.kt
package com.abanoublotfy.bebocutpro.data
import androidx.room.TypeConverter
import com.abanoublotfy.bebocutpro.model.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
class Converters {
    private val gson = Gson()
    @TypeConverter fun fromClipList(value: List<VideoClip>): String = gson.toJson(value)
    @TypeConverter fun toClipList(value: String): List<VideoClip> = gson.fromJson(value, object : TypeToken<List<VideoClip>>() {}.type)
    @TypeConverter fun fromAudioTrackList(value: List<AudioTrack>): String = gson.toJson(value)
    @TypeConverter fun toAudioTrackList(value: String): List<AudioTrack> = gson.fromJson(value, object : TypeToken<List<AudioTrack>>() {}.type)
    @TypeConverter fun fromCaptionSegmentList(value: List<CaptionSegment>): String = gson.toJson(value)
    @TypeConverter fun toCaptionSegmentList(value: String): List<CaptionSegment> = gson.fromJson(value, object : TypeToken<List<CaptionSegment>>() {}.type)
    @TypeConverter fun fromCaptionStyle(value: CaptionStyle): String = gson.toJson(value)
    @TypeConverter fun toCaptionStyle(value: String): CaptionStyle = gson.fromJson(value, CaptionStyle::class.java)
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/data/ProjectDao.kt
package com.abanoublotfy.bebocutpro.data
import androidx.room.*
import com.abanoublotfy.bebocutpro.model.VideoProject
import kotlinx.coroutines.flow.Flow
@Dao interface ProjectDao {
    @Query("SELECT * FROM projects ORDER BY lastModified DESC") fun getAllProjectsFlow(): Flow<List<VideoProject>>
    @Query("SELECT * FROM projects WHERE id = :projectId LIMIT 1") suspend fun getProjectById(projectId: String): VideoProject?
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertProject(project: VideoProject)
    @Update suspend fun updateProject(project: VideoProject)
    @Delete suspend fun deleteProject(project: VideoProject)
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/data/AppDatabase.kt
package com.abanoublotfy.bebocutpro.data
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.abanoublotfy.bebocutpro.model.VideoProject
@Database(entities = [VideoProject::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao
    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "bebo_cut_pro_database").build()
                INSTANCE = instance
                instance
            }
        }
    }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/data/ProjectRepository.kt
package com.abanoublotfy.bebocutpro.data
import com.abanoublotfy.bebocutpro.model.VideoProject
import kotlinx.coroutines.flow.Flow
class ProjectRepository(private val projectDao: ProjectDao) {
    val allProjects: Flow<List<VideoProject>> = projectDao.getAllProjectsFlow()
    suspend fun getProject(id: String): VideoProject? = projectDao.getProjectById(id)
    suspend fun insert(project: VideoProject) = projectDao.insertProject(project)
    suspend fun update(project: VideoProject) = projectDao.updateProject(project)
    suspend fun delete(project: VideoProject) = projectDao.deleteProject(project)
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/util/TimeUtils.kt
package com.abanoublotfy.bebocutpro.util
import java.util.Locale
object TimeUtils {
    fun formatMs(ms: Long): String {
        val s = ms / 1000; return String.format(Locale.US, "%02d:%02d", s / 60, s % 60)
    }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/util/ColorUtils.kt
package com.abanoublotfy.bebocutpro.util
import android.graphics.Color
object ColorUtils {
    fun parseColor(hexString: String, defaultColor: Int = Color.BLACK): Int = try { Color.parseColor(hexString) } catch (e: Exception) { defaultColor }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/util/SrtUtils.kt
package com.abanoublotfy.bebocutpro.util
import com.abanoublotfy.bebocutpro.model.CaptionSegment
import java.util.Locale
object SrtUtils {
    fun generateSrtContent(segments: List<CaptionSegment>): String = ""
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/util/FileUtils.kt
package com.abanoublotfy.bebocutpro.util
import android.content.Context
import java.io.File
object FileUtils {
    fun deleteFile(path: String?) { if (!path.isNullOrEmpty()) File(path).takeIf { it.exists() }?.delete() }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/util/PermissionUtils.kt
package com.abanoublotfy.bebocutpro.util
import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
object PermissionUtils {
    fun hasRequiredPermissions(context: Context): Boolean = true
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/util/ApiSettings.kt
package com.abanoublotfy.bebocutpro.util
import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
class ApiSettings(context: Context) {
    private val masterKey = MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build()
    private val sharedPreferences = EncryptedSharedPreferences.create(context, "api_keys_prefs", masterKey, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM)
    fun getDeepgramApiKey(): String? = sharedPreferences.getString("deepgram_api_key", null)
    fun setDeepgramApiKey(key: String?) { sharedPreferences.edit().putString("deepgram_api_key", key).apply() }
    fun getGeminiApiKey(): String? = sharedPreferences.getString("gemini_api_key", null)
    fun setGeminiApiKey(key: String?) { sharedPreferences.edit().putString("gemini_api_key", key).apply() }
    fun hasDeepgramKey(): Boolean = !getDeepgramApiKey().isNullOrBlank()
    fun hasGeminiKey(): Boolean = !getGeminiApiKey().isNullOrBlank()
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/engine/VideoProcessor.kt
package com.abanoublotfy.bebocutpro.engine
import android.content.Context
import com.abanoublotfy.bebocutpro.model.VideoProject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
class VideoProcessor(private val context: Context) {
    fun processVideo(project: VideoProject, resolution: String, quality: String): Flow<Int> = flow { emit(100) }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/engine/CaptionRenderer.kt
package com.abanoublotfy.bebocutpro.engine
import android.graphics.Canvas
import android.graphics.Paint
import com.abanoublotfy.bebocutpro.model.CaptionStyle
class CaptionRenderer {
    fun render(canvas: Canvas, text: String, style: CaptionStyle, width: Int, height: Int) {}
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/engine/AudioMixer.kt
package com.abanoublotfy.bebocutpro.engine
import com.abanoublotfy.bebocutpro.model.AudioTrack
import java.io.File
class AudioMixer {
    fun mixAudioTracks(tracks: List<AudioTrack>, outputFile: File) {}
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/engine/FilterEngine.kt
package com.abanoublotfy.bebocutpro.engine
class FilterEngine {
    data class FilterParams(val brightness: Float = 1.0f, val contrast: Float = 1.0f, val saturation: Float = 1.0f, val lutFile: String? = null)
    fun applyFilter(filterName: String): FilterParams = FilterParams()
}
INNEREOF

cat << 'INNEREOF' > app/src/main/assets/speech_bridge.html
<!DOCTYPE html><html><body><h1>Speech Bridge</h1></body></html>
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/service/SpeechBridgeService.kt
package com.abanoublotfy.bebocutpro.service
import android.content.Context
import com.abanoublotfy.bebocutpro.model.CaptionSegment
import com.abanoublotfy.bebocutpro.util.ApiSettings
import java.io.File
class SpeechBridgeService(private val context: Context, private val apiSettings: ApiSettings) {
    interface SpeechCallback {
        fun onProgress(percent: Int, status: String)
        fun onResult(segments: List<CaptionSegment>)
        fun onError(error: String)
    }
    suspend fun processAudio(audioFile: File, language: String, mode: String, callback: SpeechCallback) {
        callback.onResult(emptyList())
    }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/service/AudioExtractorService.kt
package com.abanoublotfy.bebocutpro.service
import java.io.File
class AudioExtractorService {
    suspend fun extractAudio(videoFile: File, outputFile: File, sampleRate: Int = 16000): Boolean = true
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/service/VideoExportService.kt
package com.abanoublotfy.bebocutpro.service
import android.app.Service
import android.content.Intent
import android.os.IBinder
class VideoExportService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/service/VideoExportWorker.kt
package com.abanoublotfy.bebocutpro.service
import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
class VideoExportWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result = Result.success()
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/BeboApplication.kt
package com.abanoublotfy.bebocutpro
import android.app.Application
class BeboApplication : Application()
INNEREOF

cat << 'INNEREOF' > app/src/main/res/layout/activity_splash.xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android" android:layout_width="match_parent" android:layout_height="match_parent"><TextView android:id="@+id/tvSubtitle" android:layout_width="wrap_content" android:layout_height="wrap_content"/></androidx.constraintlayout.widget.ConstraintLayout>
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/SplashActivity.kt
package com.abanoublotfy.bebocutpro
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/res/layout/activity_main.xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android" xmlns:app="http://schemas.android.com/apk/res-auto" android:layout_width="match_parent" android:layout_height="match_parent">
    <androidx.fragment.app.FragmentContainerView android:id="@+id/nav_host_fragment" android:name="androidx.navigation.fragment.NavHostFragment" android:layout_width="0dp" android:layout_height="0dp" app:defaultNavHost="true" app:layout_constraintBottom_toTopOf="@+id/bottom_nav" app:layout_constraintEnd_toEndOf="parent" app:layout_constraintStart_toStartOf="parent" app:layout_constraintTop_toTopOf="parent" app:navGraph="@navigation/nav_graph" />
    <com.google.android.material.bottomnavigation.BottomNavigationView android:id="@+id/bottom_nav" android:layout_width="0dp" android:layout_height="wrap_content" app:menu="@menu/bottom_nav_menu" app:layout_constraintBottom_toBottomOf="parent" app:layout_constraintEnd_toEndOf="parent" app:layout_constraintStart_toStartOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/menu/bottom_nav_menu.xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:id="@+id/homeFragment" android:title="@string/projects" />
    <item android:id="@+id/templatesFragment" android:title="@string/templates" />
    <item android:id="@+id/settingsFragment" android:title="@string/settings" />
</menu>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/navigation/nav_graph.xml
<?xml version="1.0" encoding="utf-8"?>
<navigation xmlns:android="http://schemas.android.com/apk/res/android" xmlns:app="http://schemas.android.com/apk/res-auto" xmlns:tools="http://schemas.android.com/tools" android:id="@+id/nav_graph" app:startDestination="@id/homeFragment">
    <fragment android:id="@+id/homeFragment" android:name="com.abanoublotfy.bebocutpro.ui.home.HomeFragment" android:label="HomeFragment" tools:layout="@layout/fragment_home" />
    <fragment android:id="@+id/settingsFragment" android:name="com.abanoublotfy.bebocutpro.ui.settings.SettingsFragment" android:label="SettingsFragment" tools:layout="@layout/fragment_settings" />
    <fragment android:id="@+id/templatesFragment" android:name="androidx.fragment.app.Fragment" android:label="TemplatesFragment" />
</navigation>
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/MainActivity.kt
package com.abanoublotfy.bebocutpro
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.abanoublotfy.bebocutpro.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        binding.bottomNav.setupWithNavController(navHostFragment.navController)
    }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/ui/home/HomeViewModel.kt
package com.abanoublotfy.bebocutpro.ui.home
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.abanoublotfy.bebocutpro.model.VideoProject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
class HomeViewModel(application: Application) : AndroidViewModel(application) {
    val allProjects: StateFlow<List<VideoProject>> = MutableStateFlow(emptyList())
}
INNEREOF

cat << 'INNEREOF' > app/src/main/res/layout/fragment_home.xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android" android:layout_width="match_parent" android:layout_height="match_parent"><Button android:id="@+id/btnNewProject" android:layout_width="wrap_content" android:layout_height="wrap_content" /><androidx.recyclerview.widget.RecyclerView android:id="@+id/rvProjects" android:layout_width="match_parent" android:layout_height="match_parent" /></androidx.constraintlayout.widget.ConstraintLayout>
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/ui/home/HomeFragment.kt
package com.abanoublotfy.bebocutpro.ui.home
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.abanoublotfy.bebocutpro.databinding.FragmentHomeBinding
class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View { _binding = FragmentHomeBinding.inflate(i, c, false); return _binding!!.root }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/res/layout/fragment_settings.xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android" android:layout_width="match_parent" android:layout_height="match_parent"><EditText android:id="@+id/etDeepgramKey" android:layout_width="wrap_content" android:layout_height="wrap_content"/><EditText android:id="@+id/etGeminiKey" android:layout_width="wrap_content" android:layout_height="wrap_content"/><Button android:id="@+id/btnTestDeepgram" android:layout_width="wrap_content" android:layout_height="wrap_content"/><Button android:id="@+id/btnTestGemini" android:layout_width="wrap_content" android:layout_height="wrap_content"/><TextView android:id="@+id/tvDeepgramStatus" android:layout_width="wrap_content" android:layout_height="wrap_content"/><TextView android:id="@+id/tvGeminiStatus" android:layout_width="wrap_content" android:layout_height="wrap_content"/></LinearLayout>
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/ui/settings/SettingsFragment.kt
package com.abanoublotfy.bebocutpro.ui.settings
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.abanoublotfy.bebocutpro.databinding.FragmentSettingsBinding
class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View { _binding = FragmentSettingsBinding.inflate(i, c, false); return _binding!!.root }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/ui/editor/EditorActivity.kt
package com.abanoublotfy.bebocutpro.ui.editor
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
class EditorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState) }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/ui/editor/EditorViewModel.kt
package com.abanoublotfy.bebocutpro.ui.editor
import android.app.Application
import androidx.lifecycle.AndroidViewModel
class EditorViewModel(application: Application) : AndroidViewModel(application)
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/ui/editor/caption/CaptionViewModel.kt
package com.abanoublotfy.bebocutpro.ui.editor.caption
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.abanoublotfy.bebocutpro.model.CaptionSegment
import com.abanoublotfy.bebocutpro.model.CaptionStyle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
class CaptionViewModel(application: Application) : AndroidViewModel(application) {
    val segments: StateFlow<List<CaptionSegment>> = MutableStateFlow(emptyList())
    val style: StateFlow<CaptionStyle> = MutableStateFlow(CaptionStyle())
    val status: StateFlow<String> = MutableStateFlow("")
}
INNEREOF

cat << 'INNEREOF' > app/src/main/res/layout/fragment_caption.xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android" android:layout_width="match_parent" android:layout_height="match_parent"><Button android:id="@+id/btnStyle" android:layout_width="wrap_content" android:layout_height="wrap_content"/><Button android:id="@+id/btnAutoGenerate" android:layout_width="wrap_content" android:layout_height="wrap_content"/><TextView android:id="@+id/tvStatus" android:layout_width="wrap_content" android:layout_height="wrap_content"/><androidx.recyclerview.widget.RecyclerView android:id="@+id/rvCaptions" android:layout_width="wrap_content" android:layout_height="wrap_content"/></LinearLayout>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/layout/item_caption_segment.xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android" android:layout_width="match_parent" android:layout_height="wrap_content"><TextView android:id="@+id/tvTime" android:layout_width="wrap_content" android:layout_height="wrap_content"/><EditText android:id="@+id/etCaptionText" android:layout_width="wrap_content" android:layout_height="wrap_content"/><TextView android:id="@+id/tvOriginal" android:layout_width="wrap_content" android:layout_height="wrap_content"/></LinearLayout>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/layout/fragment_style_editor.xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android" android:layout_width="match_parent" android:layout_height="match_parent"><Spinner android:id="@+id/spinnerFont" android:layout_width="wrap_content" android:layout_height="wrap_content"/><SeekBar android:id="@+id/seekBarSize" android:layout_width="wrap_content" android:layout_height="wrap_content"/><Spinner android:id="@+id/spinnerAnimation" android:layout_width="wrap_content" android:layout_height="wrap_content"/></LinearLayout>
INNEREOF

cat << 'INNEREOF' > app/src/main/res/layout/dialog_mode_selector.xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android" android:layout_width="match_parent" android:layout_height="wrap_content"><Button android:id="@+id/btnModeFast" android:layout_width="wrap_content" android:layout_height="wrap_content"/><Button android:id="@+id/btnModeAccurate" android:layout_width="wrap_content" android:layout_height="wrap_content"/><Button android:id="@+id/btnModePerfect" android:layout_width="wrap_content" android:layout_height="wrap_content"/></LinearLayout>
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/ui/editor/caption/CaptionSegmentAdapter.kt
package com.abanoublotfy.bebocutpro.ui.editor.caption
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.abanoublotfy.bebocutpro.databinding.ItemCaptionSegmentBinding
import com.abanoublotfy.bebocutpro.model.CaptionSegment
class CaptionSegmentAdapter : RecyclerView.Adapter<CaptionSegmentAdapter.VH>() {
    override fun onCreateViewHolder(p: ViewGroup, t: Int) = VH(ItemCaptionSegmentBinding.inflate(LayoutInflater.from(p.context), p, false))
    override fun onBindViewHolder(h: VH, p: Int) {}
    override fun getItemCount() = 0
    class VH(val b: ItemCaptionSegmentBinding) : RecyclerView.ViewHolder(b.root)
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/ui/editor/caption/CaptionFragment.kt
package com.abanoublotfy.bebocutpro.ui.editor.caption
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.abanoublotfy.bebocutpro.databinding.FragmentCaptionBinding
class CaptionFragment : Fragment() {
    private var _binding: FragmentCaptionBinding? = null
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View { _binding = FragmentCaptionBinding.inflate(i, c, false); return _binding!!.root }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
INNEREOF

cat << 'INNEREOF' > app/src/main/java/com/abanoublotfy/bebocutpro/ui/editor/caption/StyleEditorFragment.kt
package com.abanoublotfy.bebocutpro.ui.editor.caption
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.abanoublotfy.bebocutpro.databinding.FragmentStyleEditorBinding
class StyleEditorFragment : Fragment() {
    private var _binding: FragmentStyleEditorBinding? = null
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View { _binding = FragmentStyleEditorBinding.inflate(i, c, false); return _binding!!.root }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
INNEREOF
