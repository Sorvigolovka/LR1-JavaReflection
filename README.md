# LR1 - Java Reflection

Лабораторна робота №1 з дисципліни "Крос-платформне програмування"

**Студент:** Норов Ілля, група КБ-22  
**Університет:** ХНУ ім. В.Н. Каразіна

## Структура проекту

| Пакет | Опис |
|-------|------|
| `task1` | Аналіз типу за повним іменем (консоль + Swing GUI) |
| `task2` | Інспекція об'єкта: поля, методи, виклик через Reflection |
| `task3` | Динамічний виклик методу за іменем + FunctionNotFoundException |
| `task4` | Створення та зміна розмірів масивів/матриць (java.lang.reflect.Array) |
| `task5` | Динамічні проксі для профілювання та трасування методів |

## Запуск

Відкрити як проект IntelliJ IDEA або скомпілювати вручну:

```bash
cd src
javac task1/*.java task2/*.java task3/*.java task4/*.java task5/*.java
java task1.ClassAnalyzer
java task1.ClassAnalyzerGUI
java task2.ObjectInspector
java task3.MethodInvoker
java task4.ArrayManipulator
java task5.ProxyDemo
```
