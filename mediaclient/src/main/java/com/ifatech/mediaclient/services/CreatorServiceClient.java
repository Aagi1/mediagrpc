package com.ifatech.mediaclient.services;

import com.ifatech.mediaclient.dto.CreatorDto;
import com.ifatech.mediaclient.dto.VideoDto;
import com.ifatech.mediaclient.mappers.CreatorMapper;
import com.ifatech.mediaclient.mappers.VideoMapper;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xproce.lab.*;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CreatorServiceClient {

    @GrpcClient("mediaserver")
    CreatorServiceGrpc.CreatorServiceBlockingStub stub;

    @Autowired
    private CreatorMapper creatorMapper;

    @Autowired
    private VideoMapper videoMapper;

    public CreatorDto getCreator(String creatorId) {
        CreatorIdRequest request = CreatorIdRequest.newBuilder()
                .setId(creatorId)
                .build();
        Creator creator = stub.getCreator(request);
        return creatorMapper.fromProtoToDto(creator);
    }

    public List<VideoDto> getCreatorVideos(String creatorId) {
        CreatorIdRequest request = CreatorIdRequest.newBuilder()
                .setId(creatorId)
                .build();
        VideoStream videoStream = stub.getCreatorVideos(request);

        return videoStream.getVideosList().stream()
                .map(video -> videoMapper.fromProtoToDto(video))
                .collect(Collectors.toList());
    }
}