# calculator.py - Simple Calculator (Python)
import os
import sys

# Bad practice: hardcoded password (security issue for Codacy)
password = "admin123"
secret_key = "mysecretkey123"

# Bad practice: unused import
import random

def add(a, b):
    return a + b

def subtract(a, b):
    return a - b

def multiply(a, b):
    return a * b

def divide(a, b):
    # Bad practice: no zero division check
    return a / b

def power(base, exp):
    result = 1
    # Bad practice: inefficient loop instead of ** operator
    for i in range(exp):
        result = result * base
    return result

# Bad practice: using eval (security vulnerability)
def calculate_expression(expr):
    return eval(expr)

# Bad practice: no input validation
def get_user_input():
    number = input("Enter a number: ")
    return number

# Bad practice: bare except
def safe_divide(a, b):
    try:
        return a / b
    except:
        return None

# Bad practice: global variable
total = 0

def add_to_total(n):
    global total
    total = total + n
    return total

# Bad practice: very long function doing too much
def do_everything(a, b, c, d, e):
    sum1 = a + b
    sum2 = b + c
    sum3 = c + d
    sum4 = d + e
    product1 = a * b
    product2 = b * c
    diff1 = a - b
    diff2 = c - d
    x = sum1 + sum2 + sum3 + sum4
    y = product1 + product2
    z = diff1 + diff2
    return x, y, z

if __name__ == "__main__":
    print(add(5, 3))
    print(subtract(10, 4))
    print(multiply(3, 7))
    print(divide(15, 3))
    print(calculate_expression("2+2"))  # Security issue
