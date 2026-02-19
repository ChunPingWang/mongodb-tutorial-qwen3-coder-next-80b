plugins {
    id("org.springframework.boot") version "3.4.1" apply false
    id("io.spring.dependency-management") version "1.1.7" apply false
}

subprojects {
    plugins.apply("org.springframework.boot")
    plugins.apply("io.spring.dependency-management")
    plugins.apply("java")

    configure<JavaPluginExtension> {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(23))
        }
    }

    group = "com.course.mongodb"
    version = "1.0.0"

    val bootVersion = "3.4.1"
    val testcontainersVersion = "1.20.2"
    val cucumberVersion = "8.0.0"
    val assertjVersion = "3.26.3"

    dependencies {
        "implementation"("org.springframework.boot:spring-boot-starter-data-mongodb:$bootVersion")
        "implementation"("org.springframework.boot:spring-boot-starter-web:$bootVersion")

        "compileOnly"("org.projectlombok:lombok")
        "annotationProcessor"("org.projectlombok:lombok")

        "testCompileOnly"("org.projectlombok:lombok")
        "testAnnotationProcessor"("org.projectlombok:lombok")

        "testImplementation"("org.springframework.boot:spring-boot-starter-test:$bootVersion")
        "testImplementation"("org.testcontainers:mongodb:$testcontainersVersion")
        "testImplementation"("org.testcontainers:junit-jupiter:$testcontainersVersion")
        "testImplementation"("org.testcontainers:postgresql:$testcontainersVersion")
        "testImplementation"("org.testcontainers:cassandra:$testcontainersVersion")
        "testImplementation"("org.testcontainers:testcontainers:$testcontainersVersion")
        "testImplementation"("io.cucumber:cucumber-java:$cucumberVersion")
        "testImplementation"("io.cucumber:cucumber-spring:$cucumberVersion")
        "testImplementation"("io.cucumber:cucumber-junit-platform-engine:$cucumberVersion")
        "testImplementation"("org.assertj:assertj-core:$assertjVersion")
        "testImplementation"("org.awaitility:awaitility:4.2.2")
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }

    tasks.named<org.springframework.boot.gradle.tasks.bundling.BootJar>("bootJar") {
        enabled = false
    }

    tasks.named<Jar>("jar") {
        enabled = true
    }
}

tasks.register("clean", Delete::class) {
    delete(rootProject.layout.buildDirectory)
}

tasks.register("buildAll") {
    group = "build"
    description = "Build all sub-modules"
    dependsOn(subprojects.map { it.tasks.named("build") })
}

tasks.register("testAll") {
    group = "verification"
    description = "Run tests for all sub-modules"
    dependsOn(subprojects.map { it.tasks.named("test") })
}
