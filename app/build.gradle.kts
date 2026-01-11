plugins {
    kotlin("jvm")
    application
}

group = "com.kampus"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("org.xerial:sqlite-jdbc:3.45.1.0")
}

application {
    mainClass.set("AppKt")
}
