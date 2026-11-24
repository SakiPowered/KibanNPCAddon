plugins {
    id("java-library")
    alias(libs.plugins.shadow)
    alias(libs.plugins.paperweight.userdev)
    alias(libs.plugins.lombok)
}

repositories {
    mavenCentral()
    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
    maven {
        name = "sakiReleases"
        url = uri("https://repo.saki.gg/releases")
    }
}

dependencies {
    paperweight.paperDevBundle(libs.versions.paperVersion)
    compileOnly(libs.jetbrains.annotations)

    compileOnly(libs.kiban)
}

paperweight.reobfArtifactConfiguration = io.papermc.paperweight.userdev.ReobfArtifactConfiguration.MOJANG_PRODUCTION

lombok {
    version = libs.versions.lombokVersion
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(21)
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<Javadoc> {
    options.encoding = "UTF-8"
}

tasks.withType<ProcessResources> {
    filteringCharset = "UTF-8"

    // allow plugin.yml to use gradle properties (e.g. ${project.version})
    filesMatching("paper-plugin.yml") {
        expand(Pair("version", project.version))
    }
}

// run shadowJar on normal build
tasks.build {
    dependsOn(tasks.shadowJar)
}