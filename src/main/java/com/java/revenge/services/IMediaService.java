package com.java.revenge.services;

import com.java.revenge.dto.MediaDTO;
import com.java.revenge.models.Media;

import java.util.List;


public interface IMediaService {
    List<MediaDTO> getMediaByPlan(Long planId);
    MediaDTO       getMedia(Long id);
    MediaDTO addMedia(MediaDTO dto);
    void     deleteMedia(Long id);
    MediaDTO toDTO(com.java.revenge.models.Media m);
}
