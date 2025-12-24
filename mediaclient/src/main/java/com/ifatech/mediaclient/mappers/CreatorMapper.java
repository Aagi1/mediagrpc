package com.ifatech.mediaclient.mappers;

import com.ifatech.mediaclient.dto.CreatorDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.xproce.lab.Creator;

@Component
public class CreatorMapper {

    @Autowired
    private ModelMapper modelMapper;

    // Proto -> DTO
    public CreatorDto fromProtoToDto(Creator creator) {
        return modelMapper.map(creator, CreatorDto.class);
    }

    // DTO -> Proto
    public Creator fromDtoToProto(CreatorDto creatorDto) {
        return Creator.newBuilder()
                .setId(creatorDto.getId() != null ? creatorDto.getId() : "")
                .setName(creatorDto.getName())
                .setEmail(creatorDto.getEmail())
                .build();
    }
}