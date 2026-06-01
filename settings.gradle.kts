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
        maven { url = uri("https://oss.sonatype.org/content/repositories/snapshots") }
    }
}

rootProject.name = "Zelium"

// App Module
include(":app")

// Core Modules
include(":core")
include(":core:common")
include(":core:di")
include(":core:theme")
include(":core:ui")
include(":core:utils")

// Data & Domain Layers
include(":data")
include(":data:local")
include(":data:repository")
include(":domain")

// Feature Modules
include(":feature:home")
include(":feature:editor")
include(":feature:voice")
include(":feature:ai")
include(":feature:drawing")
include(":feature:export")
include(":feature:sync")
