package com.gkfcsolution.filedemoapplication.services.impl;

import com.gkfcsolution.filedemoapplication.services.FileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

/**
 * Created on 2025 at 12:47
 * File: FileServiceImpl.java.java
 * Project: FileDemoApplication
 *
 * @author Frank GUEKENG
 * @date 09/12/2025
 * @time 12:47
 */
@Service
@Slf4j
public class FileServiceImpl implements FileService {
    @Override
    public String uploadImage(String path, MultipartFile file) throws IOException {

//        File name
        String name = file.getOriginalFilename();

        String randomID = UUID.randomUUID().toString();
        String fileName = randomID.concat(name.substring(name.lastIndexOf('.')));



//        Full Path
        String filePath = path + File.separator + fileName;

//        Create Folder if Not Created
        File f = new File(path);
        if (!f.exists()) {
            f.mkdir();
        }

//        File Copy
        Files.copy(file.getInputStream(), Paths.get(filePath));

        return name;
    }
}
