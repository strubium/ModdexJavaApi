plugins {
    java
    id("org.openapi.generator") version "7.10.0"
}

repositories {
    mavenCentral()
}

dependencies {
    // Required by the "native" Java client library
    implementation("com.fasterxml.jackson.core:jackson-databind:2.18.2")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.18.2")
    implementation("jakarta.annotation:jakarta.annotation-api:3.0.0")
    implementation("org.openapitools:jackson-databind-nullable:0.2.6")
}

openApiGenerate {
    generatorName.set("java")
    remoteInputSpec.set("https://moddex.gg/api/docs.openapi")
    outputDir.set(layout.projectDirectory.asFile.path)

    invokerPackage.set("com.strubium.moddex")
    apiPackage.set("com.strubium.moddex.api")
    modelPackage.set("com.strubium.moddex.model")

    library.set("native")
    configOptions.set(
        mapOf(
            "dateLibrary" to "java8",
            "useJakartaEe" to "true"
        )
    )

    // Only generate the core Java supporting files (skips build.gradle, pom.xml, README.md, etc.)
    globalProperties.set(
        mapOf(
            "apis" to "",
            "models" to "",
            "supportingFiles" to "ApiClient.java,ApiException.java,ApiResponse.java,Configuration.java,JSON.java,Pair.java,ServerConfiguration.java,ServerVariable.java,StringUtil.java,RFC3339DateFormat.java,JavaTimeFormatter.java"
        )
    )
}

// Automatically generate code before compiling Java or processing resources
tasks.compileJava {
    dependsOn(tasks.openApiGenerate)
}

tasks.processResources {
    dependsOn(tasks.openApiGenerate)
}