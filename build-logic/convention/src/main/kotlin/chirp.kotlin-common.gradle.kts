import com.jujodevs.chirp.buildlogic.convention.IMPLEMENTATION
import com.jujodevs.chirp.buildlogic.convention.TEST_IMPLEMENTATION
import com.jujodevs.chirp.buildlogic.convention.TEST_RUNTIME_ONLY
import com.jujodevs.chirp.buildlogic.convention.getJavaVersion
import com.jujodevs.chirp.buildlogic.convention.getSpringBootVersion
import com.jujodevs.chirp.buildlogic.convention.libs
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("java-library")
    kotlin("jvm")
    kotlin("plugin.spring")
    id("io.spring.dependency-management")
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.boot:spring-boot-dependencies:${getSpringBootVersion()}")
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(getJavaVersion())
    }
}

configure<KotlinJvmProjectExtension> {
    jvmToolchain(getJavaVersion())
}

tasks.withType<KotlinCompile> {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
    }
}

dependencies {
    IMPLEMENTATION(libs.findLibrary("jackson-module-kotlin").get())
    IMPLEMENTATION(libs.findLibrary("kotlin-reflect").get())

    TEST_IMPLEMENTATION(project(":test-common"))
    TEST_IMPLEMENTATION(libs.findLibrary("kotlin-test-junit5").get())
    TEST_IMPLEMENTATION(libs.findLibrary("mockk").get())
    TEST_IMPLEMENTATION(libs.findLibrary("kluent").get())
    TEST_RUNTIME_ONLY(libs.findLibrary("junit-platform-launcher").get())
}

tasks.withType<Test> {
    useJUnitPlatform()
}
