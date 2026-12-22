#!/bin/bash
set -e

APK_PATH="apk/wikipedia.apk"
APK_URL="https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-50626-r-2026-12-16.apk"

if [ ! -f "$APK_PATH" ]; then
    echo "APK не найден, скачиваем..."
    mkdir -p apk
    curl -L -o "$APK_PATH" "$APK_URL"
fi

echo "Запуск Android-эмулятора и Appium в Docker..."
docker compose up -d

echo "Ожидание готовности PackageManager..."
until docker exec wikipedia-emulator adb shell pm list packages > /dev/null 2>&1; do
    echo "  эмулятор ещё загружается..."
    sleep 3
done

echo "Установка APK Wikipedia (с повторными попытками)..."
# Пробуем установить, пока не получится (максимум 10 попыток)
for i in $(seq 1 10); do
    if docker exec wikipedia-emulator adb install -r /apk/wikipedia.apk 2>&1 | grep -q "Success"; then
        echo "APK установлен с попытки $i"
        break
    fi
    echo "  попытка $i не удалась, ждём..."
    sleep 5
done

echo "Проверка установки..."
if docker exec wikipedia-emulator adb shell pm list packages | grep -q "org.wikipedia"; then
    echo "Wikipedia успешно установлена"
else
    echo "Ошибка: Wikipedia не установлена"
    exit 1
fi

echo "Готово. Appium: http://localhost:4723, экран: http://localhost:6080"