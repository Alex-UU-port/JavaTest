#!/bin/bash
set -e

echo "Запуск Android-эмулятора и Appium в Docker..."
docker compose up -d

echo "Ожидание загрузки эмулятора..."
until docker exec wikipedia-emulator adb shell pm list packages > /dev/null 2>&1; do
    echo "  эмулятор ещё загружается..."
    sleep 3
done

echo "Установка APK Wikipedia..."
docker exec wikipedia-emulator adb install -r /apk/wikipedia.apk

echo "Готово. Appium: http://localhost:4723, экран: http://localhost:6080"