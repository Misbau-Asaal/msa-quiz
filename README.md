# MSA Quiz

**Author:** Misbau Saidu Adamu

Android quiz app written in Kotlin. It asks 10 multiple-choice questions about Java, Kotlin and Android.

Based on the Android Knowledge tutorial "Quiz App in Android Studio using Kotlin": https://youtu.be/pXZR0QiwvrU

## Screenshots

Taken on a Samsung A05.

| Home | Right answer | Wrong answer |
| :---: | :---: | :---: |
| <img src="docs/screenshots/home.png" width="220" alt="Home screen with the M logo, best score 10 / 10 and a Start quiz button"> | <img src="docs/screenshots/right-answer.png" width="220" alt="Question 4 of 10 with the right option in green and a score of 3"> | <img src="docs/screenshots/wrong-answer.png" width="220" alt="Question 7 of 10 with the chosen option in red and the right option in green"> |

| Score going up | Result: 7 out of 10 | Result: full score |
| :---: | :---: | :---: |
| <img src="docs/screenshots/score-up.png" width="220" alt="Question 5 of 10 with the right option in green and a score of 4"> | <img src="docs/screenshots/result-7.png" width="220" alt="Results screen: 7 out of 10, Good effort, best score 10 / 10"> | <img src="docs/screenshots/result-10.png" width="220" alt="Results screen: 10 out of 10, Excellent work, best score 10 / 10"> |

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
