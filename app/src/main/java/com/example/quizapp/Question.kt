package com.example.quizapp

// One quiz question. correctAnswer is the position (0, 1 or 2) of the right option.
data class Question(
    val topic: String,
    val text: String,
    val options: List<String>,
    val correctAnswer: Int
)

// To change the quiz, edit this list.
val allQuestions = listOf(
    Question("Java", "Which company originally developed Java?",
        listOf("Oracle", "Sun Microsystems", "Microsoft"), 1),
    Question("Kotlin", "Which language did Google announce as preferred for Android in 2019?",
        listOf("Java", "C#", "Kotlin"), 2),
    Question("Java", "What does JVM stand for?",
        listOf("Java Virtual Machine", "Java Variable Method", "Joint Virtual Memory"), 0),
    Question("Kotlin", "Which Kotlin keyword declares a read-only variable?",
        listOf("var", "let", "val"), 2),
    Question("Java", "Which Java keyword is used to inherit from a class?",
        listOf("extends", "implements", "inherits"), 0),
    Question("Java", "What is the index of the first element in an array?",
        listOf("1", "0", "-1"), 1),
    Question("Android", "Which method is called first when an Activity is created?",
        listOf("onStart()", "onResume()", "onCreate()"), 2),
    Question("Android", "Which file lists an app's activities and permissions?",
        listOf("AndroidManifest.xml", "build.gradle.kts", "strings.xml"), 0),
    Question("Java", "Which Java type stores true or false?",
        listOf("int", "boolean", "char"), 1),
    Question("Kotlin", "Which operator is Kotlin's safe call operator?",
        listOf("?.", "!!", "::"), 0)
)
