plugins {
    id("kotlin-library-convention")
    id("kover-merge-convention")
    id("licenses-convention")
}

repositories {
    mavenCentral()
}

version = "0.0.1"
group = "io.github.airflux"

dependencies {
    implementation(project(":grammar"))

    /* Kotlin */
    implementation(kotlin("stdlib"))

    implementation(libs.antlr4)

    testImplementation(libs.bundles.kotest)
}
