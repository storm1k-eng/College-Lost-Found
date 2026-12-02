pluginManagement {
    repositories {
        maven { url = uri("https://aliyun.com") }
        maven { url = uri("https://aliyun.com") }
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven { url = uri("https://aliyun.com") }
        maven { url = uri("https://aliyun.com") }
        google()
        mavenCentral()
    }
}

rootProject.name = "LostAndFoundCollege"
include(":app")
