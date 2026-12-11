package co.stellarskys.nyahirunaddons.features.dungeon

import co.stellarskys.nyahirunaddons.NyahirunAddons
import co.stellarskys.nyahirunaddons.features.AutoRefill
import co.stellarskys.stella.annotations.Module
import co.stellarskys.stella.api.handlers.Signal.fakeMessage
import co.stellarskys.stella.api.handlers.Signal.sendCommand
import co.stellarskys.stella.events.core.DungeonEvent
import co.stellarskys.stella.features.Feature
import co.stellarskys.stella.api.zenith.client
import co.stellarskys.stella.events.core.TickEvent
import tech.thatgravyboat.skyblockapi.api.location.SkyBlockIsland

@Module
object AutoRefill : Feature("AutoRefill", island = SkyBlockIsland.THE_CATACOMBS) {
    private val autoRefillConfigs = listOf(
        Triple(AutoRefill.EnderPearl, "Ender Pearl", 16),
        Triple(AutoRefill.SuperboomTNT, "Superboom TNT", 64),
        Triple(AutoRefill.SpiritLeap, "Spirit Leap", 16),
        Triple(AutoRefill.InflatableJerry, "Inflatable Jerry", 64),
        Triple(AutoRefill.Decoy, "Decoy", 64)
    )

    private val commandQueue = ArrayDeque<String>()
    private var waitTicks = 0

    override fun initialize() {
        on<DungeonEvent.Start> {
            for ((enabled, name, max) in autoRefillConfigs) {
                if (!enabled) continue
                val itemCount = countItemByName(name)
                if (itemCount < max) {
                    val need = max - itemCount
                    commandQueue.add("gfs $name $need")
                }
            }
        }

        on<TickEvent.Server> {
            if (waitTicks > 0) {
                waitTicks--
                return@on
            }
            if (commandQueue.isNotEmpty()) {
                sendCommand(commandQueue.removeFirst())
                waitTicks = 40
            }
        }
    }

    private fun countItemByName(targetName: String): Int {
        var count = 0
        client.player?.inventory?.let {
            for (stack in it.nonEquipmentItems) {
                if (stack.isEmpty) continue
                val itemName = stack.hoverName.string
                if (itemName.contains(targetName)) {
                    count += stack.count
                }
            }
        }
        return count
    }
}
