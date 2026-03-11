# BPMN Process Management (Test Task)

Spring Boot приложение для выполнения BPMN процесса с использованием Activiti.

## Используемые технологии

* Java 1.8
* Spring Boot
* Maven
* BPMN 2.0
* Activiti
* H2 Database

---

# Бизнес-процесс

Процесс выполняет следующую логику:

1. Через REST API запускается процесс (`/start`)
2. В процесс передается число **postValue**
3. ServiceTask генерирует случайное число **randomData**
4. Выполняется проверка:

```
postValue + randomData >= 100
```

* если условие выполняется → **Task A**
* иначе → **Task B**

После выполнения задачи процесс завершается.

---

# Структура проекта

```
src/main/java/com/example/bpmnprocessmanagement

controller
    BpmnProcessController

service
    ProcessService
    RandomServiceTask

dto
    StartProcessRequestDto
    StartProcessResponseDto
    CompleteTaskRequestDto
    TaskResponseDto

resources
    processes
        decision-process.bpmn20.xml
```

---

# Требования

Перед запуском должны быть установлены:

* Java 1.8+
* Maven

Проверка:

```
java -version
mvn -version
```

---

# Сборка проекта

```
mvn clean install
```

---

# Запуск приложения

```
mvn spring-boot:run
```

Приложение запускается на:

```
http://localhost:8080
```

---

# H2 Database Console

Открыть:

```
http://localhost:8080/h2-console
```
Если возникнут проблемы при входе в консоль h2, то попробуйте поменять 

```
JDBC URL: jdbc:h2:mem:testdb
```

Параметры подключения:

```
JDBC URL: jdbc:h2:mem:testdb
User: sa
Password:
```

---

# REST API

## 1. Запуск процесса

### Endpoint

```
POST /start
```

### полный адресс
```
POST http://localhost:8080/api/process/start
```

### Request

```
{
  "postValue": 50
}
```

### Response

```
{
    "processInstanceId": "b39e75d2-1c4a-11f1-a061-e60d36eab546"
}
```

---

# 2. Получение списка задач

### Endpoint

```
GET /tasks
```

### полный адресс 
```
GET http://localhost:8080/api/process/tasks
```

### Response

```
[
  {
    "id": "b39e75d2-1c4a-11f1-a061-e60d36eab546",
    "name": "Task A"
  }
]
```

или

```
[
  {
    "id": "15002",
    "name": "Task B"
  }
]
```

---

# 3. Завершение задачи

### Endpoint

```
POST /complete
```

### Request

```
{
  "taskId": "15001"
}
```

---

# 4. Получение результата процесса

### Endpoint

```
GET /result
```

### Response

```
{
  "postValue": 50,
  "randomData": 63,
  "sum": 113,
  "task": "A"
}
```

где

* **postValue** — входной параметр
* **randomData** — случайное число из ServiceTask
* **sum** — их сумма
* **task** — выполненная задача (A или B)

---

# Пример тестирования через curl

### Запуск процесса

```
curl -X POST http://localhost:8080/start \
-H "Content-Type: application/json" \
-d '{"postValue":50}'
```

---

### Получить задачи

```
curl http://localhost:8080/tasks
```

---

### Завершить задачу

```
curl -X POST http://localhost:8080/complete \
-H "Content-Type: application/json" \
-d '{"taskId":"15001"}'
```

---

### Получить результат

```
curl http://localhost:8080/result
```

---

# Репозиторий

Исходный код проекта должен быть размещён в GitHub или Bitbucket.
