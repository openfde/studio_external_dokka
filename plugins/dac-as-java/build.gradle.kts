publishing {
    publications {
        register<MavenPublication>("dac-as-java-plugin") {
            artifactId = "dac-as-java-plugin"
            from(components["java"])
        }
    }
}

dependencies {
    implementation(project(":plugins:base"))
}