package com.happyhome.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

public class FileUploadUtil {

    // 上传路径
    private static final String UPLOAD_PATH = "uploads/pets/";

    /**
     * 上传文件
     * @param file 文件
     * @return 文件访问路径
     */
    public static String uploadFile(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return null;
        }

        // 获取原始文件名
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) {
            return null;
        }

        // 获取文件扩展名
        String extension = "";
        int dotIndex = originalFilename.lastIndexOf(".");
        if (dotIndex > 0) {
            extension = originalFilename.substring(dotIndex);
        }

        // 生成新文件名（UUID + 扩展名）
        String newFilename = UUID.randomUUID().toString() + extension;

        // 创建上传目录
        File uploadDir = new File(UPLOAD_PATH);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        // 保存文件
        Path filePath = Paths.get(UPLOAD_PATH + newFilename);
        Files.write(filePath, file.getBytes());

        // 返回文件访问路径
        return "/uploads/pets/" + newFilename;
    }

    /**
     * 删除文件
     * @param filePath 文件路径
     */
    public static void deleteFile(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return;
        }

        try {
            // 移除前缀 /
            if (filePath.startsWith("/")) {
                filePath = filePath.substring(1);
            }

            File file = new File(filePath);
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}