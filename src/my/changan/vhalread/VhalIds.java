package my.changan.vhalread;

import java.util.ArrayList;
import java.util.List;

/** Автогенерация firmware_work/gen_vhal_ids.py из VHAL_REESTR_DS_DESC.md. Не править вручную. */
public final class VhalIds {
    public static class Entry {
        public final int id;
        public final String token;
        public final String desc;
        public final String group;
        public Entry(int id, String token, String desc, String group) {
            this.id = id; this.token = token; this.desc = desc; this.group = group;
        }
    }

    public static final List<Entry> ALL = new ArrayList<>();
    static { ALL.add(new Entry(286261504, "ID_CAR_INFO_VIN", "VIN автомобиля", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(287310600, "SENSOR_TYPE_FUEL_DOOR_OPEN", "Лючок топлива открыт", "CarSensorManager")); }
    static { ALL.add(new Entry(287310602, "SENSOR_TYPE_EV_CHARGE_PORT_OPEN", "Зарядный порт EV открыт", "CarSensorManager")); }
    static { ALL.add(new Entry(287310603, "SENSOR_TYPE_EV_CHARGE_PORT_CONNECTED", "Зарядный порт EV подключён", "CarSensorManager")); }
    static { ALL.add(new Entry(287310850, "SENSOR_TYPE_PARKING_BRAKE", "Стояночный тормоз", "CarSensorManager")); }
    static { ALL.add(new Entry(287310855, "SENSOR_TYPE_NIGHT", "Ночной режим", "CarSensorManager")); }
    static { ALL.add(new Entry(287310858, "SENSOR_TYPE_ABS_ACTIVE", "ABS активен", "CarSensorManager")); }
    static { ALL.add(new Entry(287310859, "SENSOR_TYPE_TRACTION_CONTROL_ACTIVE", "Трекшн-контроль активен", "CarSensorManager")); }
    static { ALL.add(new Entry(287312708, "ID_MIRROR_LOCK", "Блокировка зеркал", "CarCabinManager")); }
    static { ALL.add(new Entry(289407747, "SENSOR_TYPE_ENGINE_OIL_LEVEL", "Уровень масла двигателя", "CarSensorManager")); }
    static { ALL.add(new Entry(289408000, "SENSOR_TYPE_GEAR", "Передача", "CarSensorManager")); }
    static { ALL.add(new Entry(289408001, "SENSOR_TYPE_CURRENT_GEAR", "Текущая передача", "CarSensorManager")); }
    static { ALL.add(new Entry(289408009, "SENSOR_TYPE_IGNITION_STATE", "Состояние зажигания", "CarSensorManager")); }
    static { ALL.add(new Entry(289408270, "ID_TEMPERATURE_DISPLAY_UNITS", "Единицы отображения температуры", "CarHvacManager")); }
    static { ALL.add(new Entry(289409539, "ID_DISPLAY_BRIGHTNESS", "Яркость дисплея", "CarCabinManager")); }
    static { ALL.add(new Entry(289409861, "ID_MIRROR_FOLD", "Складывание зеркал", "CarCabinManager")); }
    static { ALL.add(new Entry(289410560, "ID_HEADLIGHTS_STATE", "Состояние фар", "CarCabinManager")); }
    static { ALL.add(new Entry(289410561, "ID_HIGH_BEAM_LIGHTS_STATE", "Состояние дальнего света", "CarCabinManager")); }
    static { ALL.add(new Entry(289410562, "ID_FOG_LIGHTS_STATE", "Состояние противотуманок", "CarCabinManager")); }
    static { ALL.add(new Entry(289410576, "ID_HEADLIGHTS_SWITCH", "Переключатель фар", "CarCabinManager")); }
    static { ALL.add(new Entry(289410577, "ID_HIGH_BEAM_LIGHTS_SWITCH", "Переключатель дальнего света", "CarCabinManager")); }
    static { ALL.add(new Entry(289410578, "ID_FOG_LIGHTS_SWITCH", "Переключатель противотуманок", "CarCabinManager")); }
    static { ALL.add(new Entry(289475088, "ID_MCU_HW_KEY_INPUT", "Аппаратный ввод клавиш MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(290521862, "SENSOR_TYPE_WHEEL_TICK_DISTANCE", "Тики колёс (дистанция)", "CarSensorManager")); }
    static { ALL.add(new Entry(291504644, "SENSOR_TYPE_ODOMETER", "Одометр", "CarSensorManager")); }
    static { ALL.add(new Entry(291504647, "SENSOR_TYPE_CAR_SPEED", "Скорость автомобиля", "CarSensorManager")); }
    static { ALL.add(new Entry(291504901, "SENSOR_TYPE_RPM", "Обороты двигателя (RPM)", "CarSensorManager")); }
    static { ALL.add(new Entry(291504903, "SENSOR_TYPE_FUEL_LEVEL", "Уровень топлива", "CarSensorManager")); }
    static { ALL.add(new Entry(291504904, "SENSOR_TYPE_RANGE_REMAINING", "Оставшийся запас хода", "CarSensorManager")); }
    static { ALL.add(new Entry(291504905, "SENSOR_TYPE_EV_BATTERY_LEVEL", "Уровень батареи EV", "CarSensorManager")); }
    static { ALL.add(new Entry(291504908, "SENSOR_TYPE_EV_BATTERY_CHARGE_RATE", "Скорость зарядки EV", "CarSensorManager")); }
    static { ALL.add(new Entry(291505923, "ID_OUTSIDE_AIR_TEMP", "Температура наружного воздуха", "CarHvacManager")); }
    static { ALL.add(new Entry(291570441, "SENSOR_TYPE_TIRE_PRESSURE_PARAMETER", "Параметры давления в шинах", "CarSensorManager")); }
    static { ALL.add(new Entry(322962692, "ID_WINDOW_DEFROSTER_ON", "Обдув лобового стекла вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(322964416, "ID_WINDOW_POS", "Позиция окна", "CarCabinManager")); }
    static { ALL.add(new Entry(322964417, "ID_WINDOW_MOVE", "Движение окна", "CarCabinManager")); }
    static { ALL.add(new Entry(322964420, "ID_WINDOW_LOCK", "Блокировка окна", "CarCabinManager")); }
    static { ALL.add(new Entry(339739916, "ID_MIRROR_DEFROSTER_ON", "Обогрев зеркал вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(339741504, "ID_MIRROR_Z_POS", "Позиция зеркала по Z", "CarCabinManager")); }
    static { ALL.add(new Entry(339741505, "ID_MIRROR_Z_MOVE", "Движение зеркала по Z", "CarCabinManager")); }
    static { ALL.add(new Entry(339741506, "ID_MIRROR_Y_POS", "Позиция зеркала по Y", "CarCabinManager")); }
    static { ALL.add(new Entry(339741507, "ID_MIRROR_Y_MOVE", "Движение зеркала по Y", "CarCabinManager")); }
    static { ALL.add(new Entry(354419975, "ID_ZONED_MAX_DEFROST_ON", "Макс. обдув по зонам вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(354419986, "ID_ZONED_HVAC_AUTO_RECIRC_ON", "Авторециркуляция HVAC по зонам вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(354421634, "ID_SEAT_BELT_BUCKLED", "Ремень пристёгнут", "CarCabinManager")); }
    static { ALL.add(new Entry(356517120, "ID_ZONED_FAN_SPEED_SETPOINT", "Уставка скорости вентилятора", "CarHvacManager")); }
    static { ALL.add(new Entry(356517121, "ID_ZONED_FAN_DIRECTION", "Направление вентилятора", "CarHvacManager")); }
    static { ALL.add(new Entry(356517125, "ID_ZONED_AC_ON", "AC по зонам вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(356517126, "ID_ZONED_MAX_AC_ON", "Макс. AC по зонам вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(356517128, "ID_ZONED_AIR_RECIRCULATION_ON", "Рециркуляция воздуха вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(356517129, "ID_ZONED_DUAL_ZONE_ON", "Двойная зона вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(356517130, "ID_ZONED_AUTOMATIC_MODE_ON", "Автоматический режим вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(356517131, "ID_ZONED_SEAT_TEMP", "Температура сиденья по зонам", "CarHvacManager")); }
    static { ALL.add(new Entry(356517135, "ID_ZONED_FAN_SPEED_RPM", "Скорость вентилятора (RPM)", "CarHvacManager")); }
    static { ALL.add(new Entry(356517136, "ID_ZONED_HVAC_POWER_ON", "Питание HVAC вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(356517139, "ID_HVAC_SEAT_VENTILATION", "Вентиляция сидений HVAC", "CarHvacManager")); }
    static { ALL.add(new Entry(356517140, "ID_HVAC_FAN_SPEED_ACK", "Подтверждение скорости вентилятора", "CarHvacManager")); }
    static { ALL.add(new Entry(356518784, "ID_SEAT_MEMORY_SELECT", "Выбор памяти сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(356518785, "ID_SEAT_MEMORY_SET", "Установка памяти сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(356518787, "ID_SEAT_BELT_HEIGHT_POS", "Позиция высоты ремня", "CarCabinManager")); }
    static { ALL.add(new Entry(356518788, "ID_SEAT_BELT_HEIGHT_MOVE", "Движение высоты ремня", "CarCabinManager")); }
    static { ALL.add(new Entry(356518789, "ID_SEAT_FORE_AFT_POS", "Позиция сиденья вперёд-назад", "CarCabinManager")); }
    static { ALL.add(new Entry(356518790, "ID_SEAT_FORE_AFT_MOVE", "Движение сиденья вперёд-назад", "CarCabinManager")); }
    static { ALL.add(new Entry(356518791, "ID_SEAT_BACKREST_ANGLE_1_POS", "Позиция наклона спинки 1", "CarCabinManager")); }
    static { ALL.add(new Entry(356518792, "ID_SEAT_BACKREST_ANGLE_1_MOVE", "Движение наклона спинки 1", "CarCabinManager")); }
    static { ALL.add(new Entry(356518793, "ID_SEAT_BACKREST_ANGLE_2_POS", "Позиция наклона спинки 2", "CarCabinManager")); }
    static { ALL.add(new Entry(356518794, "ID_SEAT_BACKREST_ANGLE_2_MOVE", "Движение наклона спинки 2", "CarCabinManager")); }
    static { ALL.add(new Entry(356518795, "ID_SEAT_HEIGHT_POS", "Позиция высоты сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(356518796, "ID_SEAT_HEIGHT_MOVE", "Движение высоты сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(356518797, "ID_SEAT_DEPTH_POS", "Позиция глубины сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(356518798, "ID_SEAT_DEPTH_MOVE", "Движение глубины сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(356518799, "ID_SEAT_TILT_POS", "Позиция наклона сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(356518800, "ID_SEAT_TILT_MOVE", "Движение наклона сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(356518801, "ID_SEAT_LUMBAR_FORE_AFT_POS", "Позиция поясницы вперёд-назад", "CarCabinManager")); }
    static { ALL.add(new Entry(356518802, "ID_SEAT_LUMBAR_FORE_AFT_MOVE", "Движение поясницы вперёд-назад", "CarCabinManager")); }
    static { ALL.add(new Entry(356518803, "ID_SEAT_LUMBAR_SIDE_SUPPORT_POS", "Позиция боковой поддержки поясницы", "CarCabinManager")); }
    static { ALL.add(new Entry(356518804, "ID_SEAT_LUMBAR_SIDE_SUPPORT_MOVE", "Движение боковой поддержки поясницы", "CarCabinManager")); }
    static { ALL.add(new Entry(356518805, "ID_SEAT_HEADREST_HEIGHT_POS", "Позиция высоты подголовника", "CarCabinManager")); }
    static { ALL.add(new Entry(356518806, "ID_SEAT_HEADREST_HEIGHT_MOVE", "Движение высоты подголовника", "CarCabinManager")); }
    static { ALL.add(new Entry(356518807, "ID_SEAT_HEADREST_ANGLE_POS", "Позиция угла подголовника", "CarCabinManager")); }
    static { ALL.add(new Entry(356518808, "ID_SEAT_HEADREST_ANGLE_MOVE", "Движение угла подголовника", "CarCabinManager")); }
    static { ALL.add(new Entry(356518809, "ID_SEAT_HEADREST_FORE_AFT_POS", "Позиция подголовника вперёд-назад", "CarCabinManager")); }
    static { ALL.add(new Entry(356518810, "ID_SEAT_HEADREST_FORE_AFT_MOVE", "Движение подголовника вперёд-назад", "CarCabinManager")); }
    static { ALL.add(new Entry(356582673, "ID_ZONED_FAN_DIRECTION_AVAILABLE", "Доступные направления вентилятора", "CarHvacManager")); }
    static { ALL.add(new Entry(358614274, "ID_ZONED_TEMP_ACTUAL", "Фактическая температура по зонам", "CarHvacManager")); }
    static { ALL.add(new Entry(358614275, "ID_ZONED_TEMP_SETPOINT", "Уставка температуры по зонам", "CarHvacManager")); }
    static { ALL.add(new Entry(371198722, "ID_DOOR_LOCK", "Блокировка двери", "CarCabinManager")); }
    static { ALL.add(new Entry(373295872, "ID_DOOR_POS", "Позиция двери", "CarCabinManager")); }
    static { ALL.add(new Entry(373295873, "ID_DOOR_MOVE", "Движение двери", "CarCabinManager")); }
    static { ALL.add(new Entry(392168201, "VehiclePropertyIds.TIRE_PRESSURE", "Давление в шинах (AOSP ID, тест)", "VehiclePropertyIds")); }
    static { ALL.add(new Entry(554696800, "OperatingSystem.ID_AP_MEDIA_ALBUM_INFO", "Информация об альбоме", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(554696849, "OperatingSystem.ID_AP_NAVI_COUNTRY_CODE_VALUE", "Код страны навигации", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(554696852, "OperatingSystem.ID_AP_NAVI_ENTER_CURVE_INFO", "Информация о входе в кривую", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(554696854, "OperatingSystem.ID_AP_NAVI_ENTER_TUNNEL_INFO", "Информация о входе в туннель", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(554702314, "ID_VENDOR_MFD_VERSION", "Версия MFD", "CarMfdManager")); }
    static { ALL.add(new Entry(554702319, "554702319", "ID без токена (MCU) / 554702319", "CarMcuManager")); }
    static { ALL.add(new Entry(554702321, "ID_VENDOR_MFD_VERSION_REQ", "Запрос версии MFD", "CarMfdManager")); }
    static { ALL.add(new Entry(554702323, "ID_VENDOR_UPDATE_BCM_REQ", "Запрос обновления BCM", "CarEcuManager")); }
    static { ALL.add(new Entry(554702325, "ID_VENDOR_UPDATE_BCM_VERSION_REQ", "Запрос версии BCM", "CarEcuManager")); }
    static { ALL.add(new Entry(554702326, "ID_VENDOR_UPDATE_BCM_VERSION", "Версия BCM", "CarEcuManager")); }
    static { ALL.add(new Entry(554702328, "ID_VENDOR_UPDATE_HVAC_REQ", "Запрос обновления HVAC", "CarEcuManager")); }
    static { ALL.add(new Entry(554702330, "ID_VENDOR_UPDATE_HVAC_VERSION_REQ", "Запрос версии HVAC", "CarEcuManager")); }
    static { ALL.add(new Entry(554702331, "ID_VENDOR_UPDATE_HVAC_VERSION", "Версия HVAC", "CarEcuManager")); }
    static { ALL.add(new Entry(554702333, "ID_VENDOR_UPDATE_MCU_REQ", "Запрос обновления MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(554702336, "ID_VENDOR_UPDATE_MFD_REQ", "Запрос обновления MFD", "CarMfdManager")); }
    static { ALL.add(new Entry(554709000, "ID_VENDOR_GET_PRIVATE_PATH", "Получение приватного пути", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(554710116, "ID_VENDOR_DSP_VERSION", "Версия DSP", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(554758157, "ID_VENDOR_ICCID_ACK", "Подтверждение ICCID", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(554758193, "ID_VENDOR_HW_VERSION_ACK", "Подтверждение HW-версии", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(554758195, "ID_VENDOR_IMEI_ACK", "Подтверждение IMEI", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(554758226, "ID_VENDOR_TBOX_VERSION", "Версия TBOX", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(554758228, "ID_VENDOR_TBOX_FW_VERSION", "Версия прошивки TBOX", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(554758230, "ID_VENDOR_ECU_MCU_VERSION", "Версия ECU/MCU", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(554758231, "ID_VENDOR_PART_NUMBER", "Номер детали", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(554758232, "ID_VENDOR_SW_PART_NUMBER", "Номер SW-детали", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(555745473, "OperatingSystem.ID_AP_DISPLAY_LEAVE_CAR_ANIMATION_STATE", "Состояние анимации выхода из авто", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(555748485, "InstrumentPanel.ID_IP_REQ_SCREENSHOTS_RESULT", "Результат запроса скриншота IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(555749328, "SENSOR_DRIVE_RADAR_CRASH_OUTPUT_STATE", "Состояние выхода аварийного радара", "CarSensorManager")); }
    static { ALL.add(new Entry(555750129, "ID_ADAS_HDC_STATE", "Состояние контроля спуска с горы (HDC)", "CarAdasManager")); }
    static { ALL.add(new Entry(557842533, "OperatingSystem.ID_AP_MEDIA_PLAYING_STATE", "Состояние воспроизведения медиа", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842536, "OperatingSystem.ID_AP_PLAYING_SOURCE", "Источник воспроизведения", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842576, "OperatingSystem.ID_AP_NAVI_BYROAD_SIGNAL", "Сигнал дороги навигации", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842578, "OperatingSystem.ID_AP_NAVI_CURRENT_ROAD_TYPE", "Тип текущей дороги", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842579, "OperatingSystem.ID_AP_NAVI_CURVE_DISTANCE", "Дистанция до кривой", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842581, "OperatingSystem.ID_AP_NAVI_ENTER_RAMP_INFO", "Информация о входе на рампу", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842583, "OperatingSystem.ID_AP_NAVI_GUIGANCE_ON", "Навигационное сопровождение вкл", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842584, "OperatingSystem.ID_IP_NAVI_DISTANCE", "Дистанция навигации IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842585, "OperatingSystem.ID_AP_NAVI_NUMBER", "Номер навигации", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842586, "OperatingSystem.ID_AP_NAVI_NUMBER_V2", "Номер навигации V2", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842587, "OperatingSystem.ID_AP_NAVI_RAMP_SLOPE_FAR_VALUE", "Дальнее значение уклона рампы", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842588, "OperatingSystem.ID_AP_NAVI_RAMP_SLOPE_INFO", "Информация об уклоне рампы", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842589, "OperatingSystem.ID_AP_NAVI_RAMP2_DISTANCE", "Дистанция до рампы 2", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842590, "OperatingSystem.ID_AP_NAVI_ROAD_CURVATURE", "Кривизна дороги", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842591, "OperatingSystem.ID_AP_NAVI_ROAD_CURVATURE_FAR_VALUE", "Дальнее значение кривизны дороги", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842592, "OperatingSystem.ID_AP_NAVI_SPEED_LIMIT_DISTANCE", "Дистанция до знака ограничения", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842593, "OperatingSystem.ID_AP_NAVI_SPEED_LIMIT_TYPE", "Тип ограничения скорости", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842594, "OperatingSystem.ID_AP_NAVI_SPEED_LIMIT_UNITS", "Единицы ограничения скорости", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842595, "OperatingSystem.ID_AP_NAVI_SPEED_LIMIT_VALUE", "Значение ограничения скорости", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842596, "ID_AP_NAVI_SPEEDLIMIT_SIGN_ON", "Признак включения знака ограничения скорости навигации", "CarAdasManager")); }
    static { ALL.add(new Entry(557842597, "OperatingSystem.ID_AP_NAVI_STATE", "Состояние навигации", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842598, "OperatingSystem.ID_AP_NAVI_TUNNEL_DISTANCE", "Дистанция до туннеля", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842599, "OperatingSystem.ID_AP_NAVI_TUNNEL_LENGTH", "Длина туннеля", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842624, "OperatingSystem.ID_AP_DRIVE_MODE_SET_STATUS", "Статус настройки режима вождения", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557842626, "OperatingSystem.ID_AP_NAVI_RAMP_INFO", "Информация о рампе", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557844033, "ID_FAULT_BCM_CODE", "Код ошибки BCM", "CarEcuManager")); }
    static { ALL.add(new Entry(557844034, "ID_FAULT_HVAC_CODE", "Код ошибки HVAC", "CarEcuManager")); }
    static { ALL.add(new Entry(557844832, "ID_BODY_DOOR_AUDIOWARNING_ON", "Звуковое предупреждение двери вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844833, "ID_BODY_DOOR_AUTO_IGNOFF_UNLOCK_ON", "Авторазблокировка при выключении зажигания", "CarCabinManager")); }
    static { ALL.add(new Entry(557844834, "ID_BODY_DOOR_AUTO_SPEEKLOCK_ON", "Автоблокировка по скорости вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844835, "ID_BODY_DOOR_LEAVE_AUTO_LOCK_STATE", "Состояние автоблокировки при уходе", "CarCabinManager")); }
    static { ALL.add(new Entry(557844836, "ID_BODY_DOOR_LOCK_STATE", "Состояние замка двери", "CarCabinManager")); }
    static { ALL.add(new Entry(557844837, "ID_BODY_DOOR_OPEN_LOCK_PROTECT_ON", "Защита от блокировки при открытии", "CarCabinManager")); }
    static { ALL.add(new Entry(557844838, "ID_BODY_DOOR_REMOTE_LOCK_REQ", "Запрос удалённой блокировки", "CarCabinManager")); }
    static { ALL.add(new Entry(557844839, "ID_BODY_DOOR_RKE_UNLOCKDOOR_MODE", "Режим разблокировки RKE", "CarCabinManager")); }
    static { ALL.add(new Entry(557844840, "ID_BODY_DOOR_SMART_TRUNKULOCK_ON", "Умная блокировка багажника вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844841, "ID_BODY_DOOR_TWICE_LOCK_ON", "Двойная блокировка вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844842, "ID_BODY_DOOR_UNLOCK_STATE", "Состояние разблокировки двери", "CarCabinManager")); }
    static { ALL.add(new Entry(557844843, "ID_BODY_DOOR_WELCOME_UNLOCK_ON", "Приветственная разблокировка вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844844, "ID_BODY_DOOR_FCW_OPEN_ON", "Открытие по FCW вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844845, "ID_BODY_DOOR_TRUNK_DOOR_STATE", "Состояние багажника", "CarCabinManager")); }
    static { ALL.add(new Entry(557844880, "ID_BODY_WINDOW_LOCK_AUTO_UP_ON", "Автоподъём при блокировке вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844881, "ID_BODY_WINDOW_REAR_WIPER_ON", "Задний дворник вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844882, "ID_BODY_WINDOW_SUNROOF_STATE", "Состояние люка", "CarCabinManager")); }
    static { ALL.add(new Entry(557844883, "ID_BODY_WINDOW_SUNROOFRAIN_DETECTClOSE_ON", "Закрытие люка по дождю вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844884, "ID_BODY_WINDOW_SUNSHADE_STATE", "Состояние шторки люка", "CarCabinManager")); }
    static { ALL.add(new Entry(557844928, "ID_BODY_MIRROR_AUTOFOLD_ON", "Автоскладывание зеркал вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844929, "ID_BODY_MIRROR_REAR_BACK_ASSISTANCE_ON", "Помощь заднего хода по зеркалам вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844976, "ID_BODY_SEAT_DSM_MEMORY_REQ", "Запрос памяти DSM сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(557844977, "ID_BODY_SEAT_EASY_ENTRY_ON", "Лёгкая посадка вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557844978, "ID_BODY_SEAT_REAR_BELT_WARNING_ON", "Предупреждение задних ремней вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845024, "ID_BODY_LIGHT_ATMO_ASSOCIATE_DRIVING_STATE", "Атмосферная подсветка: ассоциация с вождением", "CarCabinManager")); }
    static { ALL.add(new Entry(557845025, "ID_BODY_LIGHT_ATMO_AUTO_ADJUST_ON", "Атмосферная подсветка: автоподстройка вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845026, "ID_BODY_LIGHT_ATMO_BRIGHT_LEVEL", "Атмосферная подсветка: уровень яркости", "CarCabinManager")); }
    static { ALL.add(new Entry(557845027, "ID_BODY_LIGHT_ATMO_COLOR_STATE", "Атмосферная подсветка: состояние цвета", "CarCabinManager")); }
    static { ALL.add(new Entry(557845028, "ID_BODY_LIGHT_DAY_NIGHT_ON", "Дневной/ночной режим вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845029, "ID_BODY_LIGHT_ATMO_ON", "Атмосферная подсветка вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845030, "ID_BODY_LIGHT_DIMMER_LEVEL", "Уровень диммера", "CarCabinManager")); }
    static { ALL.add(new Entry(557845031, "ID_BODY_LIGHT_DOME_ON", "Плафон вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845032, "ID_BODY_LIGHT_DOOR_ON", "Подсветка дверей вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845033, "ID_BODY_LIGHT_FOLLOWME_HOME_STATE", "Состояние follow-me-home", "CarCabinManager")); }
    static { ALL.add(new Entry(557845034, "ID_BODY_LIGHT_HEAD_AUTO_ON", "Автоматические фары вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845035, "ID_BODY_LIGHT_HEAD_HEIGHT_STATE", "Состояние высоты фар", "CarCabinManager")); }
    static { ALL.add(new Entry(557845036, "ID_BODY_LIGHT_HMAENABLE_ON", "HMA (автодальний) вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845037, "ID_BODY_LIGHT_LANE_CHANGE_TURN_STATE", "Состояние поворотника при перестроении", "CarCabinManager")); }
    static { ALL.add(new Entry(557845039, "ID_BODY_LIGHT_REALTIME_ON", "Подсветка реального времени вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845040, "ID_BODY_LIGHT_SMART_UNLOCK_ON", "Умная разблокировка вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845041, "ID_BODY_LIGHT_SMART_WELCOMELIGHT_ON", "Умная приветственная подсветка вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845042, "ID_BODY_LIGHT_WELCOME_MODE", "Режим приветственной подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(557845043, "ID_BODY_LIGHT_WIDTHLAMP_ON", "Подсветка ширины вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845044, "ID_BODY_LIGHT_WIDTHLAMP_SW", "Переключатель подсветки ширины", "CarCabinManager")); }
    static { ALL.add(new Entry(557845045, "ID_BODY_TURN_LEFT_SIGNAL_STATE", "Состояние левого поворотника", "CarCabinManager")); }
    static { ALL.add(new Entry(557845046, "ID_BODY_TURN_LEFT_SIGNAL_SWITCH", "Переключатель левого поворотника", "CarCabinManager")); }
    static { ALL.add(new Entry(557845047, "ID_BODY_TURN_RIGHT_SIGNAL_STATE", "Состояние правого поворотника", "CarCabinManager")); }
    static { ALL.add(new Entry(557845048, "ID_BODY_TURN_RIGHT_SIGNAL_SWITCH", "Переключатель правого поворотника", "CarCabinManager")); }
    static { ALL.add(new Entry(557845120, "SENSOR_BODY_BATTERY_BCN_LEVEL", "Уровень батареи BCN", "CarSensorManager")); }
    static { ALL.add(new Entry(557845121, "SENSOR_BODY_BATTERY_REMAINING_INFO", "Остаток заряда батареи", "CarSensorManager")); }
    static { ALL.add(new Entry(557845122, "SENSOR_BODY_BATTERY_U_BATT_INFO", "Напряжение батареи", "CarSensorManager")); }
    static { ALL.add(new Entry(557845123, "SENSOR_BODY_ENGINE_OIL_REMAINING_INFO", "Остаток масла двигателя", "CarSensorManager")); }
    static { ALL.add(new Entry(557845216, "ID_BODY_CONTROL_PANEL_VOLUME_ADJUST_DIRECTION", "Направление регулировки громкости на панели", "CarCabinManager")); }
    static { ALL.add(new Entry(557845217, "ID_BODY_CONTROL_PANEL_VOLUMEL_ADJUST_LEVEL", "Уровень регулировки громкости на панели", "CarCabinManager")); }
    static { ALL.add(new Entry(557845218, "ID_BODY_STEERING_WHEEL_CUSTOME_STATE", "Состояние кастомизации руля", "CarCabinManager")); }
    static { ALL.add(new Entry(557845220, "ID_BODY_WIRELESS_CHARGING_ON", "Беспроводная зарядка вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557845221, "SENSOR_TYPE_BODY_STEERING_WHEEL_STEERING_ANGLE", "Угол поворота руля", "CarSensorManager")); }
    static { ALL.add(new Entry(557845222, "SENSOR_TYPE_BODY_STEERING_WHEEL_STEERING_ANGLE_SPEED", "Скорость поворота руля", "CarSensorManager")); }
    static { ALL.add(new Entry(557845632, "InstrumentPanel.ID_IP_DISPLAY_REQ", "Запрос отображения IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845633, "InstrumentPanel.ID_IP_DISPLAY_MODE_SET", "Установка режима отображения IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845634, "InstrumentPanel.ID_IP_DISPLAY_THEME_STATE", "Состояние темы отображения IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845635, "InstrumentPanel.ID_IP_NAVI_STATE", "Состояние навигации IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845636, "InstrumentPanel.ID_IP_REQ_SCREENSHOTS_REQ", "Запрос скриншота IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845640, "InstrumentPanel.ID_IP_VOLUME_LEVEL", "Уровень громкости IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845641, "InstrumentPanel.ID_IP_VOLUME_TYPE", "Тип громкости IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845642, "InstrumentPanel.ID_IP_DRIVER_TIRED_STATUS", "Статус усталости водителя", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845643, "InstrumentPanel.ID_IP_DISTRACTION_WARNING", "Предупреждение об отвлечении", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845644, "InstrumentPanel.ID_IP_ADAPTIVE_DIMMING_LEVEL", "Уровень адаптивного диммирования", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845645, "InstrumentPanel.ID_IP_LCM_DIMMER_LEVEL", "Уровень диммера LCM", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557845646, "InstrumentPanel.ID_IP_DISPLAY_MODE", "Режим отображения IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557846432, "ID_DRIVE_ENGINE_POWER_MODE", "Режим мощности двигателя", "CarCabinManager")); }
    static { ALL.add(new Entry(557846433, "ID_DRIVE_ENGINE_START_ON", "Запуск двигателя вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557846434, "ID_DRIVE_ENGINE_STOP_START_ON", "Система старт-стоп вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557846435, "SENSOR_TYPE_DRIVE_ENGINE_STATUS", "Статус двигателя", "CarSensorManager")); }
    static { ALL.add(new Entry(557846528, "ID_DRIVE_ESC_ON", "ESC вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557846529, "ID_DRIVE_GEAR_SHIFT_POSTION_VALID_STATE", "Валидность позиции переключения передач", "CarCabinManager")); }
    static { ALL.add(new Entry(557846530, "ID_DRIVE_MODE_MEMORY_ON", "Память режима вождения вкл", "CarCabinManager")); }
    static { ALL.add(new Entry(557846531, "ID_DRIVE_RADAR_FRONT_ACTIVE_ON", "Передний радар активен", "CarCabinManager")); }
    static { ALL.add(new Entry(557846532, "ID_DRIVE_SWC_EPS_MODE", "Режим SWC EPS", "CarCabinManager")); }
    static { ALL.add(new Entry(557846533, "ID_DRIVE_VEH_MODE", "Режим автомобиля", "CarCabinManager")); }
    static { ALL.add(new Entry(557847232, "APA5.ID_ADAS_APA_ACTIVE_ON", "APA5: активность автоматической парковки", "CarAdasManager")); }
    static { ALL.add(new Entry(557847233, "APA5.ID_ADAS_APA_ASP_REMIND_ON", "APA5: напоминание ASP", "CarAdasManager")); }
    static { ALL.add(new Entry(557847234, "APA5.ID_ADAS_APA_BSD_LCA_ON", "APA5: контроль слепых зон / помощи при перестроении", "CarAdasManager")); }
    static { ALL.add(new Entry(557847235, "APA5.ID_ADAS_APA_DYNAMIC_SLOT_NOTICE", "APA5: уведомление о динамическом слоте парковки", "CarAdasManager")); }
    static { ALL.add(new Entry(557847236, "APA5.ID_ADAS_APA_FUNCTION_ON_OFF_STATE", "APA5: состояние вкл/выкл функции", "CarAdasManager")); }
    static { ALL.add(new Entry(557847237, "APA5.ID_ADAS_APA_MODE", "APA5: режим парковки", "CarAdasManager")); }
    static { ALL.add(new Entry(557847238, "APA5.ID_ADAS_APA_OBSTACLE_SALF_DISTANCE", "APA5: дистанция до препятствия (self)", "CarAdasManager")); }
    static { ALL.add(new Entry(557847239, "APA5.ID_ADAS_APA_PARK_NOTICE_INFO", "APA5: информация уведомления о парковке", "CarAdasManager")); }
    static { ALL.add(new Entry(557847240, "APA5.ID_ADAS_APA_PARKING_CONFIRM_STATE", "APA5: состояние подтверждения парковки", "CarAdasManager")); }
    static { ALL.add(new Entry(557847241, "APA5.ID_ADAS_APA_PARKING_PERCENTAGE_INFO", "APA5: процент выполнения парковки", "CarAdasManager")); }
    static { ALL.add(new Entry(557847242, "APA5.ID_ADAS_APA_PARKING_RESUME_STATE", "APA5: состояние возобновления парковки", "CarAdasManager")); }
    static { ALL.add(new Entry(557847244, "APA5.ID_ADAS_APA_REMOTE_DISTANCE", "APA5: дистанция удалённого управления", "CarAdasManager")); }
    static { ALL.add(new Entry(557847245, "APA5.ID_ADAS_APA_SLOT_DISTANCE", "APA5: дистанция до слота", "CarAdasManager")); }
    static { ALL.add(new Entry(557847246, "APA5.ID_ADAS_APA_SLOT_NOTICE_INFO", "APA5: уведомление о слоте", "CarAdasManager")); }
    static { ALL.add(new Entry(557847248, "APA5.ID_ADAS_APA_SLOT_USER_STATE", "APA5: состояние пользователя по слоту", "CarAdasManager")); }
    static { ALL.add(new Entry(557847253, "APA5.ID_ADAS_APA_LCDA_SYSTEM_STATUS", "APA5: статус системы LCDA", "CarAdasManager")); }
    static { ALL.add(new Entry(557847262, "APA5.ID_APA_SLOT_NUM_AND_SELECT", "APA5: номер и выбор слота", "CarAdasManager")); }
    static { ALL.add(new Entry(557847263, "APA5.ID_APA_ACTIVE_FOR_VOICE", "APA5: активация голосом", "CarAdasManager")); }
    static { ALL.add(new Entry(557847265, "APA5.ID_APA_PARKING_MODE_SELECT", "APA5: выбор режима парковки", "CarAdasManager")); }
    static { ALL.add(new Entry(557847266, "APA5.ID_APA_BUTTON_PRESS", "APA5: нажатие кнопки APA", "CarAdasManager")); }
    static { ALL.add(new Entry(557847267, "APA5.ID_APA_INDICATION", "APA5: индикация", "CarAdasManager")); }
    static { ALL.add(new Entry(557847268, "APA5.ID_APA_ACTIVATION_STATUS", "APA5: статус активации", "CarAdasManager")); }
    static { ALL.add(new Entry(557847269, "APA5.ID_APA_LAEB_NOTICE", "APA5: уведомление LAEB", "CarAdasManager")); }
    static { ALL.add(new Entry(557847270, "APA5.ID_APA_PARKING_MODE_AVAILABLE_STS", "APA5: доступность режима парковки", "CarAdasManager")); }
    static { ALL.add(new Entry(557847271, "APA5.ID_APA_SYSTEM_FAILURE_FLAG", "APA5: флаг отказа системы", "CarAdasManager")); }
    static { ALL.add(new Entry(557847280, "ID_ADAS_HDC_CONTROL_ON", "HDC: управление включено", "CarAdasManager")); }
    static { ALL.add(new Entry(557847328, "ID_ADAS_ACC_AUTOBRAKE_ON", "ACC: автоторможение вкл", "CarAdasManager")); }
    static { ALL.add(new Entry(557847329, "ID_ADAS_ACC_CRUISE_MODE", "ACC: режим круиза", "CarAdasManager")); }
    static { ALL.add(new Entry(557847330, "ID_ADAS_ACC_FCW_WARN_STATE", "ACC: состояние предупреждения FCW", "CarAdasManager")); }
    static { ALL.add(new Entry(557847331, "ID_ADAS_ACC_ISA_ON", "ACC: интеллектуальный ассистент скорости (ISA)", "CarAdasManager")); }
    static { ALL.add(new Entry(557847332, "ID_ADAS_ACC_OBJENABLE_ON", "ACC: разрешение по объекту", "CarAdasManager")); }
    static { ALL.add(new Entry(557847333, "ID_ADAS_ACC_PARALLEL_LINE_ASSIST_MODE", "ACC: режим помощи по параллельной линии", "CarAdasManager")); }
    static { ALL.add(new Entry(557847334, "ID_ADAS_ACC_SPEED_VALUE", "ACC: значение скорости", "CarAdasManager")); }
    static { ALL.add(new Entry(557847335, "ID_ADAS_ACC_WORK_MODE", "ACC: рабочий режим", "CarAdasManager")); }
    static { ALL.add(new Entry(557847336, "ID_DRIVE_ACC_FCW_OVERSPEED_INFO", "ACC: информация о превышении скорости FCW", "CarAdasManager")); }
    static { ALL.add(new Entry(557847337, "ID_ADAS_ACC_FCW_OVERSPEED_ON", "ACC: предупреждение о превышении скорости вкл", "CarAdasManager")); }
    static { ALL.add(new Entry(557847338, "ID_ADAS_ACC_FCW_OVERSPEED_SOUND_ON", "ACC: звук предупреждения о превышении", "CarAdasManager")); }
    static { ALL.add(new Entry(557847339, "ID_ADAS_ACC_FCW_REAR_COLLISION_ON", "ACC: предупреждение о заднем столкновении", "CarAdasManager")); }
    static { ALL.add(new Entry(557847340, "ID_ADAS_ACC_LDW_LAS_MODE", "ACC: режим LDW/LAS (удержание полосы)", "CarAdasManager")); }
    static { ALL.add(new Entry(557847341, "ID_ADAS_ACC_PCW_FRONT_LOWSPEED_PEDESTRIAN_ON", "ACC: предупреждение о пешеходе на низкой скорости", "CarAdasManager")); }
    static { ALL.add(new Entry(557847342, "ID_ADAS_ACC_ULS_FKP_ON", "ACC: ULS/FKP вкл", "CarAdasManager")); }
    static { ALL.add(new Entry(557847343, "ID_ADAS_ACC_REVERSING_ON", "ACC: реверс вкл", "CarAdasManager")); }
    static { ALL.add(new Entry(557847424, "ID_ADAS_LAS_LDW_SHAKELEV_STATE", "LAS/LDW: уровень вибрации", "CarAdasManager")); }
    static { ALL.add(new Entry(557847425, "ID_ADAS_LAS_WARNINGMODE_STATE", "LAS: режим предупреждения", "CarAdasManager")); }
    static { ALL.add(new Entry(557848024, "ID_DRIVE_LAS_FATIGUE_MONITOR_ON", "LAS: мониторинг усталости вкл", "CarAdasManager")); }
    static { ALL.add(new Entry(557848025, "ID_DRIVE_LAEB_ON", "LAEB вкл", "CarAdasManager")); }
    static { ALL.add(new Entry(557848027, "ID_ADAS_KEY_VEH_RELEVANCE_STATE", "ADAS: состояние релевантности ключа/авто", "CarAdasManager")); }
    static { ALL.add(new Entry(557848028, "ID_ADAS_KEY_VEH_NUMBER_INFO", "ADAS: информация о номере ключа/авто", "CarAdasManager")); }
    static { ALL.add(new Entry(557848029, "ID_ADAS_BLIND_AREA_DETECTION_ON", "ADAS: обнаружение слепых зон вкл", "CarAdasManager")); }
    static { ALL.add(new Entry(557848030, "ID_ADAS_KEY_DETECTED_STATE", "ADAS: состояние обнаружения ключа", "CarAdasManager")); }
    static { ALL.add(new Entry(557848031, "ID_ADAS_IACC_LAS_ON", "IACC/LAS вкл", "CarAdasManager")); }
    static { ALL.add(new Entry(557848032, "ID_VENDOR_AUDIO_MODE_REQ", "Запрос аудио-режима", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848033, "ID_VENDOR_BCALL_REQ", "Запрос BCALL", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848034, "ID_VENDOR_BCALL_STATE", "Состояние BCALL", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848035, "ID_VENDOR_BLE_USER_ID_INFO", "Информация о BLE USER ID", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848036, "ID_VENDOR_DRIVER_ID_INFO", "Информация об ID водителя", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848037, "ID_VENDOR_ECALL_STATE", "Состояние ECALL", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848038, "ID_VENDOR_CAR_FACTORY_RESET", "Сброс автомобиля к заводским настройкам", "CarCabinManager")); }
    static { ALL.add(new Entry(557848039, "ID_VENDOR_LIGHT_MUSIC_ON", "Светомузыка вкл", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848040, "ID_VENDOR_LIGHT_MUSIC_MODE_SELECT_STATE", "Состояние выбора режима светомузыки", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848041, "ID_VENDOR_DISPLAY_PCPD_SCREEN_MODE", "Режим экрана PCPD", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848046, "557848046", "ID без токена (MCU версия) / 557848046", "CarMcuManager")); }
    static { ALL.add(new Entry(557848050, "ID_VENDOR_UPDATE_BCM_CANCEL_SET", "Отмена обновления BCM", "CarEcuManager")); }
    static { ALL.add(new Entry(557848055, "ID_VENDOR_UPDATE_HVAC_CANCEL_SET", "Отмена обновления HVAC", "CarEcuManager")); }
    static { ALL.add(new Entry(557848060, "ID_VENDOR_UPDATE_MCU_CANCEL_SET", "Отмена обновления MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557848063, "ID_VENDOR_UPDATE_MFD_CANCEL_SET", "Отмена обновления MFD", "CarMfdManager")); }
    static { ALL.add(new Entry(557848066, "ID_VENDPR_LIGHT_MUSIC_PLAY_SETBACK_STATE", "Состояние отката светомузыки", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848067, "ID_VENDOR_UPDATE_MCU_RESTART_ECU_REQ", "Запрос перезапуска ECU при обновлении MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557848071, "ID_MCU_HOLD_ON_NETWORK", "Удержание сети MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557848829, "ID_AP_USER_STATE", "Состояние пользователя AP", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557848832, "ID_HVAC_ACTIVE_VENTILATION_ON", "Активная вентиляция вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(557848833, "ID_HVAC_AIR_DRYIONG_ON", "Сушка воздуха вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(557848836, "ID_HVAC_AIR_QUALITY_RATING_INNER", "Качество воздуха внутри", "CarHvacManager")); }
    static { ALL.add(new Entry(557848837, "ID_HVAC_AQS_MODE_ON", "Режим AQS вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(557848838, "ID_HVAC_COMFORT_MODE", "Комфортный режим HVAC", "CarHvacManager")); }
    static { ALL.add(new Entry(557848839, "ID_HVAC_DISPLAY_REQ", "Запрос отображения HVAC", "CarHvacManager")); }
    static { ALL.add(new Entry(557848841, "ID_HVAC_ION_GENERATOR_ON", "Ионизатор вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(557848844, "ID_HVAC_TIMING_VENTILATION_MODE", "Режим вентиляции по таймеру", "CarHvacManager")); }
    static { ALL.add(new Entry(557848845, "ID_HVAC_VENTILATION_USER_DEFINED_SETTING_AFTERNOON", "Вентиляция: день", "CarHvacManager")); }
    static { ALL.add(new Entry(557848846, "ID_HVAC_VENTILATION_USER_DEFINED_SETTING_EVENING", "Вентиляция: вечер", "CarHvacManager")); }
    static { ALL.add(new Entry(557848847, "ID_HVAC_VENTILATION_USER_DEFINED_SETTING_MORNING", "Вентиляция: утро", "CarHvacManager")); }
    static { ALL.add(new Entry(557848849, "ID_HVAC_WINDOW_VENTILATION_ON", "Вентиляция окон вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(557848851, "ID_HVAC_DUAL_STATE", "Состояние двойной зоны", "CarHvacManager")); }
    static { ALL.add(new Entry(557848853, "ID_HVAC_SCENE_MODE_CTL_ON", "Управление сценарным режимом вкл", "CarHvacManager")); }
    static { ALL.add(new Entry(557848854, "ID_HVAC_SCENE_MODE_ACT", "Активный сценарный режим", "CarHvacManager")); }
    static { ALL.add(new Entry(557848855, "ID_HVAC_SCENE_MODE_REQ", "Запрос сценарного режима", "CarHvacManager")); }
    static { ALL.add(new Entry(557848856, "ID_HVAC_SCENE_MODE_FEEDBACK", "Обратная связь сценарного режима", "CarHvacManager")); }
    static { ALL.add(new Entry(557848857, "ID_HVAC_CONTROL_MODE", "Режим управления HVAC", "CarHvacManager")); }
    static { ALL.add(new Entry(557848859, "ID_HVAC_WAKE_REQ", "Запрос пробуждения HVAC", "CarHvacManager")); }
    static { ALL.add(new Entry(557854723, "ID_VENDOR_CERTIFICATE_SET", "Установка сертификата", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557854730, "ID_VENDOR_SAVE_SE_MODE_SELECT", "Выбор режима сохранения SE", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557854731, "ID_VENDOR_SAVE_SE_WORK_STATUS", "Рабочий статус SE", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557854732, "ID_VENDOR_SAVE_SIGN_STATUS", "Статус подписи", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557855232, "SENSOR_TYPE_ENGINE_COOLAN_TEMPERATURE", "Температура охлаждающей жидкости", "CarSensorManager")); }
    static { ALL.add(new Entry(557855233, "SENSOR_TYPE_RAIN_FALL_LEVEL", "Уровень дождя", "CarSensorManager")); }
    static { ALL.add(new Entry(557855744, "ID_ADAS_IACC_WORK_MODE", "IACC: рабочий режим", "CarAdasManager")); }
    static { ALL.add(new Entry(557855745, "ID_ADAS_INTERACTIVE_VOICE_MODE", "ADAS: интерактивный голосовой режим", "CarAdasManager")); }
    static { ALL.add(new Entry(557855746, "APA5.ID_APA_APA_ON_OFF", "APA5: вкл/выкл APA", "CarAdasManager")); }
    static { ALL.add(new Entry(557855747, "ID_ADAS_INTERACTIVE_SWITCH", "ADAS: интерактивный переключатель", "CarAdasManager")); }
    static { ALL.add(new Entry(557855748, "ID_ADAS_ACC_IACCHWA_MODE", "ACC: режим IACCHWA", "CarAdasManager")); }
    static { ALL.add(new Entry(557855751, "ID_BODY_LIGHT_ATMO_SCENE_MODE_FEEDBACK", "Обратная связь сценарного режима атмосферной подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(557855752, "ID_BODY_LIGHT_ATMO_COLOR_CTR", "Управление цветом атмосферной подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(557855753, "ID_BODY_LIGHT_ATMO_BRIGHTNESS_CTR", "Управление яркостью атмосферной подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(557855754, "ID_MCU_VIDEO_STATUS", "Статус видео MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557855755, "ID_ADAS_MAP_DATA", "ADAS: данные карты", "CarAdasManager")); }
    static { ALL.add(new Entry(557855756, "ID_ADAS_ACC_FCW_WARN_SWITCH", "ACC: переключатель предупреждения FCW", "CarAdasManager")); }
    static { ALL.add(new Entry(557855757, "ID_ADAS_ACC_FCW_WARN_SENSITIVITY", "ACC: чувствительность предупреждения FCW", "CarAdasManager")); }
    static { ALL.add(new Entry(557855758, "ID_ADAS_ACC_ELK_SWITCH", "ACC: переключатель ELK", "CarAdasManager")); }
    static { ALL.add(new Entry(557855759, "InstrumentPanel.ID_IP_MESSAGE_ALERT_SOUND", "Звук предупреждения сообщения IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855760, "InstrumentPanel.ID_IP_WELCOME_SOUND", "Приветственный звук IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855761, "InstrumentPanel.ID_IP_ALARM_SOUND", "Звук тревоги IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855762, "HVAC_AUTO_DEFOG_SWITCH", "Переключатель авто-антизапотевания", "CarHvacManager")); }
    static { ALL.add(new Entry(557855763, "ID_BODY_WINDOW_AERATION_SET", "Настройка проветривания окон", "CarCabinManager")); }
    static { ALL.add(new Entry(557855764, "ID_ADAS_UDLC_SWITCH", "ADAS: переключатель UDLC", "CarAdasManager")); }
    static { ALL.add(new Entry(557855765, "ID_ADAS_IRLC_SWITCH", "ADAS: переключатель IRLC", "CarAdasManager")); }
    static { ALL.add(new Entry(557855766, "ID_ADAS_TJP_SWITCH", "ADAS: переключатель TJP (пробочный ассистент)", "CarAdasManager")); }
    static { ALL.add(new Entry(557855767, "ID_ADAS_TLAE_SWITCH", "ADAS: переключатель TLAE", "CarAdasManager")); }
    static { ALL.add(new Entry(557855768, "ID_ADAS_FCTA_SWITCH", "ADAS: переключатель FCTA", "CarAdasManager")); }
    static { ALL.add(new Entry(557855769, "ID_ADAS_RCTB_SWITCH", "ADAS: переключатель RCTB", "CarAdasManager")); }
    static { ALL.add(new Entry(557855770, "ID_ADAS_FCTB_SWITCH", "ADAS: переключатель FCTB", "CarAdasManager")); }
    static { ALL.add(new Entry(557855772, "ID_VENDOR_LOCAL_TIME_SYSTEM", "Системное локальное время", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557855775, "ID_ADAS_LCATTC_SETTING", "ADAS: настройка LCATTC", "CarAdasManager")); }
    static { ALL.add(new Entry(557855777, "ID_ADAS_LCDAL_RCW_SOUND_ENABLE", "ADAS: звук RCW LCDAL", "CarAdasManager")); }
    static { ALL.add(new Entry(557855778, "ID_DRIVE_EPS_TORQ_SYN_SET", "Настройка синхронизации момента EPS", "CarCabinManager")); }
    static { ALL.add(new Entry(557855779, "ID_BODY_LIGHT_WELCOME_LIGHT_MODE", "Режим приветственной подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(557855780, "SENSOR_TYPE_BCM_SOC_DATA", "Данные SoC BCM", "CarSensorManager")); }
    static { ALL.add(new Entry(557855781, "ID_BODY_AMP_ALARM_STYLE_SET", "Настройка стиля тревоги усилителя", "CarCabinManager")); }
    static { ALL.add(new Entry(557855782, "ID_BODY_ALARM_VOLUME_SET", "Настройка громкости тревоги", "CarCabinManager")); }
    static { ALL.add(new Entry(557855783, "ID_DVR_TBOX_REMOTE_DIS_REQ", "Запрос удалённого отключения DVR TBOX", "CarDvrManager")); }
    static { ALL.add(new Entry(557855788, "APA5.ID_APA_LSC_ACTION", "APA5: действие LSC", "CarAdasManager")); }
    static { ALL.add(new Entry(557855790, "ID_BODY_SMART_LOCK_SET", "Настройка умной блокировки", "CarCabinManager")); }
    static { ALL.add(new Entry(557855792, "ID_ADAS_EMERGENCY_RECORD_REQ", "ADAS: запрос аварийной записи", "CarAdasManager")); }
    static { ALL.add(new Entry(557855796, "OperatingSystem.ID_IP_NAVI_TAG_NUM", "Номер тега навигации IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855797, "OperatingSystem.ID_IP_NEXT_CROSSING_DISTANCE", "Дистанция до следующего перекрёстка", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855801, "ID_BLIND_AREA_STATUS", "Статус слепой зоны", "CarDvrManager")); }
    static { ALL.add(new Entry(557855802, "ID_ADAS_LDW_SENSITIVE", "LDW: чувствительность", "CarAdasManager")); }
    static { ALL.add(new Entry(557855803, "APA5.ID_APA_CROSS_MODE_SELECT", "APA5: выбор перекрёстного режима", "CarAdasManager")); }
    static { ALL.add(new Entry(557855805, "ID_TBOX_AVM_DISPLAY_FORM", "Форма отображения AVM TBOX", "CarDvrManager")); }
    static { ALL.add(new Entry(557855806, "ID_APA_REMOTE_DISP_STS", "Статус удалённого отображения APA", "CarDvrManager")); }
    static { ALL.add(new Entry(557855807, "APA5.ID_APA_PARK_VOICE_IN_SET", "APA5: голосовая настройка парковки", "CarAdasManager")); }
    static { ALL.add(new Entry(557855808, "ID_DVR_PEPS_REMOTE_START_REQ", "Запрос удалённого старта PEPS DVR", "CarDvrManager")); }
    static { ALL.add(new Entry(557855811, "ID_BODY_INDIRECT_TPM_RESET", "Сброс непрямого TPMS", "CarCabinManager")); }
    static { ALL.add(new Entry(557855818, "InstrumentPanel.ID_IP_DIMMING_LEVEL", "Уровень диммирования IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855822, "ID_MCU_GPIO_POWE_STATUS", "Статус питания GPIO MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557855830, "ID_HVAC_FRONTWIND_SHIELD_WARM", "Обогрев лобового стекла", "CarHvacManager")); }
    static { ALL.add(new Entry(557855832, "ID_BODY_LIGHT_FTHROUTH_LAMP", "Лампа FTHROUTH", "CarCabinManager")); }
    static { ALL.add(new Entry(557855833, "ID_DRIVE_LAUNCH_CTRL_SET", "Управление стартом (launch control)", "CarAdasManager")); }
    static { ALL.add(new Entry(557855838, "ID_AVM_SPEED_PANORAMIC_SELECT", "Выбор панорамного обзора по скорости", "CarDvrManager")); }
    static { ALL.add(new Entry(557855839, "ID_AVM_RADS_SWITCH", "Переключатель RADS AVM", "CarDvrManager")); }
    static { ALL.add(new Entry(557855840, "ID_AVM_TRIGGER_METHOD", "Метод триггера AVM", "CarDvrManager")); }
    static { ALL.add(new Entry(557855841, "ID_ADAS_LANE_CHANGE_STYLE", "ADAS: стиль перестроения", "CarAdasManager")); }
    static { ALL.add(new Entry(557855842, "ID_BODY_CURRENT_MEDIA_INFO", "Информация о текущем медиа", "CarCabinManager")); }
    static { ALL.add(new Entry(557855843, "APA5.ID_APA_RADS_NOTICE", "APA5: уведомление RADS", "CarAdasManager")); }
    static { ALL.add(new Entry(557855845, "OperatingSystem.ID_IP_LVDS_SWITCH", "Переключатель LVDS", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855846, "OperatingSystem.ID_IP_NAVI_VOICE_CTRL_EVENT", "Событие голосового управления навигацией", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855847, "OperatingSystem.ID_IP_LVDS_DONE_EVENT", "Событие завершения LVDS", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855849, "OperatingSystem.ID_IP_NAVI_BACKGROUND", "Фон навигации IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855851, "ID_ADAS_VSAP_SET", "Настройка VSAP", "CarCabinManager")); }
    static { ALL.add(new Entry(557855852, "ID_PHEV_COAST_LEVEL_REQ", "Запрос уровня рекуперации PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(557855853, "ID_PHEV_CHRG_IMAX_LIMIT", "Лимит зарядного тока PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(557855854, "ID_PHEV_MAC_CHRG_SOC_SET", "Установка макс. SOC зарядки PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(557855855, "ID_PHEV_SAVE_TARGET_SOC", "Целевой SOC сохранения PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(557855860, "ID_PHEV_DRV_MODE", "Режим вождения PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(557855861, "ID_PHEV_SYS_EGY_FLOW", "Поток энергии системы PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(557855862, "OperatingSystem.ID_IP_FINISH_DISTANCE_PERCENT", "Процент оставшегося расстояния", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855865, "ID_OTA_UPDATE_STATE", "Состояние OTA-обновления", "CarMcuManager")); }
    static { ALL.add(new Entry(557855867, "ID_HVAC_REFRESH_MODE_FEEDBACK", "Обратная связь режима обновления", "CarHvacManager")); }
    static { ALL.add(new Entry(557855872, "ID_BODY_EXHAUST_VAL", "Значение выхлопа", "CarCabinManager")); }
    static { ALL.add(new Entry(557855875, "ID_ADAS_VSAP_MODE", "Режим VSAP", "CarCabinManager")); }
    static { ALL.add(new Entry(557855877, "ID_ADS_RACEMODE_SET", "ADS: настройка race mode", "CarAdasManager")); }
    static { ALL.add(new Entry(557855879, "ID_AVM_CAMERA_POWER_ON", "Питание камеры AVM вкл", "CarDvrManager")); }
    static { ALL.add(new Entry(557855880, "InstrumentPanel.ID_IP_RACEMODE_RECORD", "Запись race mode IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855885, "ID_MCU_SOC_REBOOT_REASON_REQ", "Запрос причины перезагрузки SoC", "CarMcuManager")); }
    static { ALL.add(new Entry(557855887, "ID_DRIVE_POWER_OUT_PUT", "Выходная мощность привода", "CarCabinManager")); }
    static { ALL.add(new Entry(557855888, "ID_ASP_AVAIABLE_STATUS", "ASP: статус доступности", "CarAdasManager")); }
    static { ALL.add(new Entry(557855889, "ID_BCM_T_BATT_DATA", "Данные T-BATT BCM", "CarSensorManager")); }
    static { ALL.add(new Entry(557855890, "ID_BODY_LIGHT_HU_MUSIC_STATES", "Состояние музыки HU для подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(557855891, "ID_BODY_LIGHT_BCM_MUSIC_BACK", "Музыкальный фон BCM подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(557855892, "ID_BL_MUSIC_PLAY_SIGNAL", "Сигнал воспроизведения музыки", "CarCabinManager")); }
    static { ALL.add(new Entry(557855893, "ID_BODY_MAS_MODE", "Режим MAS", "CarCabinManager")); }
    static { ALL.add(new Entry(557855894, "ID_BODY_MAS_STRE_LEVEL", "Уровень MAS", "CarCabinManager")); }
    static { ALL.add(new Entry(557855895, "ID_DSM_LIN_ERROR", "Ошибка LIN DSM", "CarCabinManager")); }
    static { ALL.add(new Entry(557855896, "ID_DSM_SYSTEM_ERROR", "Системная ошибка DSM", "CarCabinManager")); }
    static { ALL.add(new Entry(557855897, "ID_DSM_HARDWARE_ERROR", "Аппаратная ошибка DSM", "CarCabinManager")); }
    static { ALL.add(new Entry(557855898, "ID_BODY_MAS_ST_SWITCH", "Переключатель MAS", "CarCabinManager")); }
    static { ALL.add(new Entry(557855900, "ID_BCM_FRONT_WIPER_STATUS", "Статус переднего дворника BCM", "CarCabinManager")); }
    static { ALL.add(new Entry(557855901, "ID_BCM_SUNROOF_POS_DIRECTION", "Направление позиции люка BCM", "CarCabinManager")); }
    static { ALL.add(new Entry(557855902, "ID_BCM_HOOD_STATUS", "Статус капота", "CarSensorManager")); }
    static { ALL.add(new Entry(557855903, "ID_APA_HU_APA_ACTIVE", "APA: активность HU APA", "CarAdasManager")); }
    static { ALL.add(new Entry(557855904, "ID_APA_PARK_NOTICE_4", "APA: уведомление о парковке 4", "CarAdasManager")); }
    static { ALL.add(new Entry(557855906, "ID_PCU_BATT_HEAT_FUN_STS", "Статус функции подогрева батареи PCU", "CarCabinManager")); }
    static { ALL.add(new Entry(557855907, "ID_HU_SRCTRL_SET", "HU: настройка SRCTRL", "CarAdasManager")); }
    static { ALL.add(new Entry(557855908, "ID_GW_FBL_HAND_BREAK_STS", "Статус ручного тормоза GW", "CarSensorManager")); }
    static { ALL.add(new Entry(557855909, "ID_DSM_MAS_CLOSE_REMINDER", "Напоминание о закрытии MAS DSM", "CarCabinManager")); }
    static { ALL.add(new Entry(557855910, "ID_RAMP_AVM_SWITCH", "Переключатель RAMP AVM", "CarDvrManager")); }
    static { ALL.add(new Entry(557855913, "ID_ACC_VEHICLE_START_REMIND_STS", "Напоминание о запуске ACC", "CarSensorManager")); }
    static { ALL.add(new Entry(557855924, "SENSOR_TYPE_EV_REMAINING", "Остаток EV", "CarSensorManager")); }
    static { ALL.add(new Entry(557855925, "ID_AVM_MSG_FEEDBACK", "Обратная связь сообщения AVM", "CarDvrManager")); }
    static { ALL.add(new Entry(557855926, "ID_DRIVE_EPS_TORQ_MODE", "Режим момента EPS", "CarCabinManager")); }
    static { ALL.add(new Entry(557855929, "ID_PHEV_SYS_INF_DIS", "Отображение информации системы PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(557855943, "ID_BODY_MIRROR_FOLD_JK", "Складывание зеркал JK", "CarCabinManager")); }
    static { ALL.add(new Entry(557855959, "ID_IP_START_UPGRADE_REQ", "Запрос начала обновления IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855960, "ID_IP_REBOOT_REQ", "Запрос перезагрузки IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855961, "ID_IP_SWITCH_SLOT_REQ", "Запрос переключения слота", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855968, "ID_IP_RESTART_UPGRADE_REQ", "Запрос рестарта обновления", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855971, "ID_MCU_ECALL_VOLUME_MUTE_CTR", "Управление mute громкости eCall", "CarMcuManager")); }
    static { ALL.add(new Entry(557855975, "ID_SUBTOTAL_CLR_SW", "Переключатель сброса промежуточного итога", "CarCabinManager")); }
    static { ALL.add(new Entry(557855976, "ID_IP_DRV_CURRENT_DRIVING_MODE", "Текущий режим вождения", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855982, "ID_IP_CLUSTER_SELF_CHARGING_DISTANCE", "Дистанция самозарядки кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855992, "ID_IP_RESET_CHARGE_END_CLEAR_FLAG", "Сброс флага окончания зарядки", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855997, "ID_IP_SRS_FRONT_PSG_OCCUPANCY", "Занятость переднего пассажира SRS", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557855999, "ID_IP_FIT_INFO_PARTS_FIT", "Информация о комплектации", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557856007, "ID_BODY_MAS_TIME", "Время MAS", "CarCabinManager")); }
    static { ALL.add(new Entry(557856031, "ID_IP_FUEL_TANK_LET_OUT_STS", "Статус выпуска топливного бака", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557856045, "ID_IP_QDASH_ACC_FAIL", "Отказ QDash ACC", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557856047, "ID_IP_CLUSTER_OIL_PRE_HARD_LIN_STATUS", "Статус жёсткой линии масла кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557856048, "ID_BCM_REAR_WIPER_STATUS", "Статус заднего дворника BCM", "CarCabinManager")); }
    static { ALL.add(new Entry(557856054, "ID_IP_BCM_RLS_LIGHT_SWITCH_REASON", "Причина переключения света BCM RLS", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557856055, "ID_VENDOR_IPO_IMPORTANCE_TASK", "Важность задачи IPO", "CarCabinManager")); }
    static { ALL.add(new Entry(557856056, "ID_IP_DRV_REMIND_REQ", "Запрос напоминания водителю", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557856057, "ID_RAIN_FALL_LIGHT_LEVEL", "Уровень света дождя", "CarSensorManager")); }
    static { ALL.add(new Entry(557856058, "ID_IP_BCM_LIGHT_SENSOR", "Датчик света BCM", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557856059, "ID_BODY_SEAT_SET", "Настройка сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(557856065, "ID_HVAC_HOT_COLD_SET", "Настройка горячий/холодный", "CarHvacManager")); }
    static { ALL.add(new Entry(557856067, "ID_BODY_MAS_CR", "MAS CR", "CarCabinManager")); }
    static { ALL.add(new Entry(557856069, "APA5.ID_APA_PARK_SPACE_NUMBER", "APA5: номер парковочного места", "CarAdasManager")); }
    static { ALL.add(new Entry(557856074, "ID_VENDOR_BATTERY_BACKUP_GET", "Получение резервной батареи", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557856082, "ID_DRIVE_TARGET_CURISE_SPEED", "Целевая скорость круиза", "CarAdasManager")); }
    static { ALL.add(new Entry(557856083, "ID_PHEV_DC_CHRG_CNCTR_STS", "Статус DC-коннектора зарядки PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(557856085, "ID_MCU_SINGLE_CHANNEL_MUTE_SET", "Установка mute одиночного канала", "CarMcuManager")); }
    static { ALL.add(new Entry(557856086, "ID_PCU_CHRG_EXTEND_EDTE", "Расширенное время зарядки PCU", "CarCabinManager")); }
    static { ALL.add(new Entry(557858816, "ID_VENDOR_IPO_STATE", "Состояние IPO", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557858817, "ID_VENDOR_SET_ESSENTIAL_TASKSTATE", "Установка важного состояния задачи", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557858823, "ID_MCU_DSP_MIC_MODE", "Режим микрофона DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(557858824, "ID_MCU_DSP_MIC_GAIN_CTR", "Усиление микрофона DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(557858825, "ID_MCU_DSP_REF_GAIN_CTR", "Усиление референса DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(557903487, "557903487", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903488, "557903488", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903489, "557903489", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903490, "557903490", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903491, "557903491", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903492, "557903492", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903493, "557903493", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903494, "557903494", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903495, "557903495", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903497, "557903497", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903498, "557903498", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903499, "557903499", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903500, "557903500", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903501, "557903501", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903502, "557903502", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903503, "557903503", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903504, "557903504", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903505, "557903505", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903506, "557903506", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903507, "557903507", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903508, "557903508", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903509, "557903509", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903510, "557903510", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903511, "557903511", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903512, "557903512", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903513, "557903513", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903514, "557903514", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903515, "557903515", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903516, "557903516", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903517, "557903517", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903518, "557903518", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903519, "557903519", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903540, "557903540", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903541, "557903541", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903542, "557903542", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903543, "557903543", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903545, "557903545", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903546, "557903546", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903547, "557903547", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903548, "557903548", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903549, "557903549", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903550, "557903550", "ID без токена (AVM калибровка)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903551, "557903551", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903552, "557903552", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903553, "557903553", "ID без токена (прозрачная машина)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903557, "557903557", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903558, "557903558", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903559, "557903559", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903560, "557903560", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903566, "ID_AVM_RECORD_STATUS", "Статус записи AVM", "CarDvrManager")); }
    static { ALL.add(new Entry(557903573, "557903573", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903574, "557903574", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903576, "ID_AVM_DETECTION_REQUEST", "Запрос обнаружения AVM", "CarDvrManager")); }
    static { ALL.add(new Entry(557903600, "557903600", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903601, "557903601", "ID без токена (DVR SDK v1)", "CarDvrManager")); }
    static { ALL.add(new Entry(557903602, "ID_DVR_TBOX_REMOTE_DETECT_REQ", "Запрос удалённого обнаружения DVR TBOX", "CarDvrManager")); }
    static { ALL.add(new Entry(557903603, "ID_AVM_TOPLOOK_DOWN_SWITCH", "Переключатель вида сверху AVM", "CarDvrManager")); }
    static { ALL.add(new Entry(557903878, "ID_VENDOR_MCU_TIME_REQ", "Запрос времени MCU", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903879, "ID_VENDOR_AMPLIFIER_SWITCH_STATUS", "Статус переключателя усилителя", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903880, "ID_VENDOR_MCU_RESTART_REQ", "Запрос перезапуска MCU", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903881, "ID_VENDOR_POWER_ON_NOTICE", "Уведомление о включении питания", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903886, "ID_VENDOR_ICCID_REQ", "Запрос ICCID", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903887, "ID_VENDOR_TUID_REQ", "Запрос TUID", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903922, "ID_VENDOR_HW_VERSION_REQ", "Запрос HW-версии", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903924, "ID_VENDOR_IMEI_REQ", "Запрос IMEI", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903926, "ID_BODY_WINDOW_SUNROOF_CONTROL", "Управление люком", "CarCabinManager")); }
    static { ALL.add(new Entry(557903927, "ID_BODY_WINDOW_SUNSHADE_SET", "Настройка шторки люка", "CarCabinManager")); }
    static { ALL.add(new Entry(557903936, "ID_VENDOR_SECRET_REQ", "Запрос секрета", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903946, "ID_VENDOR_OFF_LINE_REQ", "Запрос офлайн-режима", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903953, "ID_VENDOR_TBOX_VERSION_REQ", "Запрос версии TBOX", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903955, "ID_VENDOR_TBOX_FW_VERSION_REQ", "Запрос версии прошивки TBOX", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903957, "SENSOR_TYPE_REVERSE_SIGNAL", "Сигнал заднего хода", "CarSensorManager")); }
    static { ALL.add(new Entry(557903968, "ID_SOC_POWER_OFF_SIGN", "Признак выключения SoC", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903969, "ID_SOC_SLEEP_SIGN", "Признак сна SoC", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903970, "ID_SCREEN_BACKLIGHT_TOUCH_SWITCH", "Переключатель подсветки/тача экрана", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903971, "SENSOR_TYPE_CAR_VOLTAGE_STATUS", "Статус напряжения автомобиля", "CarSensorManager")); }
    static { ALL.add(new Entry(557903972, "ID_BODY_WINDOW_SUNROOT_POS_DIRECTION", "Направление позиции люка", "CarCabinManager")); }
    static { ALL.add(new Entry(557903974, "ID_SCREEN_LIGHT_AUTO", "Автояркость экрана", "CarCabinManager")); }
    static { ALL.add(new Entry(557903975, "ID_VENDOR_FACTORY_RESET", "Заводской сброс", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557903976, "ID_VENDOR_MCU_RESET_4G_REQ", "Запрос сброса 4G MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557903977, "ID_VENDOR_NOTICE_MCU_UPDATE_STATUS", "Уведомление MCU о статусе обновления", "CarMcuManager")); }
    static { ALL.add(new Entry(557903978, "ID_MCU_APP_FLAG_REQ", "Запрос флага приложения MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557903979, "ID_MCU_APP_FLAG_ACK", "Подтверждение флага приложения MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557903981, "ID_MCU_NOTICE_MCU_DSP_STATUS", "Уведомление MCU о статусе DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(557903982, "ID_VENDOR_UPDATE_MCU_4G_USB_BOOT_REQ", "Запрос загрузки 4G USB при обновлении MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557906432, "ID_HVAC_VIBRATION_FEEDBACK", "Вибрационная обратная связь HVAC", "CarHvacManager")); }
    static { ALL.add(new Entry(557906433, "ID_VENDOR_UPDATE_STATE", "Состояние вендорского обновления", "CarMcuManager")); }
    static { ALL.add(new Entry(557906434, "ID_VENDOR_PCP_SOUND_ADJUST_TYPE", "Тип регулировки звука PCP", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557906435, "ID_VENDOR_PCP_SOUND_DISPLAY_TYPE", "Тип отображения звука PCP", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557906439, "ID_VENDOR_PCP_VOLUME_MUTE_SET", "Установка mute громкости PCP", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557906440, "ID_VENDOR_PCP_VOL_ADJUST_SENSTIVE_STATUS", "Статус чувствительности регулировки PCP", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557906441, "ID_VENDOR_HANDSHAKE_AUTHENTICATION", "Аутентификация рукопожатия", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557906442, "ID_VENDOR_VIN_REQ", "Запрос VIN", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557906444, "ID_VENDOR_TBOX_TRANSPORT_MODE", "Транспортный режим TBOX", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557908768, "SENSOR_WARNING_VEH_INDICATE_INFO", "Информация о предупреждающих индикаторах", "CarSensorManager")); }
    static { ALL.add(new Entry(557909568, "SENSOR_FAULT_SYSTEM_CODE_INFO", "Коды системных ошибок", "CarSensorManager")); }
    static { ALL.add(new Entry(557903945, "TIRE_PRESSURE_SIGNAL", "Сигнал давления в шинах (тест)", "VehicleProperty")); }
    static { ALL.add(new Entry(557910608, "SENSOR_BODY_TIRE_PRESSURE_STATE", "Состояние давления в шинах", "CarSensorManager")); }
    static { ALL.add(new Entry(557912017, "SENSOR_DRIVE_RADAR_OBSTACLE_DISTANCE_INFO", "Дистанция до препятствия (радар)", "CarSensorManager")); }
    static { ALL.add(new Entry(557912018, "557912018", "ID без токена (ADAS) / 557912018", "CarAdasManager")); }
    static { ALL.add(new Entry(557912779, "APA5.ID_ADAS_APA_REBUILD_TARGET_DIST_INFO", "APA5: информация о дистанции перестроения цели", "CarAdasManager")); }
    static { ALL.add(new Entry(557912783, "APA5.ID_ADAS_APA_SLOT_TYPE_DISTANCE", "APA5: дистанция до слота по типу", "CarAdasManager")); }
    static { ALL.add(new Entry(557912785, "APA5.ID_ADAS_ACC_WARNING_STATE", "ACC: состояние предупреждения", "CarAdasManager")); }
    static { ALL.add(new Entry(557912786, "APA5.ID_ADAS_LCDAL_WARNING_STATUS", "LCDAL: статус предупреждения", "CarAdasManager")); }
    static { ALL.add(new Entry(557912787, "APA5.ID_ADAS_LCDAR_WARNING_STATUS", "LCDAR: статус предупреждения", "CarAdasManager")); }
    static { ALL.add(new Entry(557912788, "APA5.ID_ADAS_TARGET_RANGE", "ADAS: диапазон цели", "CarAdasManager")); }
    static { ALL.add(new Entry(557912790, "APA5.ID_ADAS_ACC_RELEVANT_TARGET_DECTION_STATUS", "ACC: статус обнаружения релевантной цели", "CarAdasManager")); }
    static { ALL.add(new Entry(557912791, "APA5.ID_ADAS_ACC_PAB_TARGET_SELECTION_STATUS", "ACC: статус выбора цели PAB", "CarAdasManager")); }
    static { ALL.add(new Entry(557912792, "APA5.ID_ADAS_WINDOW_INITI_APACTICE_STS", "ADAS: статус инициации окна", "CarAdasManager")); }
    static { ALL.add(new Entry(557912793, "APA5.ID_ADAS_WINDOW_STATUS", "ADAS: статус окна", "CarAdasManager")); }
    static { ALL.add(new Entry(557912794, "APA5.ID_ADAS_WIN_MOTOR_STATUS", "ADAS: статус мотора окна", "CarAdasManager")); }
    static { ALL.add(new Entry(557912795, "APA5.ID_ADAS_ADAS_SLCM_DRIVER_WINDOW_STATUS", "ADAS: статус окна водителя SLCM", "CarAdasManager")); }
    static { ALL.add(new Entry(557912796, "APA5.ID_ADAS_SLCM_FR_WINDOW_STATUS", "ADAS: статус переднего правого окна SLCM", "CarAdasManager")); }
    static { ALL.add(new Entry(557912808, "APA5.ID_APA_SECTOR_DIST_2FD", "APA5: дистанция сектора 2FD", "CarAdasManager")); }
    static { ALL.add(new Entry(557912809, "APA5.ID_APA_SECTOR_DIST_2A6", "APA5: дистанция сектора 2A6", "CarAdasManager")); }
    static { ALL.add(new Entry(557912810, "APA5.ID_APA_SECTOR_DIST_2A7", "APA5: дистанция сектора 2A7", "CarAdasManager")); }
    static { ALL.add(new Entry(557912811, "APA5.ID_RRS_WARNING_FREQUENCY_TYPE", "RRS: тип частоты предупреждения", "CarAdasManager")); }
    static { ALL.add(new Entry(557912812, "APA5.ID_RRS_MODE_AND_BUTTON_PRESS", "RRS: режим и нажатие кнопки", "CarAdasManager")); }
    static { ALL.add(new Entry(557913588, "ID_VENDOR_UPDATE_BCM_STATE", "Состояние обновления BCM", "CarEcuManager")); }
    static { ALL.add(new Entry(557913593, "ID_VENDOR_UPDATE_HVAC_STATE", "Состояние обновления HVAC", "CarEcuManager")); }
    static { ALL.add(new Entry(557913598, "ID_VENDOR_UPDATE_MCU_STATE", "Состояние обновления MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557913601, "ID_VENDOR_UPDATE_MFD_STATE", "Состояние обновления MFD", "CarMfdManager")); }
    static { ALL.add(new Entry(557913604, "ID_MCU_CONFIG_CAN_MSG_ID", "ID CAN-сообщения конфигурации MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557920256, "ID_VENDOR_DRIVING_BEHAVIOR_F", "Поведение вождения F", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557920257, "ID_VENDOR_LOCAL_TIME_E", "Локальное время E", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557920258, "ID_VENDOR_LOCAL_TIME_D", "Локальное время D", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557921285, "ID_ADAS_HANDS_EYES_ON_REQ", "ADAS: запрос контроля рук/глаз", "CarAdasManager")); }
    static { ALL.add(new Entry(557921322, "SENSOR_TYPE_GEAR_SHIFT_POSITION", "Позиция переключения передач", "CarSensorManager")); }
    static { ALL.add(new Entry(557921325, "ID_MCU_USB_MODE_SELECT", "Выбор режима USB MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(557921327, "SENSOR_TYPE_EMS_ACCPEDAL_STATUS", "Статус педали ACC", "CarSensorManager")); }
    static { ALL.add(new Entry(557921348, "SENSOR_TYPE_IP_WARNING_MESSAGE_NUM", "Количество предупреждающих сообщений IP", "CarSensorManager")); }
    static { ALL.add(new Entry(557921367, "ID_DRIVE_AUTO_HOLD", "Автоудержание", "CarCabinManager")); }
    static { ALL.add(new Entry(557921370, "SENSOR_TYPE_CANID_STATUS", "Статус CAN ID", "CarSensorManager")); }
    static { ALL.add(new Entry(557921386, "ID_DRIVE_BRAKE_MODE_SET", "Настройка режима торможения", "CarCabinManager")); }
    static { ALL.add(new Entry(557921419, "APA5.ID_APA_PEPS_REMOTE_STATUS", "APA5: статус удалённого PEPS", "CarAdasManager")); }
    static { ALL.add(new Entry(557921530, "ID_IP_TYRE_PRESSURE", "Давление в шинах", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(557921585, "ID_CALL_OUT_SOUND_SOURCE_CFG", "Конфигурация источника звука вызова", "CarMcuManager")); }
    static { ALL.add(new Entry(557969080, "557969080", "ID без токена (DVR SDK v2)", "CarDvrManager")); }
    static { ALL.add(new Entry(557969097, "557969097", "ID без токена (DVR SDK v2)", "CarDvrManager")); }
    static { ALL.add(new Entry(557969103, "557969103", "ID без токена (DVR SDK v2)", "CarDvrManager")); }
    static { ALL.add(new Entry(557969413, "ID_VENDOR_MCU_TIME", "Время MCU", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557971972, "ID_VENDOR_PCP_VOLUME_MUTE_STATUS", "Статус mute громкости PCP", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557971973, "ID_VENDOR_PCP_VOLUME_STATUS", "Статус громкости PCP", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(557971974, "ID_VENDOR_PCP_VOLUME_ADJUST", "Регулировка громкости PCP", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(560988208, "OperatingSystem.ID_AP_PHONE_CONTACT_INFO", "Информация о контакте телефона", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(560988209, "OperatingSystem.ID_AP_PHONE_NUMBER", "Номер телефона", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(560988210, "OperatingSystem.ID_AP_PHONE_STATE", "Состояние телефона", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(560988257, "OperatingSystem.ID_AP_MEDIA_PLAYING_CURRENT_TIME", "Текущее время воспроизведения", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(560988259, "OperatingSystem.ID_AP_MEDIA_PLAYING_SOURCE_INFO", "Информация об источнике воспроизведения", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(560988260, "OperatingSystem.ID_AP_MEDIA_PLAYING_SOURCE_MESSAGE", "Сообщение источника воспроизведения", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(560988262, "OperatingSystem.ID_AP_MEDIA_PLAYING_TOTAL_TIME", "Общее время воспроизведения", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(560988263, "OperatingSystem.ID_AP_MEDIA_SINGER_NAME", "Имя исполнителя", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(560990766, "ID_BODY_LIGHT_NODE_CTL", "Управление узлом подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(560991367, "InstrumentPanel.ID_IP_VERSION_INFO", "Информация о версии IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(560993771, "ID_VENDOR_MFD_RECV_DATA_INFO", "Приём данных MFD", "CarMfdManager")); }
    static { ALL.add(new Entry(560993772, "ID_VENDOR_MCU_RECV_DATA_INF0", "Приём данных MCU (инфо 0)", "CarMcuManager")); }
    static { ALL.add(new Entry(560993773, "ID_VENDOR_MCU_SEND_DATA_INFO", "Отправка данных MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(560993776, "ID_VENDOR_MFD_SEND_DATA_INFO", "Отправка данных MFD", "CarMfdManager")); }
    static { ALL.add(new Entry(560993797, "ID_MCU_MSG_FROM_CAN", "Сообщение из CAN в MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(560993798, "ID_MCU_SET_CAN_MSG", "Установка CAN-сообщения MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(561000452, "ID_VENDOR_SAVE_SIGN_DATA", "Сохранение данных подписи", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561000453, "ID_VENDOR_SAVE_FILL_PRIVATE_KEY", "Сохранение приватного ключа", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561000454, "ID_VENDOR_SAVE_ENCRYPTED_SECRET_KEY", "Сохранение зашифрованного секретного ключа", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561000455, "ID_VENDOR_SAVE_CAR_CONTROL_CODE", "Сохранение кода управления автомобилем", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561000457, "ID_VENDOR_IMS_STATUS", "Статус IMS", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561001478, "APA5.ID_ADAS_SECTOR_DISTANCE_2E1", "APA5: дистанция сектора 2E1", "CarAdasManager")); }
    static { ALL.add(new Entry(561001502, "ID_VENDOR_BLEU_USER_ID", "BLEU USER ID", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561001504, "ID_BODY_LIGHT_OUT_LIGHT_FLASH_CTR", "Управление миганием наружной подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(561001512, "ID_AVM_CAMERA_STATUS", "Статус камеры AVM", "CarDvrManager")); }
    static { ALL.add(new Entry(561001515, "ID_DVR_LOCAL_TIME_SET", "Установка локального времени DVR", "CarDvrManager")); }
    static { ALL.add(new Entry(561001523, "OperatingSystem.ID_IP_NAVI_COMPASS", "Компас навигации IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(561001526, "OperatingSystem.ID_IP_NAVI_LANE", "Полоса навигации IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(561001527, "OperatingSystem.ID_IP_NEXT_ROAD_NAME", "Название следующей дороги", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(561001528, "OperatingSystem.ID_AP_TEL_HOLDING_TIME", "Время удержания вызова", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(561001538, "ID_ESP_LAT_LONG_ACCEL", "Ускорение ESP LAT/LONG", "CarDvrManager")); }
    static { ALL.add(new Entry(561001542, "561001542", "ID без токена (общий с DVR) / ID_AP_TOTAL_MIL_REMAINING", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(561001543, "561001543", "ID без токена (общий с DVR) / ID_AP_TIME_REMAINING", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(561001553, "ID_BODY_SUNROOF_STATUS", "Статус люка", "CarCabinManager")); }
    static { ALL.add(new Entry(561001554, "ID_BODY_LIGHT_ATMO_SET", "Настройка атмосферной подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(561001556, "ID_BODY_SEAT_SELF_ADAPTIVE", "Самоадаптация сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(561001557, "ID_ADAS_LANE_STATUS", "ADAS: статус полосы", "CarAdasManager")); }
    static { ALL.add(new Entry(561001563, "ID_LDW_STATUS", "Статус LDW", "CarCabinManager")); }
    static { ALL.add(new Entry(561001576, "OperatingSystem.ID_IP_SLIDING_EVENT", "Событие скольжения IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(561001584, "ID_TMC_DISTANCE", "Дистанция TMC", "CarCabinManager")); }
    static { ALL.add(new Entry(561001585, "ID_TMC_SEGMENT_DISTANCE", "Дистанция сегмента TMC", "CarCabinManager")); }
    static { ALL.add(new Entry(561001586, "ID_TMC_SEGMENT_TIME", "Время сегмента TMC", "CarCabinManager")); }
    static { ALL.add(new Entry(561001587, "ID_TMC_SEGMENT_STS", "Статус сегмента TMC", "CarCabinManager")); }
    static { ALL.add(new Entry(561001596, "ID_PHEV_IX_SET", "Настройка IX PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(561001614, "ID_MCU_SOC_DIAGNOSIS_REQ", "Запрос диагностики SoC", "CarMcuManager")); }
    static { ALL.add(new Entry(561001627, "ID_MCU_VOLUME_CURVE", "Кривая громкости MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(561001639, "ID_PCU_BATT_HEAT_SLP_TI", "Время сна подогрева батареи PCU", "CarCabinManager")); }
    static { ALL.add(new Entry(561001758, "ID_IP_TIME_OUT_SIGNAL", "Сигнал тайм-аута IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(561001771, "ID_SEND_MSG_TO_MCU", "Отправка сообщения в MCU", "CarCabinManager")); }
    static { ALL.add(new Entry(561001791, "ID_IP_CLUSTER_DATA_STORAGE", "Хранилище данных кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(561001792, "ID_IP_STORAGE_DATA_GET", "Получение данных из хранилища", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(561001800, "ID_AUDIO_DSP_STATUS", "Статус аудио DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(561001803, "ID_NEUSOFT_DIAGNOSIS_DATA", "Диагностические данные Neusoft", "CarMcuManager")); }
    static { ALL.add(new Entry(561001815, "ID_NEUSOFT_DIAGNOSIS_AD_DATA", "Диагностические данные Neusoft AD", "CarMcuManager")); }
    static { ALL.add(new Entry(561004548, "ID_MCU_DSP_VOLUME_MUTE_CTR", "Управление mute громкости DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(561004554, "ID_MCU_DSP_UPDATE_DATA", "Обновление данных DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(561049248, "ID_VENDOR_LOCATION_LATITUDE_LONGITUDE", "Широта/долгота", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561049603, "ID_VENDOR_OFF_LINE_STATUS", "Статус офлайн-режима", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561049612, "ID_CAR_TUID_INFO", "Информация TUID автомобиля", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561049622, "ID_VENDOR_SET_TUID_INFO", "Установка TUID", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561049668, "ID_VENDOR_OFF_LINE_SET", "Установка офлайн-режима", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(561052171, "ID_VENDOR_VIN_INFO", "Информация VIN", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(624957704, "ID_HVAC_FAN_SPEED_ADJUST", "Регулировка скорости вентилятора", "CarHvacManager")); }
    static { ALL.add(new Entry(624957706, "ID_HVAC_SETTING_LOCK", "Блокировка настроек HVAC", "CarHvacManager")); }
    static { ALL.add(new Entry(624957707, "ID_HVAC_TEMPERATURE_LV_SET", "Установка уровня температуры", "CarHvacManager")); }
    static { ALL.add(new Entry(624957714, "ID_HVAC_TEMPERATURE_ADJUST", "Регулировка температуры", "CarHvacManager")); }
    static { ALL.add(new Entry(675289346, "ID_HVAC_AIR_QUALITY_IN_OUT_CAR", "Качество воздуха внутри/снаружи", "CarHvacManager")); }
    static { ALL.add(new Entry(675289370, "ID_HVAC_IN_OUT_TEMP", "Температура внутри/снаружи", "CarHvacManager")); }
    static { ALL.add(new Entry(688927972, "ID_IP_CLUSTER_SOUND_EFFECT_CFG", "Конфигурация звуковых эффектов кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(688928050, "ID_IP_CLUSTER_HW_VERSION", "Аппаратная версия кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(688928051, "ID_IP_CLUSTER_SW_VERSION", "Программная версия кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(688928052, "ID_IP_CLUSTER_HARD_PART_NUM", "Номер аппаратной части кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(688928053, "ID_IP_CLUSTER_SOFT_PART_NUM", "Номер программной части кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692062704, "ID_BODY_SEAT_DSM_SET", "Настройка DSM сиденья", "CarCabinManager")); }
    static { ALL.add(new Entry(692073499, "ID_BODY_LIGHT_STATUS", "Статус подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(692073501, "ID_VENDOR_DATA_VALID", "Валидность данных", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(692073513, "ID_BODY_BUCKLE_SWITCH_STATUS", "Статус переключателя пряжки", "CarCabinManager")); }
    static { ALL.add(new Entry(692073521, "SENSOR_WARNING_VEH_INDICATE_INFO_NEW", "Информация о предупреждающих индикаторах (новая)", "CarSensorManager")); }
    static { ALL.add(new Entry(692073522, "SENSOR_FAULT_SYSTEM_CODE_INFO_NEW", "Коды системных ошибок (новые)", "CarSensorManager")); }
    static { ALL.add(new Entry(692073537, "SENSOR_TYPE_BODY_MIX_INFO", "Смешанная информация кузова", "CarSensorManager")); }
    static { ALL.add(new Entry(692073541, "ID_ADS_STATUS_INFO", "ADS: информация о статусе", "CarAdasManager")); }
    static { ALL.add(new Entry(692073547, "ID_AVM_INNER_SET", "Внутренние настройки AVM", "CarDvrManager")); }
    static { ALL.add(new Entry(692073549, "ID_BODY_VEHICLE_SETTING", "Настройки автомобиля", "CarCabinManager")); }
    static { ALL.add(new Entry(692073551, "ID_MCU_SOC_MCU_SETTINGS", "Настройки SoC-MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(692073591, "ID_HVAC_APU_CTR", "Управление APU HVAC", "CarHvacManager")); }
    static { ALL.add(new Entry(692073592, "ID_BODY_LIGHT_CTR", "Управление подсветкой", "CarCabinManager")); }
    static { ALL.add(new Entry(692073594, "ID_BODY_REST_MODE_SET", "Настройка режима отдыха", "CarCabinManager")); }
    static { ALL.add(new Entry(692073597, "ID_PHEV_FUNCTION_SET", "Настройка функций PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(692073598, "InstrumentPanel.ID_IP_DRIVER_MODE_THEME", "Тема режима водителя", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073601, "ID_BODY_HUD_SET", "Настройка HUD", "CarCabinManager")); }
    static { ALL.add(new Entry(692073602, "ID_BODY_CAR_WASH_MODE", "Режим автомойки", "CarCabinManager")); }
    static { ALL.add(new Entry(692073604, "ID_BODY_DRIVE_FUNCTION", "Функция вождения", "CarCabinManager")); }
    static { ALL.add(new Entry(692073606, "APA5.ID_APA_HZP_FUNCTION_CTR", "APA5: управление функцией HZP", "CarAdasManager")); }
    static { ALL.add(new Entry(692073609, "InstrumentPanel.ID_IP_PRESSURE_ENGTORQ", "Давление/момент двигателя", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073610, "ID_BODY_ACTIVE_LIGHT", "Активная подсветка", "CarCabinManager")); }
    static { ALL.add(new Entry(692073612, "ID_BODY_POWER_SAVE", "Энергосбережение", "CarCabinManager")); }
    static { ALL.add(new Entry(692073633, "ID_HU_ENVIRONMENTAL_TEMP", "Температура окружающей среды HU", "CarMcuManager")); }
    static { ALL.add(new Entry(692073640, "ID_MCU_ROLLER_BENCH", "Роликовый стенд MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(692073648, "ID_BODY_LIGHT_SET_ALL", "Установка всей подсветки", "CarCabinManager")); }
    static { ALL.add(new Entry(692073649, "InstrumentPanel.ID_IP_SET_ALL", "Общая установка IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073651, "ID_DIAGNOSTIC_REQ", "Диагностический запрос", "CarMcuManager")); }
    static { ALL.add(new Entry(692073655, "ID_PHEV_DRV_MODE_SET", "Настройка режима вождения PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(692073664, "ID_PHEV_CHRG_DIS_SET", "Настройка отключения зарядки PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(692073665, "ID_PHEV_CHRG_DIS_MODE", "Режим отключения зарядки PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(692073666, "ID_DRIVE_ASSIST_COMMON_SET", "Общие настройки помощи водителю", "CarAdasManager")); }
    static { ALL.add(new Entry(692073667, "ID_DEV_STATUS_REPORT", "Отчёт о статусе устройства", "CarVendorExtensionManager")); }
    static { ALL.add(new Entry(692073669, "ID_DRV_FUNCTION_INFO", "Информация о функциях вождения", "CarCabinManager")); }
    static { ALL.add(new Entry(692073670, "APA5.ID_APA_FUNCTION_FB", "APA5: обратная связь функции", "CarAdasManager")); }
    static { ALL.add(new Entry(692073672, "ID_HVAC_WORK_MODE", "Рабочий режим HVAC", "CarHvacManager")); }
    static { ALL.add(new Entry(692073673, "ID_HVAC_NATURAL_WIND", "Естественный обдув", "CarHvacManager")); }
    static { ALL.add(new Entry(692073674, "ID_HVAC_ECO_MODE", "ECO-режим HVAC", "CarHvacManager")); }
    static { ALL.add(new Entry(692073675, "ID_HVAC_ENG_HEAT_TEMP_CFG", "Конфигурация температуры двигателя", "CarHvacManager")); }
    static { ALL.add(new Entry(692073676, "ID_DRIVE_PWR_TRAIN_STATUS", "Статус силовой установки", "CarCabinManager")); }
    static { ALL.add(new Entry(692073677, "ID_DRIVE_COMMON_CTRL", "Общее управление вождением", "CarCabinManager")); }
    static { ALL.add(new Entry(692073678, "ID_PHEV_COMMON_SET", "Общие настройки PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(692073679, "ID_PHEV_STATUS_FEEDBACK", "Обратная связь статуса PHEV", "CarCabinManager")); }
    static { ALL.add(new Entry(692073680, "ID_ENG_DIS_REL_REQ", "Запрос разъединения двигателя", "CarCabinManager")); }
    static { ALL.add(new Entry(692073682, "ID_MCU_DATA_REQ", "Запрос данных MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(692073684, "InstrumentPanel.ID_IP_COMMON_FEEDBACK", "Общая обратная связь IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073685, "ID_BODY_COMMON_SET", "Общие настройки кузова", "CarCabinManager")); }
    static { ALL.add(new Entry(692073686, "ID_AVM_COMMON_SET", "Общие настройки AVM", "CarDvrManager")); }
    static { ALL.add(new Entry(692073697, "ID_IP_UPGRADE_RESULT_REP", "Отчёт о результате обновления", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073698, "ID_IP_UPGRADE_PROGRESS_REP", "Отчёт о прогрессе обновления", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073701, "ID_IP_CLUSTER_SOUND_EFFECT_SWITCH", "Переключатель звуковых эффектов кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073702, "ID_DRIVE_ASSIST_STATUS_FEEDBACK", "Обратная связь статуса помощи водителю", "CarAdasManager")); }
    static { ALL.add(new Entry(692073755, "ID_IP_AAC_LANE_DETECTION", "Обнаружение полосы AAC", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073760, "ID_IP_RESOLVER_CALIBR_STATUS", "Статус калибровки резольвера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073762, "ID_IP_DRV_PROTECCTION_REMIND", "Напоминание о защите водителя", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073767, "ID_IP_DRV_INDICATOR_LAMP", "Индикаторная лампа водителя", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073768, "ID_IP_DRV_TM_MOT_TQ_REAL", "Реальный момент TM", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073769, "ID_IP_DRV_SHOW_INFO", "Отображаемая информация водителя", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073788, "ID_DRIVE_ASSIST_STATUS_REQ", "Запрос статуса помощи водителю", "CarAdasManager")); }
    static { ALL.add(new Entry(692073789, "APA5.ID_APA_COMMON_SET", "APA5: общие настройки", "CarAdasManager")); }
    static { ALL.add(new Entry(692073790, "ID_IP_CLUSTER_SOUND_CH_DEP", "Глубина звукового канала кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073794, "ID_THU_SET_CLUSTER_SOUND", "Установка звука кластера THU", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073796, "ID_MCU_ENC_TEST", "Тест энкодера MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(692073798, "ID_IP_CLASTER_DIFF_OTA", "Различие OTA кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073799, "ID_IP_CLUSTER_SET", "Настройки кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073801, "ID_IP_CLUSTER_REPORT", "Отчёт кластера", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073806, "ID_VENDOR_VOICE_RELATED", "Вендорские голосовые функции", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073807, "ID_VENDOR_DTC_RELATED", "Вендорские DTC", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(692073808, "ID_DIAGNOSIS_DATA", "Диагностические данные", "CarMcuManager")); }
    static { ALL.add(new Entry(692073809, "ID_WHEEL_TORQUE_DISP", "Отображение момента колёс", "CarSensorManager")); }
    static { ALL.add(new Entry(692073812, "ID_ADAS_ACC_PARALLEL_LINE_ASSIST_MODE_STATUS", "ACC: статус режима параллельной линии", "CarAdasManager")); }
    static { ALL.add(new Entry(692073816, "ID_STEERING_WHEEL_HEAT_SET", "Настройка обогрева руля", "CarHvacManager")); }
    static { ALL.add(new Entry(692073817, "ID_MCU_MIX_MEIDIA_SET", "Настройка микса медиа MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(692073818, "ID_IP_SET_MCU_DSP_OUT_VOL_RELATE", "Связь громкости выхода DSP с IP", "CarMcuManager")); }
    static { ALL.add(new Entry(692076546, "ID_MCU_DSP_SOUND_EFFECTS_CTR", "Управление звуковыми эффектами DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(692076547, "ID_MCU_DSP_VOLUME_CTR", "Управление громкостью DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(692076549, "ID_MCU_OUTLAY_DSP_SOURCE", "Источник выхода DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(692076550, "ID_MCU_DSP_LOUDSPEAKER_SET", "Настройка динамиков DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(692076555, "ID_MCU_DSP_OUT_SPK_SET", "Выход на динамики DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(692076556, "ID_MCU_DSP_OUT_EFFECT_SET", "Выходные эффекты DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(692076557, "ID_MCU_DSP_OUT_SOUND_FIELD_SET", "Звуковое поле DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(692076558, "ID_MCU_DSP_OUT_VOL_SET", "Выходная громкость DSP", "CarMcuManager")); }
    static { ALL.add(new Entry(692121618, "ID_BODY_VOICE_CONTROL", "Голосовое управление кузовом", "CarCabinManager")); }
    static { ALL.add(new Entry(692121656, "ID_BODY_DOOR_TRUNK_DOOR_POS", "Позиция багажника", "CarCabinManager")); }
    static { ALL.add(new Entry(692139293, "ID_IP_TARGET_DETECTION_PROPERTY", "Свойство обнаружения цели IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(694170833, "ID_DRV_ENG_CON_SUM", "Суммарный расход двигателя", "CarSensorManager")); }
    static { ALL.add(new Entry(695219272, "ID_MCU_MSG_SOC_TO_MCU", "Сообщение SoC→MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(695219273, "ID_MCU_MSG_MCU_TO_SOC", "Сообщение MCU→SoC", "CarMcuManager")); }
    static { ALL.add(new Entry(695219276, "OperatingSystem.ID_IP_SET_INFO", "Информация о настройках IP", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(695219283, "ID_MCU_RADIO_SET", "Настройка радио MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(695219411, "ID_SEND_DATA_TO_MCU", "Отправка данных в MCU", "CarMcuManager")); }
    static { ALL.add(new Entry(695219532, "ID_VENDOR_PRODUCT_INFO_REQ", "Запрос информации о продукте", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(695219533, "ID_VENDOR_PRODUCT_INFO_SET", "Установка информации о продукте", "CarClusterInteractionManager")); }
    static { ALL.add(new Entry(826281991, "ID_VENDOR_APU_STATUS", "Статус APU", "CarVendorExtensionManager")); }
}
