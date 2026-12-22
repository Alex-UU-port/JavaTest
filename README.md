# Автотесты для Gazeta.ru и Wikipedia (Android)

Проект содержит автоматизированные тесты для:
- веб-приложения **Gazeta.ru** (Selenium + TestNG);
- мобильного приложения **Wikipedia** для Android (Appium + TestNG).

## Стек

- Java 17, Gradle (Kotlin DSL)
- Selenium WebDriver 4.15.0, WebDriverManager 5.6.2
- TestNG 7.9.0
- Appium Java Client 9.0.0, Appium Server 4.1.0 (uiautomator2)
- Docker + Docker Compose (для мобильного окружения)

## Требования к ПК

Минимальные требования для запуска веб- и мобильных тестов (с Docker-эмулятором):

- **ОС:** Ubuntu 22.04 / 24.04 (или другая Linux с поддержкой Docker и KVM)
- **CPU:** 4 ядра с поддержкой аппаратной виртуализации (VT-x / AMD-V) — обязательна поддержка KVM (`/dev/kvm`)
- **RAM:** 16 ГБ 
- **GPU:** не обязательна (Docker-эмулятор использует программный рендеринг)
- **ПО:** JDK 17+, Google Chrome, Docker + Docker Compose, Git

## Структура

    src/test/java/
    ├── config/          — чтение config.properties
    ├── pages/web/       — Page Object'ы Gazeta.ru
    ├── pages/mobile/    — Page Object'ы Wikipedia
    ├── tests/web/       — веб-тесты
    ├── tests/mobile/    — мобильные тесты
    └── utils/           — WebDriverFactory, AppiumDriverFactory

    src/test/resources/
    ├── config.properties
    ├── testng-web.xml
    └── testng-mobile.xml

    docker-compose.yml           — эмулятор Android + Appium
    scripts/start-mobile-env.sh  — запуск окружения и установка APK


## Запуск веб-тестов

Веб-тесты не требуют Docker. Достаточно Chrome и JDK 17.

    ./gradlew test -DsuiteXmlFile=src/test/resources/testng-web.xml --rerun-tasks

Покрытие: 6 сценариев (логотип, навигация «Политика», поиск по 3 запросам через DataProvider, переход на статью).


## Запуск мобильных тестов

### 1. Поднять окружение (Docker + эмулятор + Appium + APK)

    ./scripts/start-mobile-env.sh

Скрипт:
1. Скачивает APK Wikipedia (если его нет) с releases.wikimedia.org;
2. Запускает `docker compose up -d`;
3. Ждёт готовности PackageManager эмулятора;
4. Устанавливает APK (с повторными попытками);
5. Проверяет, что `org.wikipedia` установлен.

После запуска:
- Appium Server: `http://127.0.0.1:4723`
- Экран эмулятора (Web VNC): `http://localhost:6080`

### 2. Запустить мобильные тесты

    ./gradlew test -DsuiteXmlFile=src/test/resources/testng-mobile.xml --rerun-tasks

Покрытие: 3 сценария (главный экран, поиск «Moscow», открытие статьи «Moscow»).

### Остановка окружения

    docker compose down

## Конфигурация

Файл `src/test/resources/config.properties`:

    # Веб
    web.base.url=https://www.gazeta.ru
    browser=chrome
    headless=false

    # Мобильные
    appium.server.url=http://127.0.0.1:4723
    appium.platformName=Android
    appium.deviceName=emulator-5554
    appium.appPackage=org.wikipedia
    appium.appActivity=org.wikipedia.main.MainActivity

## Примечания

- APK Wikipedia не хранится в репозитории (превышает лимит GitHub 100 МБ) — скачивается скриптом.
- Для стабильной работы на AMD GPU локальный эмулятор (вне Docker) запускался с `-gpu swiftshader_indirect`.