package com.doro.terminal.shell.linux

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class HuskRuntimeChipPatchTest {
    @Test
    fun adreno720EnablesTurnipSysmemAndWritesGpuModel() {
        val temp = Files.createTempDirectory("linuxhub-adreno720").toFile()
        try {
            val rootfs = File(temp, "rootfs").apply { mkdirs() }
            val runtime = HuskRuntime(rootfsDir = rootfs, baseDir = temp)

            val patches = runtime.chipPatchLines("Adreno (TM) 720")
            assertTrue(patches.contains("!TU_DEBUG=sysmem"))
            assertEquals("Adreno (TM) 720", File(rootfs, "etc/husk/gpu-model").readText().trim())

            val shortPatches = runtime.chipPatchLines("Adreno720")
            assertTrue(shortPatches.contains("!TU_DEBUG=sysmem"))
        } finally {
            temp.deleteRecursively()
        }
    }
}
