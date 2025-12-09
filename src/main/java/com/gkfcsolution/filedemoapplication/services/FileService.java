package com.gkfcsolution.filedemoapplication.services;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * Created on 2025 at 12:46
 * File: null.java
 * Project: FileDemoApplication
 *
 * @author Frank GUEKENG
 * @date 09/12/2025
 * @time 12:46
 */
public interface FileService {
    String uploadImage(String path, MultipartFile file) throws IOException;
}
