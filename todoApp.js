// todoApp.js - Simple Todo App (JavaScript)

// Bad practice: using var instead of let/const
var todos = [];
var nextId = 1;

// Bad practice: hardcoded API key (security issue)
var API_KEY = "sk-abc123secret456key789";
var DB_PASSWORD = "password123";

// Bad practice: == instead of ===
function findTodo(id) {
    for (var i = 0; i < todos.length; i++) {
        if (todos[i].id == id) {   // should be ===
            return todos[i];
        }
    }
    return null;
}

// Bad practice: no input validation
function addTodo(title, description) {
    var todo = {
        id: nextId++,
        title: title,
        description: description,
        completed: false,
        createdAt: new Date()
    };
    todos.push(todo);
    return todo;
}

function deleteTodo(id) {
    var index = -1;
    for (var i = 0; i < todos.length; i++) {
        if (todos[i].id == id) {
            index = i;
        }
    }
    if (index > -1) {
        todos.splice(index, 1);
    }
}

function updateTodo(id, newTitle) {
    var todo = findTodo(id);
    if (todo != null) {      // should be !== null
        todo.title = newTitle;
    }
}

function completeTodo(id) {
    var todo = findTodo(id);
    todo.completed = true;   // Bad: no null check
}

// Bad practice: using innerHTML directly (XSS vulnerability)
function displayTodo(todo) {
    document.getElementById('output').innerHTML = todo.title;
}

// Bad practice: using eval
function runDynamicCode(code) {
    eval(code);
}

// Bad practice: callback hell
function loadData(callback1, callback2, callback3) {
    setTimeout(function() {
        callback1(function() {
            setTimeout(function() {
                callback2(function() {
                    setTimeout(function() {
                        callback3();
                    }, 1000);
                });
            }, 1000);
        });
    }, 1000);
}

// Bad practice: unused variables
function calculate() {
    var unusedVar1 = 10;
    var unusedVar2 = 20;
    var result = 5 + 5;
    return result;
}

// Bad: console.log left in production code
console.log("App started");
console.log("API Key:", API_KEY);

// Bad practice: no error handling
function fetchData(url) {
    fetch(url)
        .then(response => response.json())
        .then(data => {
            displayTodo(data);
        });
        // missing .catch()
}
