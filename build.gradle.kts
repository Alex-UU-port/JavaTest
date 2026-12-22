plugins {
    java
}

group = "com.gazeta.autotests"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

repositories {
    mavenCentral()
}

dependencies {
    // Selenium WebDriver
    testImplementation("org.seleniumhq.selenium:selenium-java:4.15.0")

    // WebDriverManager — автоматическая загрузка драйверов браузеров
    testImplementation("io.github.bonigarcia:webdrivermanager:5.6.2")

    // TestNG
    testImplementation("org.testng:testng:7.9.0")

    // Appium Java Client (понадобится на шаге мобильных тестов)
    testImplementation("io.appium:java-client:9.0.0")
}

tasks.test {
    useTestNG {
        // Если передан -DsuiteXmlFile, используем его; иначе — все тесты
        val suiteFile = System.getProperty("suiteXmlFile")
        if (suiteFile != null) {
            suites(suiteFile)
        }
    }
    failOnNoDiscoveredTests = false
    testLogging {
        showStandardStreams = true
        events("passed", "failed", "skipped")
    }
}