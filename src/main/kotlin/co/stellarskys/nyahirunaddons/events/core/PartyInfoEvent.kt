package co.stellarskys.nyahirunaddons.events.core

import co.stellarskys.stella.api.events.Event
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPartyInfoPacket.PartyMember
import java.util.UUID

sealed class PartyInfoEvent {
    class Update(
        val inParty: Boolean,
        val members: Map<UUID, PartyMember>
    ) : Event()
}