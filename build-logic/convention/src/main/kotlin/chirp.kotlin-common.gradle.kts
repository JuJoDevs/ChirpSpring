import com.jujodevs.chirp.buildlogic.convention.getJavaVersion
import com.jujodevs.chirp.buildlogic.convention.getSpringBootVersion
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
        languageVersion = JavaLanguageVersion.of(getJavaVersion().toInt())
    }
}

configure<KotlinJvmProjectExtension> {
    jvmToolchain(getJavaVersion().toInt())
}

tasks.withType<KotlinCompile> {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
    }
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.withType<Test> {
    useJUnitPlatform()
}
