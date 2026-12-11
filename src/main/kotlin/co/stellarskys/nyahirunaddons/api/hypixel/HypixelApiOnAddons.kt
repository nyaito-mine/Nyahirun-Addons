package co.stellarskys.nyahirunaddons.api.hypixel

import co.stellarskys.nyahirunaddons.NyahirunAddons
import co.stellarskys.stella.Stella
import co.stellarskys.stella.api.handlers.Chronos
import co.stellarskys.stella.api.handlers.Chronos.millis
import co.stellarskys.stella.api.handlers.Quasar
import co.stellarskys.stella.api.hypixel.SkyblockResponse
import com.google.gson.JsonParser
import kotlinx.coroutines.launch

object HypixelApiOnAddons {
    private val ProfileCache = TtlCache<String, SkyblockResponse.SkyblockMember>(5 * 60 * 1000L)

    fun fetchSkyblockProfile(
        uuid: String,
        cacheMs: Long = 300_000L,
        force: Boolean = false,
        onResult: (SkyblockResponse.SkyblockMember?) -> Unit
    ) {
        if (!force) {
            ProfileCache.get(uuid, cacheMs)?.let {
                onResult(it)
                return
            }
        }

        val apiUrl = "${NyahirunAddons.API}/skyblock/profiles?uuid=$uuid"
        val url = if (force) "$apiUrl&t=${System.currentTimeMillis()}" else apiUrl

        Stella.scope.launch {
            val result = Quasar.fetchString(url).mapCatching { body -> parseResponse(body) }
            result.onSuccess { response ->
                val member = response.getActiveMember(uuid)
                if (member != null) {
                    ProfileCache.put(uuid, member)
                }
                onResult(member)
            }.onFailure { error ->
                NyahirunAddons.LOGGER.warn("Failed to fetch SkyBlock profile for {}", uuid, error)
                onResult(null)
            }
        }
    }

    // Stella declares perks as Map<String, Any>, which Gson fails to parse when values are booleans.
    private fun parseResponse(body: String): SkyblockResponse {
        val root = JsonParser.parseString(body).asJsonObject
        root.getAsJsonArray("profiles")?.forEach { profile ->
            profile.asJsonObject.getAsJsonObject("members")?.entrySet()?.forEach { (_, member) ->
                val memberObj = member.asJsonObject
                memberObj.getAsJsonObject("player_data")?.remove("perks")
                memberObj.getAsJsonObject("jacobs_contest")?.remove("perks")
            }
        }
        return Quasar.gson.fromJson(root, SkyblockResponse::class.java)
    }

    class TtlCache<K, V>(private val defaultExpiryMs: Long) {
        private val data = mutableMapOf<K, Pair<Chronos.SimpleTimeMark, V>>()

        fun get(key: K, cacheMs: Long = defaultExpiryMs): V? {
            val entry = data[key] ?: return null
            if (entry.first.since.millis > cacheMs) {
                data.remove(key)
                return null
            }
            return entry.second
        }

        fun put(key: K, value: V) {
            data[key] = Chronos.now to value
        }

        fun cleanup() {
            data.entries.removeIf { it.value.first.since.millis > defaultExpiryMs }
        }
    }
}