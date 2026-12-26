# VhalRead — тестовое приложение для чтения всех VHAL-ID

Дата: 25.12.2026. Пакет `my.changan.vhalread`, minSdk/targetSdk 28.
Сборка: `VhalReadApp\build.bat` (запускать ИЗ каталога VhalReadApp).
APK: `VhalReadApp\VhalRead.apk`, 57 746 байт,
SHA-256 `B92BDBD9528B45790AF8D4F69A35F1022BF5EFFFCD72C681E6E6553BA84CAE05`.

## Что делает

1. **При старте** автоматически подключается к `com.android.car` (action
   `android.car.ICar`) и в фоновом потоке читает **все 771 ID** из
   `VHAL_REESTR_DS_DESC.md` (getProperty: area 0 → при null повтор с
   GLOBAL 16777216). Каждое чтение/ошибка пишутся в лог.
2. **Интерфейс**: таблица строк «ID (dec) + ID (hex) | Имя/токен | описание |
   значение». Сверху — поле **поиска/фильтра** (по ID, hex, токену, описанию
   и значению) и счётчик «показано / всего».
3. **Кнопки**: CONNECT (переподключение), READ все (перечитать всё),
   «Слушать изменения» (toggle: registerListener 0.0f на все ID; каждое
   событие EVENT логируется, значение в таблице обновляется, смена значения
   пишется как CHANGE old→new), «Сохранить лог в Download» (runtime-запрос
   WRITE_EXTERNAL_STORAGE, файл `Download/vhalread_log_<timestamp>.txt`
   + статистика успех/провал по каналам).
4. Логирование каждого вызова API — как в GateTest/ClimateApp (LogManager-
   паттерн: VhalLog).

## Исходники

- `VhalReadApp\src\my\changan\vhalread\VhalIds.java` — **автогенерация**
  скриптом `firmware_work\gen_vhal_ids.py` из таблиц `VHAL_REESTR_DS_DESC.md`
  (771 ID; дубликаты склеены через « / »). Не править вручную — перегенерить.
- `CarConnector.java` — копия gate-коннектора (package изменён).
- `src\android\...` — binder-стабы (ICar, ICarProperty, слушатели,
  CarPropertyValue/Config/Event) скопированы из CS55PlusTestApp.
- Манифест: `android:process="com.iflytek.autofly.carinfo"` — обход
  whitelist-проверки ICarImpl (на HU подтверждено для HVAC-каналов;
  для CAR_POWERTRAIN-ID — на устройстве не проверено).

## Что проверить на HU

1. Стартовое чтение всех 771 ID: сколько ok / ошибок (ожидать провалы на
   ID, требующих CAR_POWERTRAIN, и на мёртвых AOSP-каналах).
2. Поиск/фильтр по токену и описанию.
3. «Слушать изменения»: живут ли события (зажигание 289408009 и пр.).
4. Экспорт лога в Download после запроса разрешения.
