# MSA Quiz

**Author:** Misbau Saidu Adamu

Android quiz app written in Kotlin. It asks 10 multiple-choice questions about Java, Kotlin and Android.

Based on the Android Knowledge tutorial "Quiz App in Android Studio using Kotlin": https://youtu.be/pXZR0QiwvrU

## Run it

1. In Android Studio choose **File > Open** and select this `QuizApp` folder.
2. Wait for the Gradle sync to finish (the first one downloads files and is slow).
3. Connect an Android phone (Android 8 or newer) with USB debugging on, or start an emulator.
4. Press **Run**.

## How it works

The code is in `app/src/main/java/com/example/quizapp`:

- `MainActivity.kt`: home screen with the best score and the About box.
- `QuizActivity.kt`: the quiz itself. Comments are numbered to follow the tutorial's 12 steps.
- `ResultActivity.kt`: final score, best score and Play again (step 10).
- `Question.kt`: the list of questions. Edit this file to change the quiz.
- `BestScore.kt`: saves the best score on the phone.

The screens are in `app/src/main/res/layout`, and the colours and styles are in `app/src/main/res/values`.

## Added to the tutorial version

- Home and results screens, with an original logo and colour scheme.
- 10 questions in a random order each round, with a progress bar and live score.
- A best score that is kept after the app is closed.
- Correct and wrong answers are marked with a tick or cross as well as colour.
- Extra taps are ignored while an answer is showing, so a question cannot be scored twice.
- A warning before leaving a quiz that is in progress.
