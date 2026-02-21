package icu.takeneko.kmpm

import net.fabricmc.api.ModInitializer
import org.apache.logging.log4j.LogManager

object KmpMFabric : ModCommonMain(), ModInitializer {

    override fun onInitialize() {
        logger.info("Hello Fabric world!")
        onModConstruct()
    }
}