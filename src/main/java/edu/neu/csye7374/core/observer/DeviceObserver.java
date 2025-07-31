package edu.neu.csye7374.core.observer;

import edu.neu.csye7374.core.device.IDevice;

/**
 * Observer interface for device state changes
 */
public interface DeviceObserver {
    
    /**
     * Called when a device's state changes
     * @param device The device that changed
     * @param oldState The previous state
     * @param newState The new state
     */
    void onDeviceStateChanged(IDevice device, String oldState, String newState);
} 