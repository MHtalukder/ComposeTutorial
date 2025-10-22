package com.probeshpath.composetutorial.data.repository

import com.probeshpath.composetutorial.data.model.Message

class MessageRepository {

    // Mock data source (later can replace with API or Database)
    fun getMessages(): List<Message> {
        return listOf(
            Message(1, "Android", "Jetpack Compose makes UI development easier."),
            Message(2, "Kotlin", "It’s a concise and safe language."),
            Message(3, "Jetpack", "Compose is declarative and modern."),
            Message(4,
                "Lexi",
                "Test...Test...Test..."
            ),
            Message(5,
                "Lexi",
                """List of Android versions:
            |Android KitKat (API 19)
            |Android Lollipop (API 21)
            |Android Marshmallow (API 23)
            |Android Nougat (API 24)
            |Android Oreo (API 26)
            |Android Pie (API 28)
            |Android 10 (API 29)
            |Android 11 (API 30)
            |Android 12 (API 31)""".trim()
            ),
            Message(6,
                "Lexi",
                """I think Kotlin is my favorite programming language.
            |It's so much fun!""".trim()
            ),
            Message(7,
                "Lexi",
                "Searching for alternatives to XML layouts..."
            ),
            Message(8,
                "Lexi",
                """Hey, take a look at Jetpack Compose, it's great!
            |It's the Android's modern toolkit for building native UI.
            |It simplifies and accelerates UI development on Android.
            |Less code, powerful tools, and intuitive Kotlin APIs :)""".trim()
            ),
            Message(9,
                "Lexi",
                "It's available from API 21+ :)"
            ),
            Message(10,
                "Lexi",
                "Writing Kotlin for UI seems so natural, Compose where have you been all my life?"
            ),
            Message(11,
                "Lexi",
                "Android Studio next version's name is Arctic Fox"
            ),
            Message(12,
                "Lexi",
                "Android Studio Arctic Fox tooling for Compose is top notch ^_^"
            ),
            Message(13,
                "Lexi",
                "I didn't know you can now run the emulator directly from Android Studio"
            ),
            Message(14,
                "Lexi",
                "Compose Previews are great to check quickly how a composable layout looks like"
            ),
            Message(15,
                "Lexi",
                "Previews are also interactive after enabling the experimental setting"
            ),
            Message(16,
                "Lexi",
                "Have you tried writing build.gradle with KTS?"
            ),

        )
    }
}