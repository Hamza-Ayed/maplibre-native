// Siro fork: artifacts are published under our own coordinates, matching what siro_gl asks for
// (io.github.hamza-ayed.siro:siro-native-android-<renderer>[-debug]:<version>).
// Upstream MapLibre copyright and the BSD license stay in every artifact (see NOTICE / LICENSE.md).
extra["mapLibreArtifactGroupId"] = "io.github.hamza-ayed.siro"
extra["mapLibreArtifactId"] = "siro-native-android"
extra["mapLibreArtifactTitle"] = "Siro Native Android"
extra["mapLibreArtifactDescription"] = "Siro Native: MapLibre Native fork with 3D terrain, for Android"
extra["mapLibreDeveloperName"] = "Siro"
extra["mapLibreDeveloperId"] = "hamza-ayed"
extra["mapLibreArtifactUrl"] = "https://github.com/Hamza-Ayed/maplibre-native"
extra["mapLibreArtifactScmUrl"] = "scm:git@github.com:Hamza-Ayed/maplibre-native.git"
extra["mapLibreArtifactLicenseName"] = "BSD"
extra["mapLibreArtifactLicenseUrl"] = "https://opensource.org/licenses/BSD-2-Clause"

val versionFilePath = rootDir.resolve("VERSION")
val versionName = if (versionFilePath.exists()) {
    versionFilePath.readText().trim()
} else {
    throw GradleException("VERSION file not found at ${versionFilePath.absolutePath}")
}

extra["versionName"] = versionName
