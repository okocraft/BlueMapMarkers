plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
    maven("https://maven.enginehub.org/repo/")
    maven("https://repo.bluecolored.de/releases")
}

paperPlugin {
    paper(libs.paper.api)
    paperDescriptor()
    jarName = "BlueMapMarkers-${project.version}"
}

tests {
    junit(libs.junit.bom)
    mockito(libs.mockito)
}

dependencies {
    compileOnly(libs.bluemap)
    compileOnly(libs.worldguard) {
        // WorldGuard strictly constrains Guava/Gson to older versions than Paper API requires
        exclude(group = "com.google.guava", module = "guava")
        exclude(group = "com.google.code.gson", module = "gson")
    }
    compileOnly(libs.configurate.yaml)

    testImplementation(libs.junit.jupiter)
    testImplementation(libs.configurate.yaml)
    testImplementation(libs.bluemap)
    testImplementation(libs.worldguard) {
        // Keep the test runtime aligned with the production dependency constraints.
        exclude(group = "com.google.guava", module = "guava")
        exclude(group = "com.google.code.gson", module = "gson")
    }
}

tasks.processResources {
    // The loader downloads the same Configurate version that the plugin is compiled against.
    val configurateVersion = libs.versions.configurate.get()
    inputs.property("configurateVersion", configurateVersion)
    filesMatching("configurate-yaml-version.txt") {
        expand("version" to configurateVersion)
    }
}
