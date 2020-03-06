publishing {
    publications {
        register<MavenPublication>("dac-plugin") {
            artifactId = "dac-plugin"
            from(components["java"])
        }
    }
}

dependencies {
    implementation(project(":plugins:base"))
}