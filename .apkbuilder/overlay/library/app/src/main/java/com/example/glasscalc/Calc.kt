package com.example.glasscalc

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.math.BigDecimal
import java.math.MathContext
import java.util.Locale
import kotlin.math.abs

val OPS = listOf("÷", "×", "−", "+")

fun raw(n: Double): String {
    if (!n.isFinite()) return "Error"
    if (abs(n) >= 1e15 || (n != 0.0 && abs(n) < 1e-9)) return String.format(Locale.US, "%.6e", n)
    return BigDecimal(n).round(MathContext(12)).stripTrailingZeros().toPlainString()
}

fun fmt(s: String): String {
    if (s == "Error" || s.contains('e')) return s
    val neg = s.startsWith("-")
    val body = if (neg) s.drop(1) else s
    val i = body.substringBefore('.')
    val d = if (body.contains('.')) "." + body.substringAfter('.') else ""
    val grouped = i.reversed().chunked(3).joinToString(",").reversed()
    return (if (neg) "−" else "") + grouped + d
}

/** منطق الحاسبة (نفس سلوك حاسبة iOS: عمليات متسلسلة، نسبة، تغيير الإشارة). */
class Calc {
    var cur by mutableStateOf("0"); private set
    var prev by mutableStateOf<Double?>(null); private set
    var op by mutableStateOf<String?>(null); private set
    var fresh by mutableStateOf(false); private set
    var line by mutableStateOf(""); private set
    val history = mutableStateListOf<Pair<String, String>>()

    val clearLabel get() = if (cur != "0" && !fresh) "C" else "AC"
    val exprLine get() = prev?.let { p -> op?.let { fmt(raw(p)) + " " + it } } ?: line

    private fun apply(o: String, a: Double, b: Double) = when (o) {
        "÷" -> a / b; "×" -> a * b; "−" -> a - b; else -> a + b
    }

    private fun reset() { cur = "0"; prev = null; op = null; fresh = false; line = "" }

    private fun startFresh() { cur = "0"; fresh = false; if (op == null) line = "" }

    private fun chain() {
        val r = apply(op!!, prev!!, cur.toDouble())
        prev = r; cur = raw(r)
        if (cur == "Error") { reset(); cur = "Error"; fresh = true }
    }

    fun back() {
        if (fresh || cur == "Error") return
        cur = if (cur.length > 1 && !(cur.length == 2 && cur[0] == '-')) cur.dropLast(1) else "0"
    }

    fun loadResult(expr: String, result: String) {
        cur = result; prev = null; op = null; fresh = true; line = "$expr ="
    }

    fun press(k: String) {
        when {
            k.length == 1 && k[0].isDigit() -> {
                if (fresh) startFresh()
                if (cur == "Error") cur = "0"
                if (cur.replace("-", "").replace(".", "").length < 10)
                    cur = when (cur) { "0" -> k; "-0" -> "-$k"; else -> cur + k }
            }
            k == "." -> {
                if (fresh) startFresh()
                if (!cur.contains('.')) cur += "."
            }
            k in OPS -> {
                if (cur == "Error") return
                if (op != null && !fresh) { chain(); if (cur == "Error") return }
                else if (op == null) prev = cur.toDouble()
                op = k; fresh = true
            }
            k == "=" -> {
                val o = op ?: return
                val a = prev ?: return
                val b = cur.toDouble()
                chain()
                if (cur != "Error") {
                    val e = fmt(raw(a)) + " " + o + " " + fmt(raw(b))
                    history.add(0, e to cur)
                    if (history.size > 50) history.removeAt(history.lastIndex)
                    line = "$e ="
                }
                prev = null; op = null; fresh = true
            }
            k == "ac" -> if (cur != "0" && !fresh) cur = "0" else reset()
            k == "sign" -> if (cur != "0" && cur != "Error") cur = if (cur.startsWith("-")) cur.drop(1) else "-$cur"
            k == "pct" -> {
                if (cur == "Error") return
                val v = cur.toDouble()
                val p = prev
                cur = raw(if (p != null && (op == "+" || op == "−")) p * v / 100 else v / 100)
                fresh = false
            }
        }
    }
}
