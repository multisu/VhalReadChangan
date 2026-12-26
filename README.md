# VhalRead

Тестовое Android-приложение для чтения всех VHAL-ID (Vehicle HAL property IDs) прошивки Changan CS55 Plus.

- Пакет: `my.changan.vhalread`
- minSdk / targetSdk: 28
- Прямой binder-доступ к `com.android.car` (action `android.car.ICar`) — без reflection-обёрток менеджеров

## Что делает

1. **При старте** автоматически подключается к CarService и в фоновом потоке читает **все 771 ID** из реестра ([VHAL_REESTR_DS_DESC.md](VHAL_REESTR_DS_DESC.md); getProperty: area 0 → при null повтор с GLOBAL 16777216). Каждое чтение/ошибка пишутся в лог.
2. **Интерфейс**: таблица «ID (dec) + ID (hex) | Имя/токен | описание | значение» с полем поиска/фильтра (по ID, hex, токену, описанию и значению) и счётчиком «показано / всего».
3. **Кнопки**:
   - CONNECT — переподключение;
   - READ все — перечитать все ID;
   - «Слушать изменения» — toggle registerListener 0.0f на все ID: каждое событие EVENT логируется, значение в таблице обновляется, смена значения пишется как CHANGE old→new;
   - «Сохранить лог в Download» — runtime-запрос WRITE_EXTERNAL_STORAGE, файл `Download/vhalread_log_<timestamp>.txt` + статистика успех/провал по каналам.
4. Логирование каждого вызова API — паттерн LogManager ([VhalLog.java](src/my/changan/vhalread/VhalLog.java)).

## Сборка

Проект собирается без Gradle, скриптом [build.bat](build.bat) (javac → d8 → aapt2 → zipalign → apksigner). Требуется Android SDK (build-tools 36.1.0, platform android-28) и JDK.

Запускать **из каталога VhalReadApp**:

```bat
build.bat
```

Результат — подписанный `VhalRead.apk` (keystore `gate.keystore`, пароль `android`). Установка:

```bat
adb install -r VhalRead.apk
```

## Структура

| Путь | Назначение |
|---|---|
| [src/my/changan/vhalread/](src/my/changan/vhalread/) | Приложение: [MainActivity.java](src/my/changan/vhalread/MainActivity.java) (UI), [CarConnector.java](src/my/changan/vhalread/CarConnector.java) (binder-подключение), [VhalIds.java](src/my/changan/vhalread/VhalIds.java) (автогенерация, 771 ID — не править вручную, перегенерить скриптом `firmware_work\gen_vhal_ids.py`), [VhalLog.java](src/my/changan/vhalread/VhalLog.java) |
| [src/android/car/](src/android/car/) | Binder-стабы (ICar, ICarProperty, слушатели, CarPropertyValue/Config/Event), скопированы из CS55PlusTestApp |
| [VHAL_REESTR_DS_DESC.md](VHAL_REESTR_DS_DESC.md) | Мастер-список 771 VHAL-ID по менеджерам |
| [VHAL_REESTR_SOBYTIY.md](VHAL_REESTR_SOBYTIY.md) | Полный реестр VHAL-событий прошивки v5.9 (автоскан + вычитка) |
| [VHALREAD_APP.md](VHALREAD_APP.md) | Описание приложения и чек-лист проверки на HU |
| [build.bat](build.bat) | Сборка APK без Gradle |

## Особенности прошивки (из реестра событий)

1. **Одна шина.** CarService для любого имени сервиса возвращает один и тот же `mCarPropertyService`; все 10 менеджеров-обёрток — тонкие обёртки над `CarPropertyManager` → один binder `ICarProperty`. Прямой binder-доступ работает для всех ID сразу, имя сервиса не имеет значения.
2. **Манифест**: `android:process="com.iflytek.autofly.carinfo"` — обход whitelist-проверки ICarImpl (на HU подтверждено для HVAC-каналов; для CAR_POWERTRAIN-ID не проверено).
3. Самый популярный источник событий — зажигание `289408009` (подписано 6 приложениями + CarService).

## Что проверить на HU

1. Стартовое чтение всех 771 ID: сколько ok / ошибок (ожидать провалы на ID, требующих CAR_POWERTRAIN, и на мёртвых AOSP-каналах).
2. Поиск/фильтр по токену и описанию.
3. «Слушать изменения»: живут ли события (зажигание 289408009 и пр.).
4. Экспорт лога в Download после запроса разрешения.