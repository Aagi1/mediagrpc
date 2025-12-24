package com.ifatech.mediaserver.services;

import com.ifatech.mediaserver.mappers.VideoMapper;
import com.ifatech.mediaserver.dto.entities.VideoEntity;
import com.ifatech.mediaserver.dto.repositories.VideoRepository;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;
import org.xproce.lab.UploadVideoRequest;
import org.xproce.lab.Video;
import org.xproce.lab.VideoIdRequest;
import org.xproce.lab.VideoServiceGrpc;

@GrpcService
public class VideoService extends VideoServiceGrpc.VideoServiceImplBase {

    @Autowired
    private VideoRepository videoRepository;

    @Autowired
    private VideoMapper videoMapper;

    @Override
    public void uploadVideo(UploadVideoRequest request, StreamObserver<Video>
            responseObserver) {

        VideoEntity entity = videoMapper.fromProtoToEntity(request);

        // Sauvegarder dans la base de données
        VideoEntity savedEntity = videoRepository.save(entity);

        // Mapper l'entité sauvegardée vers Proto
        Video video = videoMapper.fromEntityToProto(savedEntity);

        responseObserver.onNext(video);
        responseObserver.onCompleted();
    }

    @Override
    public void getVideo(VideoIdRequest request,
                         StreamObserver<Video> responseObserver) {
        try {
            Long videoId = Long.parseLong(request.getId());
            VideoEntity entity = videoRepository.findById(videoId)
                    .orElseThrow(() -> new RuntimeException("Video not found with id: " + videoId));

            Video video = videoMapper.fromEntityToProto(entity);

            responseObserver.onNext(video);
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
}
