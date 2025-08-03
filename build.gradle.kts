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
    /* Kotlin */
    implementation(kotlin("stdlib"))

    testImplementation(libs.bundles.kotest)
}
