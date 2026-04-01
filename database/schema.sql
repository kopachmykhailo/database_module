-- Встановлюємо UTF-8 для сесії (обов'язково для Workbench)
SET NAMES 'utf8mb4';
SET character_set_client = utf8mb4;
SET character_set_connection = utf8mb4;
SET character_set_results = utf8mb4;

-- Створення бази з кодуванням utf8mb4
CREATE DATABASE IF NOT EXISTS dss
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE dss;

-- Таблиця альтернатив
CREATE TABLE IF NOT EXISTS alternatives (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
    description TEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci
);

-- Таблиця критеріїв з вагами
CREATE TABLE IF NOT EXISTS criteria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
    type VARCHAR(10),
    description TEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
    weight DOUBLE
);

-- Таблиця оцінок
CREATE TABLE IF NOT EXISTS evaluations (
    alternative_id INT,
    criterion_id INT,
    value DOUBLE,
    PRIMARY KEY (alternative_id, criterion_id),
    FOREIGN KEY (alternative_id) REFERENCES alternatives(id) ON DELETE CASCADE,
    FOREIGN KEY (criterion_id) REFERENCES criteria(id) ON DELETE CASCADE
);

-- Вставка прикладів альтернатив
INSERT INTO alternatives (name, description) VALUES
('Ноутбук A', 'Дешевий варіант'),
('Ноутбук B', 'Середній варіант'),
('Ноутбук C', 'Преміум варіант');

-- Вставка критеріїв з вагами
INSERT INTO criteria (name, type, description, weight) VALUES
('Ціна', 'minimize', 'Чим менше — тим краще', 0.4),
('Продуктивність', 'maximize', 'Чим більше — тим краще', 0.35),
('Автономність', 'maximize', 'Час роботи від батареї', 0.25);

-- Вставка оцінок альтернатив
INSERT INTO evaluations (alternative_id, criterion_id, value) VALUES
-- Ноутбук A
(1, 1, 500),
(1, 2, 60),
(1, 3, 7),
-- Ноутбук B
(2, 1, 800),
(2, 2, 75),
(2, 3, 6),
-- Ноутбук C
(3, 1, 1200),
(3, 2, 95),
(3, 3, 9);

-- Простий вивід всіх таблиць
SELECT * FROM alternatives;
SELECT * FROM criteria;
SELECT * FROM evaluations;

-- Об’єднаний вивід оцінок з назвами альтернатив та критеріїв
SELECT 
    a.id AS alternative_id,
    a.name AS alternative_name,
    c.id AS criterion_id,
    c.name AS criterion_name,
    c.type,
    c.weight,
    e.value AS evaluation_value
FROM evaluations e
JOIN alternatives a ON e.alternative_id = a.id
JOIN criteria c ON e.criterion_id = c.id
ORDER BY a.id, c.id;

-- Таблиця “красивої матриці”
SELECT
    a.name AS alternative,
    MAX(CASE WHEN c.name = 'Ціна' THEN e.value END) AS 'Ціна',
    MAX(CASE WHEN c.name = 'Продуктивність' THEN e.value END) AS 'Продуктивність',
    MAX(CASE WHEN c.name = 'Автономність' THEN e.value END) AS 'Автономність'
FROM evaluations e
JOIN alternatives a ON e.alternative_id = a.id
JOIN criteria c ON e.criterion_id = c.id
GROUP BY a.id, a.name
ORDER BY a.id;