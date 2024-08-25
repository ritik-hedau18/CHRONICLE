package com.ritikhedau.chronicle.service;
import com.ritikhedau.chronicle.entity.AuditEvent;
import com.ritikhedau.chronicle.repository.AuditEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AuditService {
    @Autowired private AuditEventRepository repo;
    @Autowired private CryptoService crypto;

    public synchronized AuditEvent logEvent(AuditEvent event) {
        List<AuditEvent> history = repo.findAllByOrderByIdAsc();
        String prevHash = history.isEmpty() ? "00000000000000000000000000000000" : history.get(history.size() - 1).getHash();
        event.setPreviousHash(prevHash);
        String hash = crypto.calculateHash(event.getPayload() + prevHash + event.getTimestamp());
        event.setHash(hash);
        return repo.save(event);
    }

    public boolean verifyChainIntegrity() {
        List<AuditEvent> history = repo.findAllByOrderByIdAsc();
        for (int i = 0; i < history.size(); i++) {
            AuditEvent curr = history.get(i);
            String calculatedHash = crypto.calculateHash(curr.getPayload() + curr.getPreviousHash() + curr.getTimestamp());
            if (!calculatedHash.equals(curr.getHash())) return false;
            if (i > 0) {
                AuditEvent prev = history.get(i - 1);
                if (!curr.getPreviousHash().equals(prev.getHash())) return false;
            }
        }
        return true;
    }

    public List<AuditEvent> getHistory() {
        return repo.findAllByOrderByIdAsc();
    }
}