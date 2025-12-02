Инструкция по запуску проекта

Скачивание и запуск


# 1. Клонировать репозиторий
"git clone https://github.com/MarkusSaw/MarkusSaw-sushi-delivery-system-dockerfile-swagger-env.git"


# 2. Перейти в папку проекта
cd MarkusSaw-MarkusSaw-MarkusSaw-MarkusSaw-sushi-delivery-system-dockerfile-swagger-env

# 3.Настройка переменных окружения (ОБЯЗАТЕЛЬНЫЙ ШАГ)

 Создать файл с настройками

# Скопируй шаблон (у тебя в папке уже есть файл .env.example), и на основании этого шаблона сделать рядом файл (.env) со своими логинами и паролями и url.



# 4. Запуск одной командой
 docker-compose up --build



# 5 Остановка контейнеров
docker-compose down

# 6 Остановка с удалением данных БД
docker-compose down -v




API Endpoints (порт 8080)



# 7 Главная страница с инструкцией
http://localhost:8080/

API полностью документировано с использованием Swagger (OpenAPI 3.0). Это позволяет интерактивно изучать и тестировать все доступные endpoints.

Основной интерфейс

http://localhost:8080/swagger-ui.html
