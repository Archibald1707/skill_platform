# Digital Skills Platform Prototype

Прототип платформы развития цифровых навыков на основе стандарта SFIA9 и модели SV-векторов.

## Состав проекта

```text
digital-skills-platform/
├── core-java-spring/       # Ядро платформы: Java + Spring Boot + REST API + Swagger
├── employer-service/       # Подсистема работодателя: Python + Flask + PostgreSQL
├── analytics-module/       # Информационно-аналитический компонент: Python + Flask
├── frontend/               # Веб-интерфейс: HTML + CSS + JavaScript
└── database/               # SQL-схема и демонстрационные данные SFIA9
```

## Возможности

- хранение стандартных навыков SFIA9;
- создание пользовательских навыков;
- профилирование навыков;
- создание и операции над метанавыками;
- REST API ядра платформы;
- Swagger-документация;
- подсистема работодателя для ролей и метанавыков;
- аналитический модуль сопоставления вакансии с навыками;
- демонстрационный веб-интерфейс.

## Быстрый запуск

### 1. Запуск PostgreSQL

```bash
docker compose up -d
```

База данных будет создана автоматически, а демонстрационные навыки SFIA9 будут загружены из `database/seed_sfia9.sql`.

### 2. Запуск ядра Spring Boot

```bash
cd core-java-spring
mvn spring-boot:run
```

Ядро будет доступно по адресу:

```text
http://localhost:8080/api
```

Swagger UI:

```text
http://localhost:8080/swagger-ui/
```

### 3. Запуск подсистемы работодателя

```bash
cd employer-service
python -m venv .venv
source .venv/bin/activate  # Windows: .venv\Scripts\activate
pip install -r requirements.txt
python app.py
```

Сервис будет доступен по адресу:

```text
http://localhost:5001
```

### 4. Запуск аналитического модуля

```bash
cd analytics-module
python -m venv .venv
source .venv/bin/activate  # Windows: .venv\Scripts\activate
pip install -r requirements.txt
python app.py
```

Сервис будет доступен по адресу:

```text
http://localhost:5002
```

### 5. Запуск интерфейса

Откройте файл:

```text
frontend/index.html
```

Для корректной работы запросов можно запустить простой локальный сервер:

```bash
cd frontend
python -m http.server 5500
```

После этого открыть:

```text
http://localhost:5500
```

## Основные REST API ядра

### Получить справочник навыков

```http
GET /api/standard?q=данные
```

### Получить стандартный навык по коду

```http
GET /api/takeStandard?code=PRMG
```

### Создать пользовательский навык

```http
POST /api/addNewCustom
Content-Type: application/json

{
  "code": "ANPR",
  "level": 4,
  "name": "Аналитик проекта",
  "scope": "Пользовательский навык",
  "levelDescription": "Анализирует требования и поддерживает проектное управление."
}
```

### Профилирование стандартных навыков

```http
POST /api/sumStandard
Content-Type: application/json

{
  "newCode": "PRAN",
  "newName": "Проектный аналитик",
  "newScope": "Профиль навыка",
  "operands": [
    {"code":"PRMG", "level":4, "type":"STANDARD"},
    {"code":"REQM", "level":4, "type":"STANDARD"}
  ]
}
```

### Создать метанавык

```http
POST /api/addMeta
Content-Type: application/json

{
  "code": "TEAM1",
  "name": "Команда проекта",
  "description": "Метанавык для проектной команды",
  "components": [
    {"componentCode":"PRMG", "componentType":"STANDARD", "componentLevel":4},
    {"componentCode":"REQM", "componentType":"STANDARD", "componentLevel":4}
  ]
}
```

## Аналитический модуль

Запрос:

```http
POST /match
Content-Type: application/json

{
  "text": "Нужен специалист для управления проектом, анализа требований и работы с данными.",
  "limit": 5
}
```

Ответ содержит список наиболее близких навыков SFIA9 с метриками Jaccard и Cosine Similarity.

## Примечания

Это учебный прототип, отражающий архитектурные и алгоритмические решения, описанные в магистерской работе. Демонстрационный набор навыков SFIA9 в `seed_sfia9.sql` является сокращённым и предназначен для проверки работоспособности системы.

Для полноценного использования необходимо загрузить полную спецификацию SFIA9 в таблицу `standard_skill`.
