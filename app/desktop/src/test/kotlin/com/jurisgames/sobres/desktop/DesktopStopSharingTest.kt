package com.jurisgames.sobres.desktop

import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.jurisgames.sobres.core.KtNode
import com.jurisgames.sobres.core.NodeOptions
import com.jurisgames.sobres.core.Platform
import com.jurisgames.sobres.ui.SobresApp
import org.junit.After
import org.junit.Rule
import org.junit.Test
import java.io.File
import java.nio.file.Files

/** Olla U-O8, swept: while nobody has joined, Stop sharing puts a shared list back on this device alone (APP-RULE 152). */
class DesktopStopSharingTest {
    @get:Rule
    val rule = createComposeRule()
    private val nodes = mutableListOf<KtNode>()

    @After
    fun stop() = nodes.forEach { runCatching { it.close() } }

    private fun node(): KtNode {
        val home = Files.createTempDirectory("kt-unshare").toFile()
        val options = NodeOptions(Platform.DESKTOP, listOf("ws://127.0.0.1:9"), false, false, "127.0.0.1:0", "", "")
        return KtNode.open(File(home, "identity").path, File(home, "data").path, System.getProperty("kt.worker"), options).also { nodes += it }
    }

    private fun has(tag: String) = rule.onAllNodes(hasTestTag(tag), useUnmergedTree = true).fetchSemanticsNodes().isNotEmpty()

    @Test
    fun sharingCanBeStoppedUntilSomeoneJoins() {
        val n = node()
        val l = n.createList(null, "Ours")
        val shared = n.shareList(l.id)
        check(n.groups().find { it.id == shared.groupId }?.personal == false) { "shared first" }
        File(n.dataDir(), "ui-last-list").writeText(shared.id)
        rule.setContent { SobresApp(n) }
        rule.waitUntil(5_000) { has("stopShare") }
        rule.onNodeWithTag("stopShare").performClick()
        rule.waitUntil(5_000) { !has("stopShare") }
        val now = n.lists().single { it.name == "Ours" }
        check(n.groups().find { it.id == now.groupId }?.personal == true) { "back in the personal group" }
        check(runCatching { n.unshareList(now.id) }.getOrNull()?.id == now.id) { "a personal list stays as it is" }
    }
}
