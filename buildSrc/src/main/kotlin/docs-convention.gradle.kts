plugins {
    id("kotlinx-knit")
    id("org.jetbrains.dokka")
}

dokka {
    dokkaPublications.html {
        failOnWarning.set(true)
        outputDirectory.set(layout.buildDirectory.dir("dokkaDir"))
    }

    dokkaSourceSets {
        named("main") {
            moduleName.set("Airflux Expression Language")
            includes.from("README.md")
            sourceLink {
                localDirectory.set(file("src/main/kotlin"))
                remoteUrl("https://https://github.com/airflux/airflux-expression-language")
                remoteLineSuffix.set("#L")
            }
        }
    }
}

knit {
    rootDir = project.rootDir // project root dir

    // Custom set of input files to process (default as shown below)
    files = fileTree(project.rootDir) {
        include(
            "**/*.md",
            "**/*.kt"
        )

        exclude(
            "**/build/**",
            "**/.gradle/**"
        )
    }

    defaultLineSeparator = "\n" // line separator used for newly generated files
}
