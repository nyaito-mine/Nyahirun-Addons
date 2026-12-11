package co.stellarskys.nyahirunaddons.events.compat

import co.stellarskys.stella.annotations.Module
import co.stellarskys.stella.events.EventBus
import co.stellarskys.nyahirunaddons.events.core.PartyInfoEvent as onPartyInfo
import tech.thatgravyboat.skyblockapi.api.SkyBlockAPI
import tech.thatgravyboat.skyblockapi.api.events.base.Subscription
import tech.thatgravyboat.skyblockapi.api.events.hypixel.PartyInfoEvent

@Module
object SkyblockAPI {
    init {
        SkyBlockAPI.eventBus.register(this)
    }

    @Subscription
    fun onPartyInfo(event: PartyInfoEvent) {
        EventBus.post(onPartyInfo.Update(event.inParty, event.members))
    }
}