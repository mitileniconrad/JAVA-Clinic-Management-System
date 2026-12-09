package com.clinic.clinic.management.service;

import com.clinic.clinic.management.entity.AuditLog;
import com.clinic.clinic.management.repository.AuditLogRepository;
import com.clinic.clinic.management.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service


public class AuditService {

    private final AuditLogRepository auditLogRepository;
    private final UserRepository userRepository;

    public AuditService(AuditLogRepository auditLogRepository, UserRepository userRepository) {
        this.auditLogRepository = auditLogRepository;
        this.userRepository = userRepository;
    }

    // action: VIEW, CREATE, UPDATE
    public void log(String userEmail, String action, String entityType, Integer entityId) {
        userRepository.findByEmail(userEmail).ifPresent(user -> {
            AuditLog entry = new AuditLog();
            entry.setUser(user);
            entry.setAction(action);
            entry.setEntityType(entityType);
            entry.setEntityId(entityId);
            auditLogRepository.save(entry);
        });
    }

    
    
    public List<AuditLog> findAll() {
        return auditLogRepository.findAllByOrderByLoggedAtDesc();
    }
}
