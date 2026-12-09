package me.owdding.skyblockrpc.compat

import me.owdding.skyblockrpc.config.Config
import net.fabricmc.loader.api.FabricLoader
import net.minecraft.network.chat.Component
import tech.thatgravyboat.skyblockapi.utils.text.Text.asComponent
import tech.thatgravyboat.skyblockapi.utils.text.TextProperties.stripped
import java.util.function.UnaryOperator

object SkyOceanCompat {

    @Suppress("UNCHECKED_CAST")
    private val replacer: UnaryOperator<Component>? by lazy {
        FabricLoader.getInstance().getEntrypoints(
            "skyocean:apply_text_replacements",
            UnaryOperator::class.java
        ).firstOrNull() as? UnaryOperator<Component>
    }

    fun replace(text: String): String {
        if (!Config.skyOceanTextReplacements) return text
        return replacer?.apply(text.asComponent())?.stripped ?: text
    }

    val hasSkyOcean: Boolean by lazy {
        FabricLoader.getInstance().isModLoaded("skyocean")
    }


}
