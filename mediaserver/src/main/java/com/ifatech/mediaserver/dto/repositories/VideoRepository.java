package com.ifatech.mediaserver.dto.repositories;

import com.ifatech.mediaserver.dto.entities.VideoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoRepository extends JpaRepository<VideoEntity, Long>  {
    List<VideoEntity> findByCreatorId(String creatorId);
}
