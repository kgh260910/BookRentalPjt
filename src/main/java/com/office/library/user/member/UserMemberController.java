package com.office.library.user.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user/member")
public class UserMemberController {
	
	final private String CLASS_NAME = "[UserMemberController] ";

	final private UserMemberService userMemberService;
	
	// 생성자 주입
	public UserMemberController(UserMemberService userMemberService) {
		this.userMemberService = userMemberService;
	
	}
	
	// 멤버 필드 의존 객체 주입
//	@Autowired
//	UserMemberService userMemberService;
	
}
