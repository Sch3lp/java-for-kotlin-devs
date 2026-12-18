plugins {
    id("kotlin-conventions")
}

dependencies {
    compileOnly("org.jspecify:jspecify:1.0.0")
    testImplementation(kotlin("test"))
}
repositories {
    mavenCentral()
}