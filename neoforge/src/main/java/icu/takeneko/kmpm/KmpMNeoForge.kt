package icu.takeneko.kmpm

import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ModCommonMain.MODID)
class KmpMNeoForge(private val modEventBus: IEventBus, private val modContainer: ModContainer): ModCommonMain() {

    init {
        logger.info("Hello NeoForge world!")
        onModConstruct()
    }
}
