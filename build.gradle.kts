import com.android.build.gradle.LibraryPlugin

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.android.library) apply false
}

subprojects {
    plugins.withType<LibraryPlugin> {
        val heavyDummyTask = tasks.register("heavyDummyTask") {
            doLast {
                println("Executing custom task for module: ${project.name}")
                Thread.sleep(5_000)
            }
        }
        tasks.whenTaskAdded {
            if (name == "compileDebugKotlin") {
                dependsOn(heavyDummyTask)
            }
        }
    }
}
