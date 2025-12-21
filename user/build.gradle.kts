plugins {
    alias(libs.plugins.chirp.spring.boot.service)
}

dependencies {
    implementation(libs.spring.boot.starter.data.jpa)
    runtimeOnly(libs.postgresql)
}
