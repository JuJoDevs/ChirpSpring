package com.jujodevs.chirp.buildlogic.convention

import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

fun Project.getJavaVersion() =
    this.libs.findVersion("javaVersion").get().toString().toInt()

fun Project.getSpringBootVersion() =
    this.libs.findVersion("spring-boot").get().toString()