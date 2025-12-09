package com.gkfcsolution.filedemoapplication.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Created on 2025 at 12:57
 * File: FileResponse.java.java
 * Project: FileDemoApplication
 *
 * @author Frank GUEKENG
 * @date 09/12/2025
 * @time 12:57
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FileResponse {
    private String fileName;
    private String message;
}
