package com.example.sdaa.service;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 * @author @Shagun-Rajput
 */
@Component
public class MemoryStore {

    private final List<String> dailyLogs = new ArrayList<>();

    public synchronized void storeLog(String log) {
        dailyLogs.add(log);
    }

    public synchronized List<String> getAllLogs() {
        return Collections.unmodifiableList(new ArrayList<>(dailyLogs));
    }

    public synchronized void clearLogs() {
        dailyLogs.clear();
    }
}
