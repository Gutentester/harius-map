package com.hariusi.controller;

import com.hariusi.model.FlyPattern;
import com.hariusi.repository.FlyPatternRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.ui.Model;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
public class PhotoUploadController {

    @Autowired
    private FlyPatternRepository flyPatternRepository;

    @Value("${upload.dir:uploads}")
    private String uploadDir;

    @GetMapping("/admin/fly")
    public String adminFlyPage(Model model) {
        model.addAttribute("flies", flyPatternRepository.findAll());
        return "admin-fly";
    }

    @PostMapping("/api/upload-fly-photo/{flyId}")
    @ResponseBody
    public String uploadPhoto(@PathVariable Long flyId, @RequestParam("file") MultipartFile file) {
        try {
            // Создаём папку для фото
            Path uploadPath = Paths.get(uploadDir, "flies");
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Генерируем уникальное имя файла
            String originalName = file.getOriginalFilename();
            String extension = originalName.substring(originalName.lastIndexOf("."));
            String fileName = "fly_" + flyId + "_" + UUID.randomUUID().toString() + extension;

            Path filePath = uploadPath.resolve(fileName);
            Files.write(filePath, file.getBytes());

            // Сохраняем ссылку в БД
            String photoUrl = "/uploads/flies/" + fileName;
            FlyPattern fly = flyPatternRepository.findById(flyId).orElse(null);
            if (fly != null) {
                fly.setPhotoUrl(photoUrl);
                flyPatternRepository.save(fly);
            }

            return "OK";
        } catch (IOException e) {
            e.printStackTrace();
            return "ERROR";
        }
    }
}