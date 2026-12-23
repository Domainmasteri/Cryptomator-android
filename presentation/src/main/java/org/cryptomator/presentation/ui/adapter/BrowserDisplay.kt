package org.cryptomator.presentation.ui.adapter

import org.cryptomator.presentation.R
import org.cryptomator.presentation.model.CloudFileModel
import org.cryptomator.presentation.model.CloudNodeModel
import org.cryptomator.util.file.MimeTypes

internal data class BrowserDisplay(val grid: Boolean = false, val previews: Boolean = false) {

	val layout: Int
		get() = if (grid) R.layout.item_browse_files_tile else R.layout.item_browse_files_node

	fun columns(availableWidth: Int, tileWidth: Int): Int = if (grid) (availableWidth / tileWidth).coerceAtLeast(1) else 1

	/** Both a cached thumbnail and a request for a missing one must obey the same preference. */
	fun previewImage(node: CloudNodeModel<*>, mimeTypes: MimeTypes): CloudFileModel? {
		return (node as? CloudFileModel)?.takeIf { previews && mimeTypes.isImage(it.name) }
	}
}
