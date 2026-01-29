package com.minIo.minIo.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

public interface MinioService {

    String uploadFile(MultipartFile file);

    String getPublicUrl(String fileName);

    void deleteFile(String fileName);

    List<String> listFiles();

    InputStream downloadFile(String fileName);
}
