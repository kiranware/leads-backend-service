package com.kiran.leadsbackend.lead.api;

import com.kiran.leadsbackend.lead.api.dto.CreateLeadRequest;
import com.kiran.leadsbackend.lead.api.dto.UpdateLeadStatusRequest;
import com.kiran.leadsbackend.lead.entity.Lead;
import com.kiran.leadsbackend.lead.enums.LeadStatus;
import com.kiran.leadsbackend.lead.repo.LeadRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/leads")
public class LeadController {

    private final LeadRepository repo;

    public LeadController(LeadRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    public List<Lead> getAll() {
        return repo.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public Lead create(@RequestBody CreateLeadRequest req) {
        if (req.getName() == null || req.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name is required");
        }
        if (req.getPhone() == null || req.getPhone().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "phone is required");
        }

        Lead lead = new Lead();
        lead.setName(req.getName().trim());
        lead.setPhone(req.getPhone().trim());
        lead.setStatus(LeadStatus.NEW);
        lead.setCreatedAt(Instant.now());

        return repo.save(lead);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public Lead updateStatus(@PathVariable Long id, @RequestBody UpdateLeadStatusRequest req) {
        if (req.getStatus() == null || req.getStatus().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "status is required");
        }

        LeadStatus newStatus;
        try {
            newStatus = LeadStatus.valueOf(req.getStatus().trim().toUpperCase());
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Invalid status. Allowed: NEW, CONTACTED, CLOSED_WON, CLOSED_LOST");
        }

        Lead lead = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lead not found"));

        lead.setStatus(newStatus);
        return repo.save(lead);
    }
}
