package com.portfolio.service;

import org.springframework.web.multipart.MultipartFile;

public interface ICloudinaryService {

    String uploadFile(MultipartFile file, String fileName, String folder);

}
