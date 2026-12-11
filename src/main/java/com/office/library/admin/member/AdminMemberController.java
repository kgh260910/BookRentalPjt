package com.office.library.admin.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/member")
public class AdminMemberController {
	
	final private String CLASS_NAME = "[AdminMemberController] ";
	
	// 생성자 주입 방식!!
	// @Autowired
	final private AdminMemberService adminMemberService;
	
	@Autowired
	public AdminMemberController(AdminMemberService adminMemberService) {
		this.adminMemberService = adminMemberService;
	}
	/*
	 * 회원 가입 양식
	 */
//	method가 GET방식이면 아래와 같이 생략해서 적을 수 있습니다.
//	@RequestMapping(value="/createAccountForm", method=RequestMethod.GET)
//	@RequestMapping("/createAccountForm")
	@GetMapping("/createAccountForm")
	public String createAccountForm() {
		System.out.println(CLASS_NAME.concat("createAccountForm()"));
		
		String nextPage = "admin/member/create_account_form";
		
		return nextPage;
	}
	
	/*
	 * 회원 가입 확인
	 */
	//@RequestMapping(value="/createAccountConfirm", method=RequestMethod.POST)
	// @PostMapping 어노테이션을 사용하면 아래와 같이 짧게 적을 수 있습니다.
	@PostMapping("/createAccountConfirm")
	public String createAccountConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
		
		String nextPage = "admin/member/create_account_ok";
		
		int result = adminMemberService.createAccountConfirm(adminMemberDto);
		if (result <= AdminMemberService.ADMIN_ACCOUNT_ALREADY_EXIST) 
			nextPage = "admin/member/create_account_ng";
		
		return nextPage;
	}
	
	/*
	 * 로그인 양식
	 */
	@GetMapping("/loginform")
	public String loginForm() {
		System.out.println(CLASS_NAME.concat("loginForm()"));
		
		String nextPage = "admin/member/login_form";
		
		return nextPage;
	}
	
	/*
	 * 로그인 확인
	 */
	@PostMapping("/loginConfirm")
	public String loginConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		String nextPage = "admin/member/login_ok";
		
		String a_m_id = adminMemberService.loginConfirm(adminMemberDto);
		
		if (a_m_id == null) {
			nextPage = "admin/member/login_ng";
		}
		
		return nextPage;
	}
	
	
}
