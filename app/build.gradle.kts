plugins {
    alias(libs.plugins.chirp.spring.boot.app)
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
