plugins {
    `java-library`
    id("org.owasp.dependencycheck") version "13.0.0"
}

dependencies {
    implementation("org.slf4j:slf4j-api:2.0.20")

    testImplementation(platform("org.junit:junit-bom:5.14.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("net.jqwik:jqwik:1.10.2")
    testImplementation("org.yaml:snakeyaml:2.7")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testRuntimeOnly("org.slf4j:slf4j-simple:2.0.20")
}

dependencyCheck {
    failBuildOnCVSS = 7.0f
    suppressionFile = "dependency-check-suppressions.xml"
    nvd.apiKey = (findProperty("nvdApiKey") as String?) ?: System.getenv("NVD_API_KEY")
}
