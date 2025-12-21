import com.jujodevs.chirp.buildlogic.convention.IMPLEMENTATION
import com.jujodevs.chirp.buildlogic.convention.TEST_IMPLEMENTATION
import com.jujodevs.chirp.buildlogic.convention.TEST_RUNTIME_ONLY
import com.jujodevs.chirp.buildlogic.convention.libs

plugins {
    id("chirp.kotlin-common")
    id("io.spring.dependency-management")
}

apply(plugin = "org.jetbrains.kotlin.plugin.jpa")

dependencies {
    IMPLEMENTATION(project(":common"))
    IMPLEMENTATION(libs.findLibrary("kotlin-reflect").get())
    IMPLEMENTATION(libs.findLibrary("kotlin-stdlib").get())
    IMPLEMENTATION(libs.findLibrary("spring-boot-starter-web").get())
    IMPLEMENTATION(libs.findLibrary("jackson-module-kotlin").get())

    TEST_IMPLEMENTATION(libs.findLibrary("spring-boot-starter-test").get()) {
        exclude(group = "org.mockito")
    }
}
