package me.owdding.skyblockrpc.config

import com.teamresourceful.resourcefulconfig.api.types.info.ResourcefulConfigLink
import com.teamresourceful.resourcefulconfigkt.api.ConfigKt
import me.owdding.skyblockrpc.SkyBlockRPC
import me.owdding.skyblockrpc.compat.SkyOceanCompat
import me.owdding.skyblockrpc.rpc.Buttons
import me.owdding.skyblockrpc.rpc.DynamicElement
import me.owdding.skyblockrpc.rpc.Element

object Config : ConfigKt("skyblock-rpc/config") {

    override val name = Literal("SkyBlock Discord Rich Presence")
    override val description = Literal("v${SkyBlockRPC.VERSION}")
    override val links: Array<ResourcefulConfigLink> = arrayOf(
        ResourcefulConfigLink.create(
            "https://discord.gg/FsRc2GUwZR",
            "discord",
            Literal("Discord"),
        ),
        ResourcefulConfigLink.create(
            "https://modrinth.com/mod/skyblock-rpc",
            "modrinth",
            Literal("Modrinth"),
        ),
        ResourcefulConfigLink.create(
            "https://github.com/meowdding/skyblock-rpc",
            "code",
            Literal("GitHub"),
        ),
    )

    val primaryLine by draggable(Element.PURSE) {
        translation = "skyblockrpc.config.primary_line"
    }

    val secondaryLine by draggable(Element.ISLAND_AREA) {
        translation = "skyblockrpc.config.secondary_line"
    }

    val dynamicPriority by draggable(*DynamicElement.entries.toTypedArray()) {
        translation = "skyblockrpc.config.dynamic_priority"
    }

    var customText by string("Using SkyBlockRPC") {
        translation = "skyblockrpc.config.custom_text"
    }

    var timeBetweenRotations by int(15) {
        translation = "skyblockrpc.config.time_between_rotations"
        slider = true
        range = 5..60
    }

    val buttons by draggable(*Buttons.entries.toTypedArray()) {
        translation = "skyblockrpc.config.buttons"
    }

    val logo by enum(SkyBlockRPC.Logo.LOGO_TRANSPARENT) {
        translation = "skyblockrpc.config.logo"
    }

    val skyOceanTextReplacements by boolean(false) {
        this.condition = { SkyOceanCompat.hasSkyOcean }
        translation = "skyblockrpc.config.skyocean_text_replacements"
    }

    val clientId by string("1356650867939475756") {
        translation = "skyblockrpc.config.client_id"
    }

    val debug by boolean(false) {
        translation = "skyblockrpc.config.debug"
    }
}
