package pt.hybrid225.dashboard.vehicle

import java.time.Instant

/**
 * Common vehicle contract for Stellantis brands.
 *
 * Values are nullable because the connected service may not expose every
 * signal for every model, market, subscription or vehicle year.
 */
enum class StellantisBrand {
    CITROEN,
    PEUGEOT,
    DS_AUTOMOBILES,
    OPEL,
    VAUXHALL
}

data class VehicleIdentity(
    val brand: StellantisBrand,
    val model: String,
    val modelYear: Int?,
    val vin: String? = null
)

data class VehicleSnapshot(
    val identity: VehicleIdentity,
    val receivedAt: Instant,
    val isConnected: Boolean,
    val batteryLevelPercent: Int? = null,
    val electricRangeKm: Int? = null,
    val fuelRangeKm: Int? = null,
    val fuelLevelPercent: Int? = null,
    val odometerKm: Int? = null,
    val isCharging: Boolean? = null,
    val chargingPowerKw: Double? = null,
    val isLocked: Boolean? = null,
    val latitude: Double? = null,
    val longitude: Double? = null
)

data class VehicleCapabilities(
    val telemetry: Boolean = false,
    val trips: Boolean = false,
    val maintenance: Boolean = false,
    val wakeUp: Boolean = false,
    val climateControl: Boolean = false,
    val chargingControl: Boolean = false,
    val doorControl: Boolean = false,
    val lightsAndHorn: Boolean = false
)

enum class RemoteCommand {
    WAKE_UP,
    CLIMATE_START,
    CLIMATE_STOP,
    CHARGING_START,
    CHARGING_STOP,
    DOORS_LOCK,
    DOORS_UNLOCK,
    FLASH_LIGHTS,
    HONK
}

sealed interface VehicleConnectionState {
    data object NotConfigured : VehicleConnectionState
    data object Authenticating : VehicleConnectionState
    data object Connected : VehicleConnectionState
    data class NeedsReauthentication(val reason: String? = null) : VehicleConnectionState
    data class Unavailable(val reason: String) : VehicleConnectionState
}
