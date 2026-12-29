plugins {
    id("idea")
    id("java-library")
    id("maven-publish")
    id("net.neoforged.moddev")
    id("me.modmuss50.mod-publish-plugin") version "2.2.1"
}

// Versioning

var devEnv = System.getenv("CI") != "true"
var releaseEnv = System.getenv("RELEASE") == "true"
var modVersion = project.property("mod_version") as String

version = modVersion + (if (devEnv) "-DEV" else (if (!releaseEnv) "-GH" + System.getenv("GITHUB_RUN_NUMBER") else ""))
base.archivesName = "create_bitterballen+${property("minecraft_version")}"

// Dependencies

var localRuntime = configurations.create("localRuntime")
@Suppress("SpellCheckingInspection")
dependencies {
    val minecraftVersion = property("minecraft_version") as String
    val createVersion = property("create_version") as String
    val ponderVersion = property("ponder_version") as String
    val flywheelVersion = property("flywheel_version") as String
    val registrateVersion = property("registrate_version") as String
    val jeiVersion = property("jei_version") as String

    // Create
    implementation("com.simibubi.create:create-${minecraftVersion}:${createVersion}:slim") { isTransitive = false }
    implementation("net.createmod.ponder:ponder-neoforge:${ponderVersion}+mc${minecraftVersion}")
    compileOnly("dev.engine-room.flywheel:flywheel-neoforge-api-${minecraftVersion}:${flywheelVersion}")
    runtimeOnly("dev.engine-room.flywheel:flywheel-neoforge-${minecraftVersion}:${flywheelVersion}")
    implementation("com.tterrag.registrate:Registrate:${registrateVersion}")

    // JEI
    compileOnly("mezz.jei:jei-${minecraftVersion}-neoforge-api:${jeiVersion}")
    runtimeOnly("mezz.jei:jei-${minecraftVersion}-neoforge:${jeiVersion}")

    // Data generation
    implementation("maven.modrinth:R2OftAxM:XTVZDOol") // Farmer's delight
    implementation("maven.modrinth:XxWD5pD3:7Ac6mXbf") // AE2
    implementation("maven.modrinth:Ck4E7v7R:QeYKsstN") // Dep of AE2
    implementation("maven.modrinth:fFEIiSDQ:JuYIXjpy") // supplementaries
    implementation("maven.modrinth:twkfQtEc:QApXKOnl") // moonlight lib
    implementation("maven.modrinth:hGAlcCDJ:fFDOEXAA") // create mechanical extruder
    implementation("maven.modrinth:ProvjTA7:GBSlpwLT") // mechanicals lib (required by create mechanical extruder)

    // Testing mods
    localRuntime("maven.modrinth:nvQzSEkH:j3kLnyzH") // Jade
    localRuntime("maven.modrinth:EsAfCjCV:uAKA6Laj") // Appleskin
    localRuntime("maven.modrinth:2MgfuPip:6gXB1Kcv") // Tag tooltips
    localRuntime("maven.modrinth:T8bvmqVZ:g9Lmjjc5") // Bits 'n' Bobs
    localRuntime("maven.modrinth:RpH8tmT1:dxtZVosY") // Azimuth API (req by BnB)
    localRuntime("maven.modrinth:sHO3MhQx:BOTN7zzN") // Strut Your Stuff (req by BnB)
}

neoForge {
    version = property("neo_version") as String

    validateAccessTransformers = true

    mods {
        register(property("mod_id") as String) {
            sourceSet(sourceSets.main.get())
        }
    }

    runs {
        configureEach {
            systemProperty("forge.logging.markers", "REGISTRIES")
            systemProperty("forge.logging.console.level", "debug")
            logLevel = org.slf4j.event.Level.DEBUG
        }
        register("client") {
            client()
            devLogin = true
            gameDirectory = file("run/client")
        }
        register("server") {
            server()
            gameDirectory = file("run/server")
        }
        register("data") {
            data()
            // For some reason it doesn't create the gameDirectory automatically
            val file = file("run/data")
            file.mkdirs()
            gameDirectory = file
            systemProperty("forge.logging.markers", "REGISTRIES,REGISTRYDUMP")
            programArguments.addAll(
                "--mod", property("mod_id") as String,
                "--all",
                "--output", file("src/generated/resources/").absolutePath,
                "--existing", file("src/main/resources").absolutePath
            )
        }
        register("gameTestServer") {
            type = "gameTestServer"
            systemProperty("neoforge.enabledGameTestNamespaces", property("mod_id") as String)
        }
    }
}

