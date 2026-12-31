public package com.demo.upimesh.service;

import com.demo.upimesh.model.MeshPacket;
import com.demo.upimesh.model.DeviceMetrics;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** .
 * A simulated phone in the mesh. Holds packets it has seen.
 *
 * In the real system, this state would be on a physical Android device,
 * with packets exchanged via BLE GATT characteristics.
 */
public class VirtualDevice {

    private final String deviceId;
    private String displayName;
    private volatile boolean hasInternet;
    private volatile double x;
    private volatile double y;
    private volatile double communicationRange;
    private volatile boolean bluetoothPeer;
    private final Map<String, MeshPacket> heldPackets = new ConcurrentHashMap<>();
    private volatile DeviceMetrics metrics;

    public VirtualDevice(String deviceId, boolean hasInternet) {
        this(deviceId, deviceId, hasInternet, 0, 0, 10,
                new DeviceMetrics(85, -60, 0.92, 0, 120, true));
    }

    public VirtualDevice(String deviceId, boolean hasInternet, DeviceMetrics metrics) {
        this(deviceId, deviceId, hasInternet, 0, 0, 10, metrics);
    }

    public VirtualDevice(String deviceId, String displayName, boolean hasInternet,
                         double x, double y, double communicationRange,
                         DeviceMetrics metrics) {
        this.deviceId = deviceId;
        this.displayName = displayName;
        this.hasInternet = hasInternet;
        this.x = x;
        this.y = y;
        this.communicationRange = communicationRange;
        this.metrics = metrics;
    }

    public String getDeviceId() { return deviceId; }
    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }
    public boolean hasInternet() { return hasInternet; }
    public void setHasInternet(boolean hasInternet) { this.hasInternet = hasInternet; }
    public double getX() { return x; }
    public double getY() { return y; }
    public void setPosition(double x, double y) { this.x = x; this.y = y; }
    public double getCommunicationRange() { return communicationRange; }
    public void setCommunicationRange(double communicationRange) {
        this.communicationRange = communicationRange;
    }
    public boolean isBluetoothPeer() { return bluetoothPeer; }
    public void setBluetoothPeer(boolean bluetoothPeer) { this.bluetoothPeer = bluetoothPeer; }
    public DeviceMetrics getMetrics() { return metrics; }
    public boolean isAvailable() { return metrics.available(); }

    public void updateMetrics(DeviceMetrics metrics) {
        this.metrics = metrics;
    }

    public void recordForwardingResult(boolean succeeded) {
        DeviceMetrics current = metrics;
        double updatedRate = (current.forwardingSuccessRate() * 9
                + (succeeded ? 1 : 0)) / 10;
        metrics = new DeviceMetrics(
                current.batteryLevel(),
                current.signalStrengthDbm(),
                updatedRate,
                current.forwardingFailures() + (succeeded ? 0 : 1),
                current.averageLatencyMs(),
                current.available());
    }

    public int packetCount() {
        return heldPackets.size();
    }

    public boolean hold(MeshPacket packet) {
        return heldPackets.putIfAbsent(packet.getPacketId(), packet) == null;
    }

    public Collection<MeshPacket> getHeldPackets() {
        return heldPackets.values();
    }

    public MeshPacket getHeldPacket(String packetId) {
        return heldPackets.get(packetId);
    }

    public boolean holds(String packetId) {
        return heldPackets.containsKey(packetId);
    }

    public void clear() {
        heldPackets.clear();
    }
}