import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
    `kotlin-dsl`
    `maven-publish`
    `java-library`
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
    withJavadocJar() // 生成javadoc.jar
    withSourcesJar() // 生成sources.jar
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
        // 使用java组件代替release组件，这是kotlin-dsl项目的正确做法
        create<MavenPublication>("maven") {
            groupId = "io.jitpack"
            artifactId = "library"
            version = "1.0"

            // 对于kotlin-dsl/gradle插件项目，使用java组件
            from(components["java"])

            // 包含文档和源码（如果已配置withJavadocJar和withSourcesJar）
            artifact(tasks.named("javadocJar"))
            artifact(tasks.named("sourcesJar"))
        }
    }
}
