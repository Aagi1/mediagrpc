package com.ifatech.mediaclient.services;

import com.ifatech.mediaclient.dto.VideoDto;
import com.ifatech.mediaclient.mappers.VideoMapper;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xproce.lab.UploadVideoRequest;
import org.xproce.lab.Video;
import org.xproce.lab.VideoIdRequest;
import org.xproce.lab.VideoServiceGrpc;

@Service
public class VideoServiceClient {

    @GrpcClient("mediaserver")
    VideoServiceGrpc.VideoServiceBlockingStub stub;

    @Autowired
    private VideoMapper videoMapper;

    public VideoDto uploadVideo(UploadVideoRequest videoRequest) {
        Video video = stub.uploadVideo(videoRequest);
        return videoMapper.fromProtoToDto(video);
    }

    public VideoDto getVideo(String videoId) {
        VideoIdRequest request = VideoIdRequest.newBuilder()
                .setId(videoId)
                .build();
        Video video = stub.getVideo(request);
        return videoMapper.fromProtoToDto(video);
    }
}