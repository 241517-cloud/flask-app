# Code Analysis Test Repository

This repository contains sample code files in multiple programming languages used for **Static Code Analysis** testing with **Codacy**.

## Files Included

| File | Language | Purpose |
|------|----------|---------|
| `app.py` | Python | Flask Web Application |
| `calculator.py` | Python | Calculator with intentional code issues |
| `todoApp.js` | JavaScript | Todo App with security vulnerabilities |
| `StudentManager.java` | Java | Student Management with SQL issues |

## Issues Intentionally Added (for Codacy Testing)

### Security Issues
- Hardcoded passwords and API keys
- SQL Injection vulnerabilities
- Use of `eval()` in Python and JavaScript
- XSS vulnerability via `innerHTML`

### Code Quality Issues
- Unused variables and imports
- Missing error handling
- Global variables
- Bare except blocks
- Missing null checks

### Code Style Issues
- Using `var` instead of `let/const` in JavaScript
- Using `==` instead of `===`
- String comparison with `==` in Java
- Overly long methods

## Purpose

These files are used to demonstrate how **Codacy** detects:
- Security vulnerabilities
- Code smells
- Coding standard violations
- Potential bugs

## Lab: Static and Dynamic Code Analysis
- **Static Analysis Tool:** Codacy
- **Dynamic Analysis Tool:** OWASP ZAP
