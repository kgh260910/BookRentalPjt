package com.office.library.user.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserMemberService {
	
	final private String CLASS_NAME = "[UserMemberService] ";
	
	final private UserMemberDao userMemberDao;
	
	// 생성자 주입
	// @Autowired
	public UserMemberService(UserMemberDao userMemberDao) {
		this.userMemberDao = userMemberDao;
	}

}
