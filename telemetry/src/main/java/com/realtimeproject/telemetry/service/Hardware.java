package com.realtimeproject.telemetry.service;
import com.realtimeproject.telemetry.model.SystemStats;
import oshi.SystemInfo;
import oshi.hardware.HardwareAbstractionLayer;
import org.springframework.stereotype.Service;

@Service
public class Hardware {
    private final SystemInfo si = new SystemInfo();
    public SystemStats getStats(){
        HardwareAbstractionLayer hal = si.getHardware();
        double cpu = hal.getProcessor().getSystemCpuLoad(1000)*100;
        long totalMem = hal.getMemory().getTotal();
        long usedMem = totalMem - hal.getMemory().getAvailable();
        return new SystemStats(cpu, usedMem ,totalMem);
    }
}
