import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
    `kotlin-dsl`
    `maven-publish`
}

gradlePlugin {
    plugins {
        register("BrawnBridgePlugin") {
            id = "BrawnBridgePlugin"
            implementationClass = "BrawnBridgePlugin"
        }
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        languageVersion = KotlinVersion.KOTLIN_2_0
    }
}

dependencies {
    implementation(kotlin("gradle-plugin", libs.versions.kotlin.get()))
    implementation(libs.jsr305)
    implementation(libs.bcpkix.jdk15on)
    implementation(libs.bcprov.jdk15on)
    implementation(libs.gson)
    implementation(libs.xz)
    implementation(libs.apk.parser)
    api(libs.guava)
    api(libs.apksig)
    compileOnlyApi(libs.auto.value.annotations)
    annotationProcessor(libs.auto.value)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
