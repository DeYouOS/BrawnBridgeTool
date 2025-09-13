plugins {
    `java-library`
    `maven-publish`
}

dependencies {
    // 注解处理器依赖（AutoValue 示例）
    compileOnlyApi(libs.auto.service.annotations)
    annotationProcessor(libs.auto.service)

    implementation(project(":brawn-annotation"))
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
