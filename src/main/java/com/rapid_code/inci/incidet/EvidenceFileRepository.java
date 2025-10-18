package com.rapid_code.inci.incidet;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EvidenceFileRepository extends JpaRepository<EvidenceFile, String> {}
