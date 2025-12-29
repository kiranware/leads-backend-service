package com.kiran.leadsbackend.lead.repo;

import com.kiran.leadsbackend.lead.entity.Lead;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeadRepository extends JpaRepository<Lead, Long> {
}
