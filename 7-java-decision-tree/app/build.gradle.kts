plugins {
    id("buildlogic.java-application-conventions")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.commons:commons-text")
    implementation(project(":ml"))
    implementation("com.opencsv:opencsv:5.12.0")
}

application {
    mainClass = "pw.gmvr.app.App"
}
