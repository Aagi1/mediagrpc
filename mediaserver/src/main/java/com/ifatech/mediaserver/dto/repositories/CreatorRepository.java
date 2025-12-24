package com.ifatech.mediaserver.dto.repositories;

import com.ifatech.mediaserver.dto.entities.CreatorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreatorRepository extends JpaRepository<CreatorEntity, String> {
}
