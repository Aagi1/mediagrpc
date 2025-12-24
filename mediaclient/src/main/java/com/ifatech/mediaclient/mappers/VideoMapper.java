package com.ifatech.mediaclient.mappers;

import com.ifatech.mediaclient.dto.UploadVideoRequestDto;
import com.ifatech.mediaclient.dto.VideoDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.xproce.lab.UploadVideoRequest;
import org.xproce.lab.Video;

@Component
public class VideoMapper {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private CreatorMapper creatorMapper;

    // Proto Video -> VideoDto
    public VideoDto fromProtoToDto(Video video) {
        VideoDto videoDto = new VideoDto();
        videoDto.setId(video.getId());
        videoDto.setTitle(video.getTitle());
        videoDto.setDescription(video.getDescription());
        videoDto.setUrl(video.getUrl());
        videoDto.setDurationSeconds(video.getDurationSeconds());
        videoDto.setCreator(creatorMapper.fromProtoToDto(video.getCreator()));
        return videoDto;
    }

    // UploadVideoRequestDto -> Proto UploadVideoRequest
    public UploadVideoRequest fromDtoToProtoRequest(UploadVideoRequestDto dto) {
        return UploadVideoRequest.newBuilder()
                .setTitle(dto.getTitle())
                .setDescription(dto.getDescription())
                .setUrl(dto.getUrl())
                .setDurationSeconds(dto.getDurationSeconds())
                .setCreator(creatorMapper.fromDtoToProto(dto.getCreator()))
                .build();
    }
}