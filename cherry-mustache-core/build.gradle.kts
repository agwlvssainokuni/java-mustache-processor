plugins {
    `java-library`
    alias(libs.plugins.dependencycheck)
}

dependencies {
    implementation(libs.slf4j.api)

    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.jqwik)
    testImplementation(libs.snakeyaml)
    testRuntimeOnly(libs.junit.platform.launcher)
    testRuntimeOnly(libs.slf4j.simple)
}

dependencyCheck {
    failBuildOnCVSS = 7.0f
    suppressionFile = "dependency-check-suppressions.xml"
    nvd.apiKey = (findProperty("nvdApiKey") as String?) ?: System.getenv("NVD_API_KEY")
}
