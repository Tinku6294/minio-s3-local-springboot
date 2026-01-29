package com.minIo.minIo.controller;

import com.minIo.minIo.ApiResponse;
import com.minIo.minIo.service.MinioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class MinioController {

    private final MinioService minioService;

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<String>> upload(@RequestParam("file") MultipartFile file) {

        String result = minioService.uploadFile(file);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .success(true)
                        .message("File uploaded successfully")
                        .data(result)
                        .build()
        );
    }

    @GetMapping("/public-url/{fileName}")
    public ResponseEntity<ApiResponse<String>> getPublicUrl(@PathVariable String fileName) {

        String url = minioService.getPublicUrl(fileName);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .success(true)
                        .message("Public URL generated successfully")
                        .data(url)
                        .build()
        );
    }

    @DeleteMapping("/{fileName}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String fileName) {

        minioService.deleteFile(fileName);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("File deleted successfully")
                        .data(null)
                        .build()
        );
    }

    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<String>>> listFiles() {

        List<String> files = minioService.listFiles();

        return ResponseEntity.ok(
                ApiResponse.<List<String>>builder()
                        .success(true)
                        .message("Files fetched successfully")
                        .data(files)
                        .build()
        );
    }
}
