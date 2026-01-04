plugins {
    alias(libs.plugins.chirp.spring.boot.service)
}

dependencies {
    implementation(libs.spring.boot.starter.mail)
    implementation(libs.spring.boot.starter.amqp)
    implementation(libs.spring.boot.starter.thymeleaf)
}
