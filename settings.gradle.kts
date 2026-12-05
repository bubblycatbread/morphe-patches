rootProject.name = "morphe-patches"

pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/MorpheApp/registry")
            credentials {
                username = providers.gradleProperty("gpr.user").orNull ?: System.getenv("GITHUB_ACTOR")
                password = providers.gradleProperty("gpr.key").orNull ?: System.getenv("GITHUB_TOKEN")
            }
        }
        maven { url = uri("https://jitpack.io") }
    }
}

plugins {
    id("app.morphe.patches") version "2.1.2"
}

configure<app.morphe.patches.gradle.SettingsExtension> {
    about {
        name = "Bubbles' Patches"
        description = "Patches for apps I like"
        source = "https://github.com/bubblycatbread/morphe-patches.git"
        author = "bubblycatbread"
        contact = "na"
        website = "https://github.com/bubblycatbread"
        license = "GPLv3"
    }
    extensions {
        proguardFiles(rootProject.projectDir.resolve("extensions/proguard-rules.pro").toPath())
    }
}
    extensions {
        proguardFiles(rootProject.projectDir.resolve("extensions/proguard-rules.pro").toString())
    }
}
