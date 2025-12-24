package com.ifatech.mediaserver.mappers;

import com.ifatech.mediaserver.dto.entities.VideoEntity;
import org.springframework.stereotype.Component;
import org.xproce.lab.Creator;
import org.xproce.lab.UploadVideoRequest;
import org.xproce.lab.Video;

@Component
public class VideoMapper {

    // Proto -> Entity
    public VideoEntity fromProtoToEntity(UploadVideoRequest request) {
        VideoEntity entity = new VideoEntity();
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setUrl(request.getUrl());
        entity.setDurationSeconds(request.getDurationSeconds());
        entity.setCreatorId(request.getCreator().getId());
        entity.setCreatorName(request.getCreator().getName());
        entity.setCreatorEmail(request.getCreator().getEmail());
        return entity;
    }

    // Entity -> Proto
    public Video fromEntityToProto(VideoEntity entity) {
        Creator creator = Creator.newBuilder()
                .setId(entity.getCreatorId())
                .setName(entity.getCreatorName())
                .setEmail(entity.getCreatorEmail())
                .build();

        return Video.newBuilder()
                .setId(String.valueOf(entity.getId()))
                .setTitle(entity.getTitle())
                .setDescription(entity.getDescription())
                .setUrl(entity.getUrl())
                .setDurationSeconds(entity.getDurationSeconds())
                .setCreator(creator)
                .build();
    }
}