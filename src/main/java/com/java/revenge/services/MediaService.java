package com.java.revenge.services;

import com.java.revenge.dao.IMediaDao;
import com.java.revenge.dao.IRevengePlanDao;
import com.java.revenge.dto.MediaDTO;
import com.java.revenge.models.Media;
import com.java.revenge.models.RevengePlan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MediaService implements IMediaService {

    @Autowired private IMediaDao       mediaDao;
    @Autowired private IRevengePlanDao planDao;

    @Override
    public MediaDTO toDTO(Media m) {
        return MediaDTO.builder()
                .id(m.getId())
                .revengePlanId(m.getRevengePlan().getId())
                .type(m.getType())
                .url(m.getUrl())
                .caption(m.getCaption())
                .build();
    }

    @Override
    public List<MediaDTO> getMediaByPlan(Long planId) {
        return mediaDao.findByRevengePlanId(planId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public MediaDTO getMedia(Long id) {
        return mediaDao.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new IllegalArgumentException("Media no encontrado"));
    }

    @Override
    public MediaDTO addMedia(MediaDTO dto) {

        RevengePlan plan = planDao.findById(dto.getRevengePlanId())
                .orElseThrow(() -> new IllegalArgumentException("Plan no encontrado"));

        Media m = new Media();
        m.setRevengePlan(plan);
        m.setType(dto.getType());
        m.setUrl(dto.getUrl());
        m.setCaption(dto.getCaption());

        return toDTO(mediaDao.save(m));
    }

    @Override
    public void deleteMedia(Long id) {
        mediaDao.deleteById(id);
    }
}