# Parallel Execution Example

## Objective

This project aims to exemplify the use of the `org.gradle.parallel=true` property to enable parallel
execution of Android module compilations, thereby accelerating the overall project build time.

## Module Organization

The project is structured with a single application module (`app`) that depends on twelve library
modules (`module-a` through `module-l`). This multi-module setup is designed to showcase the
benefits of parallel builds.

The dependencies are declared in the `app/build.gradle.kts` file as follows:

```kotlin
dependencies {
    implementation(project(":module-a"))
    implementation(project(":module-b"))
    implementation(project(":module-c"))
    implementation(project(":module-d"))
    implementation(project(":module-e"))
    implementation(project(":module-f"))
    implementation(project(":module-g"))
    implementation(project(":module-h"))
    implementation(project(":module-i"))
    implementation(project(":module-j"))
    implementation(project(":module-k"))
    implementation(project(":module-l"))
    // ... other dependencies
}
```

## Heavy Task Simulation

To simulate a heavy workload that might occur during the compilation of a real-world project, a
custom Gradle task has been added to the root `build.gradle.kts` file. This task introduces a
5-second delay into the build process of each library module.

The following script is used for this purpose:

```kotlin
subprojects {
    plugins.withType<com.android.build.gradle.LibraryPlugin> {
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
```

By enabling parallel execution, you can observe how Gradle builds the independent modules
concurrently, significantly reducing the total build time despite the simulated delay in each
module.

## Verify Time Improvement

To verify the time improvement, follow these steps:

1. Run the app and take note of the build time.
2. Open the `gradle.properties` file and uncomment the following line:

   ```properties
   org.gradle.parallel=true
   ```

3. Run the app again and compare the new build time with the previous one. You should see a
   significant reduction in the build time.
