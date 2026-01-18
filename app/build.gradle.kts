import org.springframework.boot.gradle.tasks.bundling.BootJar

plugins {
    alias(libs.plugins.chirp.spring.boot.app)
}

tasks {
    named<BootJar>("bootJar") {
        from(project(":notification").projectDir.resolve("src/main/resources")) {
            into("")
        }
        from(project(":user").projectDir.resolve("src/main/resources")) {
            into("")
        }
        from(project(":chat").projectDir.resolve("src/main/resources")) {
            into("")
        }
        from(project(":common").projectDir.resolve("src/main/resources")) {
            into("")
        }
    }
}

dependencies {
    implementation(projects.chat)
    implementation(projects.user)
    implementation(projects.notification)

    implementation(libs.spring.boot.starter.security)

    implementation(libs.spring.boot.starter.mail)
    implementation(libs.spring.boot.starter.amqp)
    implementation(libs.spring.boot.starter.data.redis)
    implementation(libs.spring.boot.starter.data.jpa)
    runtimeOnly(libs.postgresql)
}
