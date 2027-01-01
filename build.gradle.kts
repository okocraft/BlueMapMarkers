plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/") {
        content {
            includeGroup("org.geysermc.configurate")
        }
    }
    maven("https://maven.enginehub.org/repo/")
    maven("https://repo.bluecolored.de/releases")
}

paperPlugin {
    paper(libs.paper.api)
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
