package com.learning.blog.services.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.learning.blog.services.FileService;

@Service
public class FileServiceImpl implements FileService{

	@Override
	public String uploadImage(String path, MultipartFile files) throws IOException {
		String name = files.getOriginalFilename();
		String fileName = UUID.randomUUID().toString();
		String filePath = path + File.separator + fileName;
		File file = new File(path);
		if(!file.exists()) {
			file.mkdir();
		}
		Files.copy(files.getInputStream(), Paths.get(filePath));
		return fileName;
	}

	@Override
	public InputStream getResource(String path, String fileName) throws FileNotFoundException {
		  String fullPath = path + File.separator + fileName;
	        File file = new File(fullPath);

	        if (!file.exists()) {
	            throw new FileNotFoundException("File not found: " + fullPath);
	        }

	        return new FileInputStream(file);
	}
	

}
