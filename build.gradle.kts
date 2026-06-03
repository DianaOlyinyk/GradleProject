plugins {
    id("java")
    id("org.example.dto-generator")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

tasks.register("printInfo") {
    group = "info"
    doLast {
        println("Project name: ${project.name}")
        println("Project version: ${project.version}")
        println("Build directory: ${project.buildDir}")
    }
}