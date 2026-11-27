# Лабораторна робота №2 — Gradle та Java Collections Framework

**Дисципліна:** Технології розробки на платформі Java  
**Виконав:** Сергіюк Андрій Юрійович, група ІА-42  
**Варіант:** 2

## Розрахунок варіанта

За формулою `V = N mod 3`, де `N = 5` (порядковий номер у списку групи):
`V = 5 mod 3 = 2` — Частотний аналізатор тексту (`WordCounter`).

## Опис проєкту

Реалізовано клас `ua.kpi.comsys.collections.WordCounter` із двома методами:
- `countWords(List<String> textLines)` — повертає `Map<String, Integer>` з кількістю входжень кожного слова.
- `getUniqueWords(List<String> textLines)` — повертає `Set<String>` з усіма унікальними словами.

Словом вважається послідовність латинських літер та цифр (`[A-Za-z0-9]+`). Усі знайдені слова переводяться у нижній регістр, порожні рядки та елементи `null` у списку пропускаються. При передачі `null` замість самого списку генерується `IllegalArgumentException`.

Для керування залежностями (JUnit 5) використано Gradle Version Catalog (`gradle/libs.versions.toml`). Сторонні бібліотеки для колекцій не застосовуються — тільки `java.util.*`.

## Запуск тестів та збірка

Для запуску тестів:

```bash
git clone https://github.com/Andrii2006u/java-lab2-collections.git
cd java-lab2-collections
./gradlew test
```

Для повної збірки проєкту:

```bash
./gradlew build
```

У Windows використовуйте `gradlew.bat` замість `./gradlew`.
