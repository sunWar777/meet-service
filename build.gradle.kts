import org.openapitools.generator.gradle.plugin.tasks.GenerateTask
import org.jetbrains.kotlin.gradle.internal.KaptGenerateStubsTask
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile



plugins {
    kotlin("jvm") version "2.2.10"
    kotlin("plugin.allopen") version "2.2.10"
    kotlin("kapt") version "2.2.10"
    id("org.openapi.generator") version "7.7.0"
    id("io.quarkus")
}

repositories {
    mavenCentral()
    mavenLocal()
}

val quarkusPlatformGroupId: String by project
val quarkusPlatformArtifactId: String by project
val quarkusPlatformVersion: String by project

dependencies {
    implementation(enforcedPlatform("${quarkusPlatformGroupId}:${quarkusPlatformArtifactId}:${quarkusPlatformVersion}"))
    implementation("io.quarkus:quarkus-kotlin")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8")
    implementation("io.quarkus:quarkus-arc")
    implementation("io.quarkus:quarkus-rest")

    implementation("io.quarkus:quarkus-oidc-client")
    implementation("io.quarkus:quarkus-flyway")
    implementation("io.quarkus:quarkus-smallrye-fault-tolerance")
    implementation("io.quarkus:quarkus-scheduler")
    implementation("io.quarkus:quarkus-container-image-jib")
    implementation("io.quarkus:quarkus-smallrye-openapi")
    implementation("io.quarkus:quarkus-rest-jackson")
    implementation("io.quarkus:quarkus-jacoco")
    implementation("io.quarkus:quarkus-opentelemetry")
    implementation("io.quarkus:quarkus-mailer")
    implementation("io.quarkus:quarkus-reactive-pg-client")
    implementation("io.quarkus:quarkus-mutiny")

    implementation("io.quarkus:quarkus-hibernate-reactive")
    implementation("io.quarkus:quarkus-hibernate-reactive-panache")

    implementation("io.quarkus:quarkus-jdbc-postgresql")
    implementation("io.quarkus:quarkus-flyway")
    implementation("io.quarkus:quarkus-hibernate-reactive-panache")
    implementation("io.quarkus:quarkus-reactive-pg-client")


    implementation("io.quarkus:quarkus-config-yaml")
    implementation("io.quarkus:quarkus-smallrye-health")
    implementation("io.quarkiverse.vault:quarkus-vault")
    implementation("io.quarkus:quarkus-kubernetes")
    implementation("io.quarkus:quarkus-micrometer")
    implementation("io.quarkus:quarkus-grpc")
    implementation("io.quarkus:quarkus-micrometer-registry-prometheus")
    implementation("io.quarkus:quarkus-hibernate-validator")
    implementation("io.quarkus:quarkus-oidc")
    implementation("io.quarkus:quarkus-redis-cache")
    implementation("io.quarkus:quarkus-redis-client")
    implementation("io.quarkus:quarkus-arc")

    implementation("org.openapitools:jackson-databind-nullable:0.2.7")

    implementation("org.mapstruct:mapstruct:1.5.5.Final")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    kapt("org.mapstruct:mapstruct-processor:1.5.5.Final")

    testImplementation("io.quarkus:quarkus-junit5")
    testImplementation("io.rest-assured:rest-assured")
}

group = "com.luxury"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

tasks.withType<Test> {
    systemProperty("java.util.logging.manager", "org.jboss.logmanager.LogManager")
}
allOpen {
    annotation("jakarta.ws.rs.Path")
    annotation("jakarta.enterprise.context.ApplicationScoped")
    annotation("jakarta.persistence.Entity")
    annotation("io.quarkus.test.junit.QuarkusTest")
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21
        javaParameters = true
    }
}

val openApiOutput = layout.buildDirectory.dir("generated/sources/openapi")
val openApiJava = openApiOutput.map { it.dir("src/gen/java") }
//val openApiKotlin = openApiOutput.map { it.dir("src/gen/kotlin") }


tasks.register("printOpenApiPaths") {
    doLast {
        logger.lifecycle("openApiOutput = ${openApiOutput.get().asFile}")
        logger.lifecycle("openApiJava   = ${openApiJava.get().asFile}")
        //logger.lifecycle("openApiKotlin   = ${openApiKotlin.get().asFile}")
    }
}

tasks.named<GenerateTask>("openApiGenerate") {
    generatorName.set("jaxrs-spec")
    inputSpec.set(layout.projectDirectory.file("openAPI/events.yaml").asFile.absolutePath)
    outputDir.set(openApiOutput.get().asFile.absolutePath)

    apiPackage.set("com.luxury.api")
    modelPackage.set("com.luxury.api.model")
    invokerPackage.set("com.luxury.api.invoker")

    additionalProperties.set(
        mapOf(
            "interfaceOnly" to true,
            "useTags" to true,
            "dateLibrary" to "java8",
            "useJakartaEe" to true,
            "useSwaggerAnnotations" to false
        )
    )
}

sourceSets {
    val main by getting {
        java.srcDir(files(openApiJava).builtBy(tasks.named("openApiGenerate")))
        //java.srcDir(files(openApiKotlin).builtBy(tasks.named("openApiGenerate")))
    }
}

// wiring
val openApi = tasks.named("openApiGenerate")
tasks.withType<KotlinCompile>().configureEach { dependsOn(openApi) }
tasks.matching { it.name.startsWith("kapt") }.configureEach {
    dependsOn(openApi)
    inputs.dir(openApiJava)
   // inputs.dir(openApiKotlin)
    mustRunAfter(openApi)
}
