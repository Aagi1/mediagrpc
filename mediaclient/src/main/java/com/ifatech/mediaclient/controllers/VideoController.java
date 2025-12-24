package com.ifatech.mediaclient.controllers;

import com.ifatech.mediaclient.dto.UploadVideoRequestDto;
import com.ifatech.mediaclient.dto.VideoDto;
import com.ifatech.mediaclient.mappers.VideoMapper;
import com.ifatech.mediaclient.services.VideoServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xproce.lab.Creator;
import org.xproce.lab.UploadVideoRequest;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoServiceClient videoService;

    @Autowired
    private VideoMapper videoMapper;

    @PostMapping("/upload")
    public VideoDto uploadVideo(@RequestBody UploadVideoRequestDto requestDto) {
        UploadVideoRequest protoRequest = videoMapper.fromDtoToProtoRequest(requestDto);
        return videoService.uploadVideo(protoRequest);
    }

    @GetMapping("/{id}")
    public VideoDto getVideo(@PathVariable String id) {
        return videoService.getVideo(id);
    }

    // Endpoint de test (comme dans le document)
    @PostMapping("/test")
    public VideoDto testUpload() {
        Creator creator = Creator.newBuilder()
                .setName("Xproce")
                .setEmail("hirchoua.badr@gmail.com")
                .setId("2")
                .build();

        UploadVideoRequest request = UploadVideoRequest.newBuilder()
                .setTitle("grpc 101")
                .setDescription("The gRPC 101 is an introductory course to master Grpc")
                .setUrl("https://github.com/badrhr/gRPC101")
                .setDurationSeconds(380)
                .setCreator(creator)
                .build();

        return videoService.uploadVideo(request);
    }
}