-- Удаляем старые таблицы, если есть
DROP TABLE IF EXISTS section_fly;
DROP TABLE IF EXISTS fly_pattern;
DROP TABLE IF EXISTS river_section;
DROP TABLE IF EXISTS fishing_spot;

-- Участки рек
CREATE TABLE river_section (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    river_name VARCHAR(100),
    section_name VARCHAR(200),
    start_lat DOUBLE,
    start_lng DOUBLE,
    end_lat DOUBLE,
    end_lng DOUBLE,
    description TEXT,
    depth_info VARCHAR(100),
    bottom_type VARCHAR(100),
    current_strength VARCHAR(50)
);

-- Мушки
CREATE TABLE fly_pattern (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    local_name VARCHAR(100),
    type VARCHAR(50),
    color VARCHAR(50),
    hook_size_min INT,
    hook_size_max INT,
    season VARCHAR(20),
    notes TEXT
);

-- Связи
CREATE TABLE section_fly (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    section_id BIGINT,
    fly_id BIGINT,
    effectiveness INT,
    best_time VARCHAR(100)
);

-- Вставка данных (замени на свои из VK)
INSERT INTO river_section (river_name, section_name, start_lat, start_lng, end_lat, end_lng, description, current_strength) VALUES
('Катунь', 'Чемальский перекат', 51.4100, 85.9980, 51.4200, 85.9900, 'Перекат за островом, глубина 1.5-2м', 'среднее'),
('Катунь', 'Турбаза', 51.8000, 85.7500, 51.8100, 85.7400, 'Быстрое течение, глубокие ямы', 'сильное'),
('Бия', 'Усть-Пыжа', 52.2000, 86.8000, 52.2100, 86.8100, 'Глубокие ямы, хорош на закате', 'среднее');

INSERT INTO fly_pattern (name, local_name, type, color, hook_size_min, hook_size_max, season, notes) VALUES
('Рыжая борода', 'Борода', 'сухая', 'рыжая', 12, 16, 'лето', 'Сибирская классика'),
('Куколка', 'Кукла', 'сухая', 'смешанный', 10, 14, 'весна-лето', 'Летит грузом вниз'),
('Балда', 'Ангарка', 'мокрая', 'чёрный', 8, 12, 'круглогодично', 'Донная снасть');

INSERT INTO section_fly (section_id, fly_id, effectiveness, best_time) VALUES
(1, 1, 9, 'утро, июль-август'),
(1, 2, 8, 'вечер'),
(2, 3, 7, 'после дождя'),
(3, 1, 9, 'закат');