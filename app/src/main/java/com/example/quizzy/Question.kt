package com.example.quizzy

// 0 <= correctOption <= 3
internal class Question (val imageId: Int, val options: Array<String>, val correctOption: Int) {
    fun checkCorrectAnswer(option: Int) = (option == correctOption)
}

internal val questions = mutableListOf<Question>()

private val options1 = arrayOf("sin (x)", "- cos (x)", "tan (x)", "- sec (x)")
private val ques1 = Question(R.drawable.ques1, options1, 1)

private val options2 = arrayOf("e^x", "e^{-x}", "ln(x)", "x e^x")
private val ques2 = Question(R.drawable.ques2, options2, 0)

private val options3 = arrayOf("ln|x|", "1/x^2", "-1/x^2", "x")
private val ques3 = Question(R.drawable.ques3, options3, 0)

private val options4 = arrayOf("sec(x)", "tan(x)", "sec^2(x)", "sec(x) tan(x)")
private val ques4 = Question(R.drawable.ques4, options4, 0)

private val options5 = arrayOf("1 / (1 + x^2)", "arcsin(x)", "arctan(x)", "arccos(x)")
private val ques5 = Question(R.drawable.ques5, options5, 2)

fun loadQuestions() {
    val arr = arrayOf(ques1, ques2, ques3, ques4, ques5)
    questions.addAll(arr)
}