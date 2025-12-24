package com.ifatech.mediaclient.controllers;

import com.ifatech.mediaclient.dto.CreatorDto;
import com.ifatech.mediaclient.dto.VideoDto;
import com.ifatech.mediaclient.services.CreatorServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/creators")
public class CreatorController {

    @Autowired
    private CreatorServiceClient creatorService;

    @GetMapping("/{id}")
    public CreatorDto getCreator(@PathVariable String id) {
        return creatorService.getCreator(id);
    }

    @GetMapping("/{id}/videos")
    public List<VideoDto> getCreatorVideos(@PathVariable String id) {
        return creatorService.getCreatorVideos(id);
    }
}