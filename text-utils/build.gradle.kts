plugins {
    kotlin("jvm")
    `java-library`
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

tasks.register<Jar>("createJar") {
    archiveBaseName.set("text-utils")
    archiveVersion.set("1.0")

    from(project.the<SourceSetContainer>()["main"].output)
}

dependencies {
    testImplementation(libs.junit)
}