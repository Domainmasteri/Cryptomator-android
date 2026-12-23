package org.cryptomator.presentation.ui.adapter

import org.cryptomator.domain.CachedVaultFile
import org.cryptomator.domain.CachedVaultFolder
import org.cryptomator.presentation.R
import org.cryptomator.presentation.model.CloudFileModel
import org.cryptomator.presentation.util.FileIcon
import org.cryptomator.util.file.MimeTypes
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verifyNoInteractions
import org.mockito.kotlin.whenever
import java.io.File
import java.util.Date

class BrowserDisplayTest {

	private val mimeTypes: MimeTypes = mock()

	@Test
	fun `list is the default and tiles get a separate recycling pool`() {
		val list = BrowserDisplay()
		val grid = BrowserDisplay(grid = true)

		assertEquals(R.layout.item_browse_files_node, list.layout)
		assertNotEquals(list.layout, grid.layout)
		assertEquals(1, list.columns(900, 156))
		assertEquals(1, grid.columns(0, 156))
		assertEquals(1, grid.columns(311, 156))
		assertEquals(2, grid.columns(312, 156))
		assertEquals(5, grid.columns(900, 156))
	}

	@Test
	fun `neither layout requests missing previews or shows cached ones unless enabled`() {
		for (grid in listOf(false, true)) {
			val display = BrowserDisplay(grid)
			assertNull(display.previewImage(image(null), mimeTypes))
			assertNull(display.previewImage(image(File("cached.jpg")), mimeTypes))
		}
		verifyNoInteractions(mimeTypes)
	}

	@Test
	fun `enabling previews leaves the layout unchanged and only accepts image files`() {
		val image = image(null)
		whenever(mimeTypes.isImage(image.name)).thenReturn(true)
		for (grid in listOf(false, true)) {
			val display = BrowserDisplay(grid, previews = true)
			assertEquals(BrowserDisplay(grid).layout, display.layout)
			assertSame(image, display.previewImage(image, mimeTypes))
			assertNull(display.previewImage(image(null, "notes.txt"), mimeTypes))
		}
	}

	private fun image(thumbnail: File?, name: String = "image.jpg"): CloudFileModel {
		val folder = CachedVaultFolder(null, "/a")
		return CloudFileModel(CachedVaultFile(folder, name, 12, Date(0), CachedVaultFile.Upload.NONE, thumbnail), FileIcon.IMAGE)
	}
}