val requiredJava = JavaVersion.VERSION_21

java {
    withSourcesJar()
    targetCompatibility = requiredJava
    sourceCompatibility = requiredJava
    toolchain {
        languageVersion = JavaLanguageVersion.of(requiredJava.majorVersion)
    }
}

sourceSets.main {
    resources {
        srcDir("src/generated/resources")
        // Exclude common development only resources from finalized outputs
        exclude("**/*.bbmodel") // BlockBench project files
        exclude("**/.cache/**") // datagen cache files
    }
}

configurations {
    runtimeClasspath {
        extendsFrom(localRuntime)
    }
}

tasks {
    processResources {
        fun MutableMap<String, String>.register(key: String, property: String? = null) {
            val value: String = project.property(property ?: key) as String
            inputs.property(key, value)
            set(key, value)
        }

        val props = buildMap {
            register("mod_id")
            register("mod_name")
            register("mod_license")
            register("mod_version")
            register("mod_authors")
            register("mod_description")
            register("minecraft_version")
            register("minecraft_version_range")
            register("neo_version")
            register("neo_version_range")
            register("loader_version_range")
            register("create_version_range")
        }

        filesMatching("META-INF/neoforge.mods.toml") { expand(props) }

        val mixinJava = "JAVA_${requiredJava.majorVersion}"
        filesMatching("*.mixins.json") { expand("java" to mixinJava) }
    }

    withType<JavaCompile> {
        options.encoding = "UTF-8"
    }
}

// Publishing maven + mr/cf

val compatibleMCVersions = property("minecraft_version_range").toString().split(",")

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            groupId = "com.pyzpre"
            artifactId = "create-bitterballen"

            from(components["java"])
        }
    }
    repositories {
        maven {
            url = uri("https://maven.electricsteve.dev/" + if (releaseEnv) "releases" else "snapshots")
            credentials {
                username = providers.environmentVariable("MAVEN_USER").orNull
                password = providers.environmentVariable("MAVEN_PASS").orNull
            }
        }
    }
}

publishMods {
    val modName = property("mod_name") as String
    val minecraftVersion = property("minecraft_version") as String
    val discordPing = providers.environmentVariable("DISCORD_PING_ROLE")
    val modVersion = modVersion

    val changelogText: Provider<String> = providers.fileContents(
        layout.projectDirectory.file("CHANGELOG-latest.md")
    ).asText.map { it.trim() }

    file.set(tasks.named<Jar>("jar").flatMap { it.archiveFile })
    changelog.set(changelogText)
    type.set(STABLE)
    modLoaders.add("neoforge")
    displayName.set("$modName ${project.version} ${minecraftVersion}-neoforge")
    version.set("${project.version}+${minecraftVersion}-neoforge")
//    dryRun.set(true)

    curseforge {
        projectId.set("918751")
        projectSlug.set("create-bitterballen") // Required for discord webhook
        accessToken.set(providers.environmentVariable("CURSEFORGE_TOKEN"))
        minecraftVersions.addAll(compatibleMCVersions)
        client.set(true)
        server.set(true)
        requires("create")
    }
    modrinth {
        projectId.set("16DuAG4k")
        accessToken.set(providers.environmentVariable("MODRINTH_TOKEN"))
        minecraftVersions.addAll(compatibleMCVersions)
        environment.set(CLIENT_AND_SERVER)
        requires("LNytGWDc") // Create
    }
    github {
        repository.set("electricsteve/create-bitterballen")
        accessToken.set(providers.environmentVariable("GITHUB_TOKEN"))
        commitish.set(minecraftVersion) // The main branch, should be the same as the Minecraft version
        tagName.set("v${project.version}")
    }
    discord {
        webhookUrl.set(providers.environmentVariable("DISCORD_WEBHOOK"))
        dryRunWebhookUrl.set(providers.environmentVariable("DRYRUN_DISCORD_WEBHOOK"))

        username.set(modName)
        avatarUrl.set("https://raw.githubusercontent.com/electricsteve/Create-Bitterballen/refs/heads/1.21.1/src/main/resources/icon.png")
        content.set(changelog.map { "# $modName $modVersion\n## Changes\n$it\n\n<@&${discordPing.get()}>" })
        // Reorder the platform links
        setPlatforms(
            publishMods.platforms.getByName("modrinth"),
            publishMods.platforms.getByName("curseforge"),
            publishMods.platforms.getByName("github")
        )
    }
}