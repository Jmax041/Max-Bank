package com.max.bank.config;

import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class LockManager {

    private final Set<Long> lockedUsers = ConcurrentHashMap.newKeySet();

    public synchronized boolean tryLock(Long senderId, Long recipientId){
        if (lockedUsers.contains(senderId) || lockedUsers.contains(recipientId)) {
            return false;
        }
        lockedUsers.add(senderId);
        lockedUsers.add(recipientId);
        return true;
    }

    public synchronized void unlock(Long senderId, Long recipientId){
        lockedUsers.remove(senderId);
        lockedUsers.remove(recipientId);
    }

    public boolean isLocked(Long userId){
        return lockedUsers.contains(userId);
    }
}
