# VinylCollectionApp

Android-приложение для учёта коллекции винила с такими функциями:

- локальная база данных пластинок (Room)
- добавление записи
- поиск по коллекции
- сканер штрихкода (CameraX + ML Kit)
- OCR фото обложки (ML Kit Text Recognition)
- автопоиск релиза в Discogs
- оценка стоимости коллекции по данным Discogs
- сборка release APK через GitHub Actions

## Важный секрет для Discogs

Добавь в GitHub репозитории секрет:

`DISCOGS_TOKEN`

Путь:
Settings -> Secrets and variables -> Actions -> New repository secret

## Сборка APK

Вкладка:
Actions -> Android Release APK -> Run workflow

После завершения:
Actions -> открываешь успешный запуск -> Artifacts -> `app-release-apk`
