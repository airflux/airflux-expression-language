plugins {
    id("java-convention")
    antlr
}

repositories {
    mavenCentral()
}

dependencies {
    antlr(libs.antlr4)
}

tasks {
    generateGrammarSource {
        arguments =
            arguments + listOf("-no-visitor", "-listener", "-package", "io.github.airflux.expression.parser.grammar")
    }
}
