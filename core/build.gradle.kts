import com.vanniktech.maven.publish.AndroidSingleVariantLibrary
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.SourcesJar

plugins {
    id("com.android.library")
    signing
    id("com.vanniktech.maven.publish")
}

android {
    namespace = "meow.nyx.quackjs"
    compileSdk = 36

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    compileOnly("androidx.annotation:annotation-jvm:1.9.1")
}

// Publishes io.github.morpheapp:quackjs-java to Maven Central. Versions up to 0.1.4 are on GitHub
// Packages as app.morphe:quackjs-java. The credentials are read from the mavenCentralUsername and
// mavenCentralPassword Gradle properties (ORG_GRADLE_PROJECT_<name> in CI).
mavenPublishing {
    configure(
        AndroidSingleVariantLibrary(
            javadocJar = JavadocJar.Empty(),
            sourcesJar = SourcesJar.Sources(),
            variant = "release",
        )
    )
    coordinates("io.github.morpheapp", "quackjs-java", project.version.toString())
    publishToMavenCentral(automaticRelease = true)
    // Only releases have the signing key, so local and pull request builds publish unsigned.
    if (providers.gradleProperty("mavenCentralUsername").isPresent) {
        signAllPublications()
    }

    pom {
        name = "QuackJS Java"
        description = "Java-only YouTube player signature deciphering and n transforms for Android"
        url = "https://github.com/MorpheApp/quackjs-java"

        licenses {
            license {
                name = "GNU General Public License, version 3 only"
                url = "https://www.gnu.org/licenses/gpl-3.0.html"
            }
        }
        developers {
            developer {
                id = "Morphe"
                name = "Morphe"
                email = "contact@morphe.software"
            }
        }
        scm {
            url = "https://github.com/MorpheApp/quackjs-java"
            connection = "scm:git:https://github.com/MorpheApp/quackjs-java.git"
            developerConnection = "scm:git:git@github.com:MorpheApp/quackjs-java.git"
        }
    }
}

signing {
    useGpgCmd()
}
