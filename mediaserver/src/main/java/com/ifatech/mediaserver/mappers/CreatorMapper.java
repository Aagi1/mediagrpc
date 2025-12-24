package com.ifatech.mediaserver.mappers;

import com.ifatech.mediaserver.dto.entities.CreatorEntity;
import org.springframework.stereotype.Component;
import org.xproce.lab.Creator;

@Component
public class CreatorMapper {

    public CreatorEntity fromProtoToEntity(Creator creator) {
        CreatorEntity entity = new CreatorEntity();
        entity.setId(creator.getId());
        entity.setName(creator.getName());
        entity.setEmail(creator.getEmail());
        return entity;
    }

    public Creator fromEntityToProto(CreatorEntity entity) {
        return Creator.newBuilder()
                .setId(entity.getId())
                .setName(entity.getName())
                .setEmail(entity.getEmail())
                .build();
    }
}
