# AGENTS.md

Руководство для контрибьюторов проекта **TestNGDemo** — учебно-демонстрационный проект API-тестов на Java 17 (TestNG + REST Assured).

## Структура проекта

Стандартная раскладка Maven:

- `pom.xml` — зависимости и настройки сборки
- `src/main/java/` — общие модели (POJO/DTO) и утилиты для тестов
- `src/main/resources/` — JSON-схемы, фикстуры, конфигурация
- `src/test/java/` — тестовые классы TestNG

Стек: TestNG 7.9.0, REST Assured 5.4.0 (+ `json-path`, `json-schema-validator`), Jackson, Gson, Lombok, SLF4J (привязка `slf4j-nop`).

## Команды сборки и тестирования

```bash
mvn clean test                    # запустить все тесты (Surefire + TestNG)
mvn test -Dtest=UserServiceTest   # один тестовый класс
mvn test -Dtest=UserServiceTest#getUserName  # один метод
mvn dependency:tree               # проверить дерево зависимостей
```

Локальные требования: JDK 17, Maven 3.6+.

## Стиль кода и именование

- Отступы — 4 пробела; кодировка UTF-8 (задана в `pom.xml`).
- Тестовые классы — `*Test` (например, `UsersApiTest`), в `src/test/java`.
- Методы тестов — `should<ExpectedBehaviour>` или `test<Scenario>`; каждый помечен `@Test`.
- Для HTTP-запросов используйте Rest Assured (`given/when/then`), для сериализации — Jackson или Lombok-POJO.
- Группы TestNG (`@Test(groups = {...})`) — welcome, если нужны smoke/regression-наборы.
- Проверяйте сборку `mvn clean test` перед коммитом; новые зависимости фиксируйте версией в `pom.xml`.

## Соглашения по VCS

История проекта пока минимальна (`first init`), устоявшегося стиля нет. Рекомендуется формат Conventional Commits:

```
feat: добавить тесты создания пользователя
fix: исправить схему валидации ответа
test: покрыть негативные кейсы /users/{id}
chore: обновить rest-assured до 5.5.0
```

- Одна логическая правка — один коммит.
- PR: краткое описание что и зачем, ссылка на issue (если есть), отметка, что `mvn clean test` зелёный.

## Известные особенности

- Версия `json-schema-validator` (3.0.0) отличается от основной версии Rest Assured (5.4.0) — при проблемах со схемами проверьте совместимость.
- `testng.xml` не настроен; при добавлении suite-файла подключите его через `surefire` в `pom.xml`.
- Секретов в коде быть не должно; URL/токены тестовых API — через свойства и `src/main/resources`.
