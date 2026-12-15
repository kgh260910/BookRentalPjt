package com.office.library.book.admin.util;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Service
public class UploadFileService {
	
	final private String CLASS_NAME = "[UploadFileService] ";
	
	public String upload(MultipartFile file) {
		System.out.println(CLASS_NAME.concat("upload()"));
		
		boolean result = false;
		
		// File 저장
		
		String fileOriName = file.getOriginalFilename();   // ex) abc.jpg를 얻습니다.
		String fileExtension =    // 뒤부터 세서 "."까지   => .jpg 를 얻습니다.
				fileOriName.substring(fileOriName.lastIndexOf("."), fileOriName.length());
		String uploadDir = "C:\\library\\upload\\";
		
		UUID uuid = UUID.randomUUID();   // sfjj53sn-sk2k-snd2-...-hfjgmmns
		String uniqueName = uuid.toString().replaceAll("-", ""); // sfjj53snsk2ksnd2...hfjgmmns
		
		// C:\\library\\upload\\sfjj53snsk2ksnd2...hfjgmmns.jpg
		File saveFile = new File(uploadDir + uniqueName + fileExtension);
		
		if (!saveFile.exists()) {
			saveFile.mkdirs();
		}
		
		// 드라이버와 마찬가지로 외부 자원을 예외처리해 줍니다.
		try {
			file.transferTo(saveFile);
			result = true;
			
		} catch (Exception e) {
			e.printStackTrace();
		
		}
		
		if (result) {
			System.out.println(CLASS_NAME.concat("FILE UPLOAD SUCCESS!!"));
			return uniqueName + fileExtension;
		
		} else {
			System.out.println(CLASS_NAME.concat("FILE UPLOAD FAIL!!"));
			return null;
		}
	
	}

}
