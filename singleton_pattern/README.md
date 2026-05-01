# Singleton Pattern

This project demonstrates the **Singleton Pattern** in Java.

## Introduction

The **Singleton Pattern** is a creational design pattern that ensures a class has only **one instance** throughout the entire application.

Instead of creating objects multiple times using `new`, the class controls its own object creation and provides a global access point through a method such as `getInstance()`.

## Why use Singleton?

Singleton is useful when an application needs one shared object, such as:

- Logger
- Database connection
- Application configuration
- Cache manager

## In this project

This project uses a `Logger` class as an example of Singleton Pattern.

The `Logger` object is created only once and reused by different threads. To make it safe in a multithreaded environment, the implementation uses **Double-Checked Locking** with `synchronized` and `volatile`.

## Key idea

```java
Logger logger = Logger.getInstance();
```
