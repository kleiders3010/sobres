package com.jurisgames.sobres.desktop

import com.jurisgames.sobres.ui.ES
import org.junit.Test
import java.io.File

/**
 * APP-RULE 292: every literal tr("...") text has a Spanish entry (Raíces 2026-11-29: a fork left 15 texts showing in
 * English with nothing failing). APP-RULE 300: no English key is written twice across the Spanish tables (mapOf keeps
 * the last silently; Sobres had 3, Raíces 5, Ciclo 7 on 2026-11-29). Texts passed through a value are not seen here.
 */
class EveryTextHasSpanishTest {
    private val roots = listOf("../shared/src", "../android/src/main", "src/main/kotlin").map(::File).filter { it.isDirectory }
    private val literal = Regex("""tr\("((?:[^"\\]|\\.)*)"""")
    private val tables: List<Map<String, String>> = listOf(ES)
    /** Keys a table keeps on purpose, with why. */
    private val twiceOnPurpose = mapOf<String, String>()

    private fun unescape(s: String) = s.replace("\\\"", "\"").replace("\\n", "\n").replace("\\\\", "\\")

    @Test
    fun everyLiteralTextHasSpanish() {
        val missing = sortedSetOf<String>()
        var texts = 0
        for (root in roots) root.walkTopDown().filter { it.isFile && it.extension == "kt" && it.name != "kt_ffi.kt" }.forEach { f ->
            for (m in literal.findAll(f.readText())) {
                texts++
                val en = unescape(m.groupValues[1])
                if (tables.none { en in it }) missing += "${f.name}: $en"
            }
        }
        check(texts > 50) { "found only $texts texts: is the scan looking in the right folders?" }
        check(missing.isEmpty()) { "no Spanish for:\n" + missing.joinToString("\n") }
    }

    @Test
    fun noEnglishKeyIsWrittenTwice() {
        val start = Regex("""val ES\w*: Map<String, String> = mapOf\(""")
        val entry = Regex(""""((?:[^"\\]|\\.)*)"\s+to(?:\s|$)""")
        val keys = mutableListOf<String>()
        File("../shared/src").walkTopDown().filter { it.isFile && it.extension == "kt" }.forEach { f ->
            val src = f.readText()
            for (m in start.findAll(src)) {
                val body = src.substring(m.range.last + 1).let { it.substring(0, it.indexOf("\n)").coerceAtLeast(0)) }
                keys += entry.findAll(body).map { it.groupValues[1] }
            }
        }
        check(keys.size > 50) { "found only ${keys.size} keys: is the scan reading the Spanish tables?" }
        val twice = keys.groupingBy { it }.eachCount().filter { it.value > 1 && it.key !in twiceOnPurpose }.keys
        check(twice.isEmpty()) { "written twice in the Spanish tables:\n" + twice.joinToString("\n") }
    }
}
