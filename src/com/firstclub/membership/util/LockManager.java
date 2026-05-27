package com.firstclub.membership.util;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class LockManager {
    private final ConcurrentHashMap<String, ReentrantReadWriteLock> locks = new ConcurrentHashMap<>();

    public ReentrantReadWriteLock getLock(String userId) {
        return locks.computeIfAbsent(userId, k -> new ReentrantReadWriteLock());
    }
}