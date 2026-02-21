package icu.takeneko.kmpm

import com.mojang.logging.LogUtils
import org.slf4j.Logger

open class ModCommonMain {
    protected val logger: Logger = LogUtils.getLogger()

    fun onModConstruct() {

    }

    companion object {
        // Define mod id in a common place for everything to reference
        const val MODID: String = "kmpminecraft"
    }
}