package ru.school.raspisanie6g
import android.app.Activity
import android.os.Bundle
import android.widget.TextView
class MainActivity:Activity(){override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(TextView(this).apply{ text="Расписание 6Г — среда\n\n6 · 12:40–13:20 Английский · 404\n7 · 13:30–14:10 Русский · 407\n8 · 14:25–15:05 Русский · 407\n9 · 15:20–16:00 Регионоведение · 302\n10 · 16:10–16:50 ИЗО · 101\n11 · 16:55–17:35 География · 406\n\nУдержи виджет на рабочем столе и потяни за край, чтобы изменить размер.";textSize=18f;setPadding(30,40,30,30)})}}