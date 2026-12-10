package com.yasserdev.sehti.docs

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ReleaseDocumentationTest {
    @Test
    fun screenshotEvidenceIsRealCompactPngSet() {
        val directory = findProjectDirectory("docs/screenshots")
        assertNotNull("Screenshot evidence directory must be present", directory)
        val screenshots = directory!!.listFiles { file -> file.extension == "png" }
            .orEmpty()
            .sortedBy(File::getName)

        assertTrue("At least 20 real screenshots are required", screenshots.size >= 20)
        assertEquals(screenshots.size, screenshots.map(File::getName).distinct().size)
        screenshots.forEach { screenshot ->
            assertTrue(
                "Unexpected screenshot filename: ${screenshot.name}",
                screenshot.name.matches(Regex("\\d{2}-[a-z0-9-]+\\.png")),
            )
            val bytes = screenshot.readBytes()
            assertTrue("Screenshot is too small to be a PNG: ${screenshot.name}", bytes.size > 24)
            assertTrue(
                "Screenshot has no PNG signature: ${screenshot.name}",
                bytes.copyOfRange(0, PNG_SIGNATURE.size).contentEquals(PNG_SIGNATURE),
            )
            assertEquals("Unexpected width for ${screenshot.name}", 720, readBigEndianInt(bytes, 16))
            assertEquals("Unexpected height for ${screenshot.name}", 1280, readBigEndianInt(bytes, 20))
        }
    }

    @Test
    fun readmesLinkExistingScreenshotsAndDiscloseReviewStatus() {
        val screenshotDirectory = findProjectDirectory("docs/screenshots")
        assertNotNull(screenshotDirectory)
        val reviewMarkers = mapOf(
            "README.md" to "not independently clinically reviewed",
            "README.fr.md" to "n’a pas encore fait l’objet d’une relecture clinique indépendante",
            "README.ar.md" to "لم يخضع بعد لمراجعة سريرية مستقلة",
        )

        reviewMarkers.forEach { (path, reviewMarker) ->
            val readme = findProjectFile(path)
            assertNotNull("Missing $path", readme)
            val raw = readme!!.readText()
            val linkedScreenshots = SCREENSHOT_LINK.findAll(raw)
                .map { it.groupValues[1] }
                .toList()
            assertTrue("$path must show a curated screenshot subset", linkedScreenshots.size >= 6)
            linkedScreenshots.forEach { filename ->
                assertTrue(
                    "$path links a missing screenshot: $filename",
                    File(screenshotDirectory, filename).isFile,
                )
            }
            assertTrue("$path must retain the medical-review boundary", raw.contains(reviewMarker))
        }

        val screenshotNotes = findProjectFile("docs/screenshots/README.md")
        assertNotNull(screenshotNotes)
        val notes = screenshotNotes!!.readText()
        assertTrue(notes.contains("explicitly fictional"))
        assertTrue(notes.contains("not proof of independent clinical or translation review"))

        val changelog = findProjectFile("CHANGELOG.md")
        assertNotNull(changelog)
        assertTrue(changelog!!.readText().contains("No content is represented as clinically reviewed"))
    }

    private fun readBigEndianInt(bytes: ByteArray, offset: Int): Int =
        ((bytes[offset].toInt() and 0xff) shl 24) or
            ((bytes[offset + 1].toInt() and 0xff) shl 16) or
            ((bytes[offset + 2].toInt() and 0xff) shl 8) or
            (bytes[offset + 3].toInt() and 0xff)

    private fun findProjectDirectory(relativePath: String): File? =
        generateSequence(File(requireNotNull(System.getProperty("user.dir")))) { it.parentFile }
            .map { File(it, relativePath) }
            .firstOrNull(File::isDirectory)

    private fun findProjectFile(relativePath: String): File? =
        generateSequence(File(requireNotNull(System.getProperty("user.dir")))) { it.parentFile }
            .map { File(it, relativePath) }
            .firstOrNull(File::isFile)

    private companion object {
        val PNG_SIGNATURE = byteArrayOf(
            0x89.toByte(), 0x50, 0x4e, 0x47, 0x0d, 0x0a, 0x1a, 0x0a,
        )
        val SCREENSHOT_LINK = Regex("docs/screenshots/(\\d{2}-[a-z0-9-]+\\.png)")
    }
}
