package com.ifatech.mediaserver.services;

import com.ifatech.mediaserver.mappers.CreatorMapper;
import com.ifatech.mediaserver.mappers.VideoMapper;
import com.ifatech.mediaserver.dto.entities.CreatorEntity;
import com.ifatech.mediaserver.dto.entities.VideoEntity;
import com.ifatech.mediaserver.dto.repositories.CreatorRepository;
import com.ifatech.mediaserver.dto.repositories.VideoRepository;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;
import org.xproce.lab.*;

import java.util.List;

@GrpcService
public class CreatorService extends CreatorServiceGrpc.CreatorServiceImplBase {

    @Autowired
    private CreatorRepository creatorRepository;

    @Autowired
    private VideoRepository videoRepository;

    @Autowired
    private CreatorMapper creatorMapper;

    @Autowired
    private VideoMapper videoMapper;

    @Override
    public void getCreator(CreatorIdRequest request,
                           StreamObserver<Creator> responseObserver) {
        try {
            CreatorEntity entity = creatorRepository.findById(request.getId())
                    .orElseThrow(() -> new RuntimeException("Creator not found"));

            Creator creator = creatorMapper.fromEntityToProto(entity);

            responseObserver.onNext(creator);
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    @Override
    public void getCreatorVideos(CreatorIdRequest request,
                                 StreamObserver<VideoStream> responseObserver) {
        try {
            List<VideoEntity> videos = videoRepository.findByCreatorId(request.getId());

            VideoStream.Builder streamBuilder = VideoStream.newBuilder();
            for (VideoEntity videoEntity : videos) {
                Video video = videoMapper.fromEntityToProto(videoEntity);
                streamBuilder.addVideos(video);
            }

            responseObserver.onNext(streamBuilder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
}
