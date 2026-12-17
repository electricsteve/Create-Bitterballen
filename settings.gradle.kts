pluginManagement {
    repositories {
        fun strictMaven(url: String, alias: String, vararg groups: String) = exclusiveContent {
            forRepository { maven(url) { name = alias } }
            filter { groups.forEach(::includeGroup) }
        }
        mavenLocal()
        gradlePluginPortal()
        strictMaven("https://maven.neoforged.net/releases", "Neoforged", "net.neoforged")
    }
}

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        fun strictMaven(url: String, alias: String, vararg groups: String) = exclusiveContent {
            forRepository { maven(url) { name = alias } }
            filter { groups.forEach(::includeGroup) }
        }
        mavenLocal()
        strictMaven(
            "https://maven.createmod.net",
            "Create",
            "com.simibubi.create",
            "net.createmod.ponder",
            "dev.engine-room.flywheel"
        ) // Create, Ponder, Flywheel
        strictMaven("https://maven.blamejared.com/", "Blamejared", "mezz.jei", "net.mezzdev.config") // JEI
        strictMaven("https://maven.ithundxr.dev/snapshots", "IThundxr", "com.tterrag.registrate") // Registrate
        strictMaven("https://www.cursemaven.com/", "CurseForge", "curse.maven")
        strictMaven("https://api.modrinth.com/maven", "Modrinth", "maven.modrinth")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("net.neoforged.moddev.repositories") version "2.0.150"
}

rootProject.name = "Create Bitterballen"