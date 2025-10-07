plugins {
    kotlin("jvm") version "2.2.0"
    application //agar bisa menjalankan aplikasi kotlin dengan perintah gradle run dan menentukan mainClass
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
}

kotlin {
    jvmToolchain(24)
}

tasks.test {
    useJUnitPlatform()
}

application {
    mainClass.set("com.polman.oop.diagram2code.MainCheckKt")
}