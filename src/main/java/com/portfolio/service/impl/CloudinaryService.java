package com.portfolio.service.impl;

import com.autopilot.config.exception.ApplicationException;
import com.autopilot.config.exception.ApplicationExceptionTypes;
import com.autopilot.config.logging.AppLogger;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.portfolio.service.ICloudinaryService;
import lombok.RequiredArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class CloudinaryService implements ICloudinaryService {

    private final AppLogger log = new AppLogger(LoggerFactory.getLogger(CloudinaryService.class));
    private final Cloudinary cloudinary;

    /**
     * Uploads a file to Cloudinary in the specified folder and returns the secure URL.
     * Throws ApplicationException with a user-friendly message if upload fails.
     *
     * @param file     File content as MultipartFile
     * @param fileName Desired file name in Cloudinary
     * @param folder   Cloudinary folder, e.g., "portfolio/profileImage"
     * @return Secure URL of uploaded file
     */
    @SuppressWarnings("unchecked")
    public String uploadFile(MultipartFile file, String fileName, String folder) {
        log.info("Starting Cloudinary upload for file: {}", fileName);
        try {
            Map<String, Object> metaData = ObjectUtils.asMap(
                    "folder", folder,
                    "public_id", fileName
            );

            Map<?, ?> fileUploadResponse = cloudinary.uploader().upload(file.getBytes(), metaData);

            String fileUrl = fileUploadResponse.get("secure_url").toString();
            log.info("Successfully uploaded file '{}' to Cloudinary: {}", fileName, fileUrl);

            return fileUrl;
        } catch (Exception e) {
            log.error("Cloudinary upload failed for file '{}'. Exception: {}", fileName, e.getMessage(), e);
            throw new ApplicationException(ApplicationExceptionTypes.CLOUDINARY_UPLOAD_FAILED_USER_FRIENDLY);
        }
    }
}
