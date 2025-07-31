package edu.neu.csye7374;

import edu.neu.csye7374.core.device.IDevice;
import edu.neu.csye7374.core.factory.DeviceType;
import edu.neu.csye7374.core.strategy.Operation;
import edu.neu.csye7374.devices.concrete.LightColor;
import edu.neu.csye7374.core.registry.DeviceRegistry;
import edu.neu.csye7374.core.factory.DeviceFactory;
import edu.neu.csye7374.core.observer.DeviceStateObserver;
import edu.neu.csye7374.core.memento.DeviceMemento;
import edu.neu.csye7374.devices.concrete.*;
import edu.neu.csye7374.devices.group.DeviceGroup;
import edu.neu.csye7374.devices.group.DeviceAdapter;
import edu.neu.csye7374.flyweight.DeviceFlyweightFactory;
import edu.neu.csye7374.core.strategy.BasicOperationStrategy;

import java.util.Set;

public class Demo {
    
    public static void demonstrateDesignPatterns() {
        System.out.println("=== SMART HOME AUTOMATION SYSTEM - DESIGN PATTERNS DEMONSTRATION ===\n");
        
        // 1. SINGLETON PATTERN - DeviceRegistry
        System.out.println("1. SINGLETON PATTERN - DeviceRegistry");
        System.out.println("==========================================");
        DeviceRegistry registry1 = DeviceRegistry.getInstance();
        DeviceRegistry registry2 = DeviceRegistry.getInstance();
        System.out.println("Registry instances are the same: " + (registry1 == registry2));
        System.out.println("Initial device count: " + registry1.getDeviceCount());
        System.out.println();
        
        // 2. FACTORY PATTERN - DeviceFactory
        System.out.println("2. FACTORY PATTERN - DeviceFactory");
        System.out.println("===================================");
        IDevice light1 = DeviceFactory.createDevice(DeviceType.LIGHT, "light1", "Living Room Light");
        IDevice thermostat1 = DeviceFactory.createDevice(DeviceType.THERMOSTAT, "thermostat1", "Main Thermostat");
        
        System.out.println("Created devices:");
        System.out.println("  " + light1);
        System.out.println("  " + thermostat1);
        System.out.println();
        
        // 3. FLYWEIGHT PATTERN - DeviceFlyweightFactory
        System.out.println("3. FLYWEIGHT PATTERN - DeviceFlyweightFactory");
        System.out.println("==============================================");
        System.out.println("Flyweight count before: " + DeviceFlyweightFactory.getFlyweightCount());
        DeviceFlyweightFactory.getFlyweight(DeviceType.LIGHT);
        DeviceFlyweightFactory.getFlyweight(DeviceType.THERMOSTAT);
        System.out.println("Flyweight count after: " + DeviceFlyweightFactory.getFlyweightCount());
        System.out.println("Light flyweight: " + DeviceFlyweightFactory.getFlyweight(DeviceType.LIGHT));
        System.out.println("Thermostat flyweight: " + DeviceFlyweightFactory.getFlyweight(DeviceType.THERMOSTAT));
        System.out.println();
        
        // 4. OBSERVER PATTERN - Device State Changes
        System.out.println("4. OBSERVER PATTERN - Device State Changes");
        System.out.println("===========================================");
        DeviceStateObserver observer1 = new DeviceStateObserver("System Monitor");
        DeviceStateObserver observer2 = new DeviceStateObserver("User Interface");
        
        light1.addObserver(observer1);
        light1.addObserver(observer2);
        thermostat1.addObserver(observer1);
        
        System.out.println("Turning on devices (observers will be notified):");
        light1.turnOn();
        thermostat1.turnOn();
        System.out.println();
        
        // 5. MEMENTO PATTERN - State Persistence
        System.out.println("5. MEMENTO PATTERN - State Persistence");
        System.out.println("======================================");
        System.out.println("Saving current state of light1...");
        DeviceMemento lightMemento = light1.saveState();
        System.out.println("Saved memento: " + lightMemento);
        
        System.out.println("Turning off light1...");
        light1.turnOff();
        System.out.println("Light1 state: " + light1.getCurrentState());
        
        System.out.println("Restoring light1 state from memento...");
        light1.restoreState(lightMemento);
        System.out.println("Light1 state after restore: " + light1.getCurrentState());
        System.out.println();
        
        // 6. PROTOTYPE PATTERN - Device Cloning
        System.out.println("6. PROTOTYPE PATTERN - Device Cloning");
        System.out.println("=====================================");
        IDevice lightClone = light1.clone();
        System.out.println("Original light: " + light1);
        System.out.println("Cloned light: " + lightClone);
        System.out.println("Clone is different object: " + (light1 != lightClone));
        System.out.println();
        
        // 7. STATE PATTERN - Device Behavior
        System.out.println("7. STATE PATTERN - Device Behavior");
        System.out.println("==================================");
        System.out.println("Light1 current state: " + light1.getCurrentState());
        light1.turnOn();
        System.out.println("Light1 after turnOn: " + light1.getCurrentState());
        light1.toggle();
        System.out.println("Light1 after toggle: " + light1.getCurrentState());
        
        System.out.println("Thermostat1 current state: " + thermostat1.getCurrentState());
        thermostat1.turnOn();
        System.out.println("Thermostat1 after turnOn: " + thermostat1.getCurrentState());
        thermostat1.toggle();
        System.out.println("Thermostat1 after toggle: " + thermostat1.getCurrentState());
        System.out.println();
        
        // 8. STRATEGY PATTERN - Device Operations
        System.out.println("8. STRATEGY PATTERN - Device Operations");
        System.out.println("=======================================");
        Light light = (Light) light1;
        light.setOperationStrategy(new BasicOperationStrategy());
        
        System.out.println("Executing operations using strategy:");
        System.out.println("  " + light.executeOperation(Operation.GET_STATUS));
        System.out.println("  " + light.executeOperation(Operation.TURN_OFF));
        System.out.println("  " + light.executeOperation(Operation.GET_STATUS));
        System.out.println();
        
        // 9. COMPOSITE PATTERN - Device Groups
        System.out.println("9. COMPOSITE PATTERN - Device Groups");
        System.out.println("====================================");
        DeviceGroup livingRoomGroup = new DeviceGroup("group1", "Living Room Devices");
        
        // Add devices to group using adapters
        livingRoomGroup.addComponent(new DeviceAdapter(light1));
        livingRoomGroup.addComponent(new DeviceAdapter(thermostat1));
        
        System.out.println("Created device group: " + livingRoomGroup);
        System.out.println("Group device count: " + livingRoomGroup.getDeviceCount());
        
        System.out.println("Turning on entire group:");
        livingRoomGroup.turnOn();
        
        System.out.println("Group display:");
        livingRoomGroup.display("");
        System.out.println();
        
        // Register devices with registry
        System.out.println("10. REGISTRY INTEGRATION");
        System.out.println("=========================");
        registry1.registerDevice(light1);
        registry1.registerDevice(thermostat1);
        
        System.out.println("Registered devices in registry. Total count: " + registry1.getDeviceCount());
        
        Set<IDevice> allDevices = registry1.getAllDevices();
        System.out.println("All registered devices:");
        for (IDevice device : allDevices) {
            System.out.println("  " + device.getName() + " (" + device.getType() + ")");
        }
        
        Set<IDevice> lights = registry1.getDevicesByType(DeviceType.LIGHT);
        System.out.println("Lights in registry: " + lights.size());
        System.out.println();
        
        // Demonstrate device-specific functionality
        System.out.println("11. DEVICE-SPECIFIC FUNCTIONALITY");
        System.out.println("=================================");
        
        // Light functionality
        Light livingRoomLight = (Light) light1;
        livingRoomLight.setBrightness(75);
        livingRoomLight.setColor(LightColor.RED);
        System.out.println("Light settings: " + livingRoomLight);
        
        // Thermostat functionality
        Thermostat mainThermostat = (Thermostat) thermostat1;
        mainThermostat.setTargetTemperature(75.5);
        mainThermostat.setMode(ThermostatMode.COOL);
        System.out.println("Thermostat settings: " + mainThermostat);
        System.out.println();
        
        System.out.println("=== DESIGN PATTERNS DEMONSTRATION COMPLETE ===");
    }
}
