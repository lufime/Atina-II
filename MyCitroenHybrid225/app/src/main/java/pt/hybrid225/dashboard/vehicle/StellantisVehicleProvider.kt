package pt.hybrid225.dashboard.vehicle

/**
 * Brand-independent boundary between the Android UI and a vehicle service.
 *
 * A concrete PSA/Stellantis implementation must be added only after its
 * authentication flow and service terms have been reviewed. Do not pass
 * account passwords or safety PINs through this interface.
 */
interface StellantisVehicleProvider {
    suspend fun connectionState(): VehicleConnectionState

    suspend fun availableVehicles(): List<VehicleIdentity>

    suspend fun readSnapshot(vehicle: VehicleIdentity): VehicleSnapshot

    suspend fun capabilities(vehicle: VehicleIdentity): VehicleCapabilities

    /**
     * Remote operations must be invoked only after an explicit user action
     * and a confirmation step in the UI.
     */
    suspend fun sendCommand(
        vehicle: VehicleIdentity,
        command: RemoteCommand,
        explicitlyConfirmed: Boolean
    ): Result<Unit>
}
