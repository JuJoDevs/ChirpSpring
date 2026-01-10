plugins {
    alias(libs.plugins.chirp.spring.boot.service)
}

dependencies {
    implementation(libs.spring.boot.starter.data.jpa)
    implementation(libs.spring.boot.starter.validation)
    runtimeOnly(libs.postgresql)
}
