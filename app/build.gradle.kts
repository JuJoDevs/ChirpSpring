plugins {
    alias(libs.plugins.chirp.spring.boot.app)
}

dependencies {
    implementation(projects.chat)
    implementation(projects.user)
    implementation(projects.notification)
    implementation(projects.common)
}
