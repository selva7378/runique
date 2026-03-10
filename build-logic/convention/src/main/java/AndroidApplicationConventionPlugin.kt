import com.android.build.api.dsl.ApplicationExtension
import com.selvaganesh7378.convention.ExtensionType
import com.selvaganesh7378.convention.configureBuildTypes
import com.selvaganesh7378.convention.configureKotlinAndroid
import com.selvaganesh7378.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidApplicationConventionPlugin: Plugin<Project> {
    override fun apply(target: Project) {
        target.run {
            pluginManager.run {
                apply("com.android.application")
            }

            extensions.configure<ApplicationExtension> {
                defaultConfig {
                    applicationId = libs.findVersion("projectApplicationId").get().toString()
                    targetSdk = libs.findVersion("projectTargetSdkVersion").get().toString().toInt()
                    versionCode = libs.findVersion("projectVersionCode").get().toString().toInt()
                    versionName = libs.findVersion("projectVersionName").get().toString()
                }

                configureKotlinAndroid(this)
                configureBuildTypes(commonExtension = this, extensionType = ExtensionType.APPLICATION)

            }
        }
    }
}