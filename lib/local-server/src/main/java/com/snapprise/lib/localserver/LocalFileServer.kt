package com.snapprise.lib.localserver

import fi.iki.elonen.NanoHTTPD

/**
 * Local HTTP server for serving photos to clients via QR code.
 * Wraps NanoHTTPD to provide a simple file serving endpoint.
 */
class LocalFileServer(
    port: Int = DEFAULT_PORT
) : NanoHTTPD(port) {

    private var servingDirectory: String? = null

    fun setServingDirectory(path: String) {
        servingDirectory = path
    }

    override fun serve(session: IHTTPSession): Response {
        val uri = session.uri

        if (uri == "/" || uri.isNullOrBlank()) {
            return newFixedLengthResponse(
                Response.Status.OK,
                MIME_HTML,
                "<html><body><h1>SNAPPRISE Photo Server</h1></body></html>"
            )
        }

        // TODO: Implement file serving from servingDirectory
        return newFixedLengthResponse(
            Response.Status.NOT_FOUND,
            MIME_PLAINTEXT,
            "File not found"
        )
    }

    companion object {
        const val DEFAULT_PORT = 8080
    }
}
