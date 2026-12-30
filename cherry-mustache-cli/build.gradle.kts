plugins {
    application
    alias(libs.plugins.shadow)
    alias(libs.plugins.dependencycheck)
}

dependencies {
    implementation(project(":cherry-mustache-core"))
    implementation(libs.slf4j.api)
    // cliはライブラリではなくエンドユーザー向け実行可能ツールのため、coreと異なりSLF4Jバインディングを
    // 自身のfat jarに同梱する（呼び出し側にバインディング選定を委ねる必要が無いため）
    implementation(libs.slf4j.simple)
    implementation(libs.jackson.databind)
    implementation(libs.jackson.dataformat.yaml)

    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

application {
    mainClass.set("cherry.mustache.cli.Main")
}

dependencyCheck {
    failBuildOnCVSS = 7.0f
    suppressionFile = "dependency-check-suppressions.xml"
    nvd.apiKey = (findProperty("nvdApiKey") as String?) ?: System.getenv("NVD_API_KEY")
}
