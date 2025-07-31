package edu.neu.csye7374.core.memento;

import edu.neu.csye7374.core.factory.DeviceType;

/**
 * Memento class for storing device state
 */
public class DeviceMemento {
    
    private final String deviceId;
    private final String deviceName;
    private final DeviceType deviceType;
    private final boolean isOn;
    private final String state;
    private final long timestamp;
    
    public DeviceMemento(String deviceId, String deviceName, DeviceType deviceType,
                        boolean isOn, String state) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.deviceType = deviceType;
        this.isOn = isOn;
        this.state = state;
        this.timestamp = System.currentTimeMillis();
    }
    
    // Getters
    public String getDeviceId() { return deviceId; }
    public String getDeviceName() { return deviceName; }
    public DeviceType getDeviceType() { return deviceType; }
    public boolean isOn() { return isOn; }
    public String getState() { return state; }
    public long getTimestamp() { return timestamp; }
    
    @Override
    public String toString() {
        return String.format("DeviceMemento{id=%s, name=%s, type=%s, on=%s, state=%s, time=%d}", 
                           deviceId, deviceName, deviceType, isOn, state, timestamp);
    }
} 