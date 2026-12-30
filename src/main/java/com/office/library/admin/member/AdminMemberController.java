package com.office.library.admin.member;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin/member")
@RequiredArgsConstructor          // 생성자 주입을 lombok이 자동으로 해줍니다.
public class AdminMemberController {
	
	final private String CLASS_NAME = "[AdminMemberController] ";
	
	// 인터페이스를 사용한 버전입니다.
	final private IAdminMemberService adminMemberService;
	
	/*
	@Autowired
	public AdminMemberController(IAdminMemberService iAdminMemberService) {
		this.adminMemberService = iAdminMemberService;
	}
	*/
	
	/*
	// 생성자 주입 방식!!
	// @Autowired
	final private AdminMemberService adminMemberService;
	
	@Autowired
	public AdminMemberController(AdminMemberService adminMemberService) {
		this.adminMemberService = adminMemberService;
	}
	*/
	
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
	@GetMapping("/loginForm")
	public String loginForm() {
		System.out.println(CLASS_NAME.concat("loginForm()"));
		
		String nextPage = "admin/member/login_form";
		
		return nextPage;
	}
	
	/*
	 * 로그인 확인
	 */
	@PostMapping("/loginConfirm")
	public String loginConfirm(AdminMemberDto adminMemberDto, HttpSession session) {
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		String nextPage = "admin/member/login_ok";
		
		String a_m_id = adminMemberService.loginConfirm(adminMemberDto);
		
		if (a_m_id == null) {
			nextPage = "admin/member/login_ng";
			
		} else {
			session.setAttribute("signInedAdminMemberID", a_m_id);
			session.setMaxInactiveInterval(60 * 30); // 세션의 유효시간 60초 x 30 = 30분
		}
		
		return nextPage;
	}
	
	/*
	 * 로그아웃
	 */
	@GetMapping("/logoutConfirm")
	public String logoutConfirm(HttpSession session) {
		System.out.println(CLASS_NAME.concat("logoutConfirm()"));
		
		// 리다이렉트 : 서버에서 서버로 이동합니다.
		String nextPage = "redirect:/admin";
		
//		session.invalidate();
		// 세션을 통채로 날리지 않고 "signInedAdminMemberID" 값만 제거합니다.
		session.removeAttribute("signInedAdminMemberID");
		
		return nextPage;
	}
	
	/*
	 * 관리자 목록 - Model
	 */
	/*
	@GetMapping("/listupAdmin")  
	// 서버에서 클라이언트에게 데이터를 전달할때 model을 사용합니다.
	public String listupAdmin(Model model) {
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		String nextPage = "admin/member/listup_admins";
		
		List<AdminMemberDto> adminMemberDtos = adminMemberService.listupAdmin();
		
		model.addAttribute("adminMemberDtos", adminMemberDtos);
		
		return nextPage;
	}
	*/
	
	/*
	 * 관리자 목록 - ModelAndView
	 * Model : 서버에서 클라이언트로 데이터만 전송할 때
	 * ModelAndView : 서버에서 클라이언트로 데이터&뷰까지 담당할 때
	 */
	@GetMapping("/listupAdmin")  
	// 서버에서 클라이언트에게 데이터를 전달할때 model을 사용합니다.
	public ModelAndView listupAdmin(HttpSession session) {
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		String nextPage = "admin/member/listup_admins";
		
		ModelAndView modelAndView = new ModelAndView();
		
		Object object = session.getAttribute("signInedAdminMemberID");
		// 로그인된 유저가 없다면 로그인페이지로 보냅니다.
		if (object == null) {
			modelAndView.setViewName("redirect:/admin/member/loginForm");
			return modelAndView;
			
		} 
		
		List<AdminMemberDto> adminMemberDtos = adminMemberService.listupAdmin();
		
		modelAndView.setViewName(nextPage);
		modelAndView.addObject("adminMemberDtos", adminMemberDtos);
		return modelAndView;

	}
	
	@GetMapping("/setAdminApproval")
	public String setAdminApproval(@RequestParam("a_m_no") int a_m_no, 
			HttpSession session) {
		System.out.println(CLASS_NAME.concat("setAdminApproval()"));
		
		String nextPage = "redirect:/admin/member/listupAdmin";
		
		Object object = session.getAttribute("signInedAdminMemberID");
		if (object == null) {
			nextPage = "redirect:/admin/member/loginForm";
			return nextPage;
		}
		
		adminMemberService.setAdminApproval(a_m_no);
		
		return nextPage;
	}
	
	/*
	 * 계정 수정 양식
	 */
	@GetMapping("/modifyAccountForm")
	public String modifyAccountForm(HttpSession session, Model model) {
		System.out.println(CLASS_NAME.concat("modifyAccountForm()"));
	
		String nextPage = "admin/member/modify_account_form";
		
		Object object = session.getAttribute("signInedAdminMemberID");
		
		// 로그인된 유저가 없다면 로그인페이지로 보냅니다.
		if (object == null) {
			return "redirect:/admin/member/loginForm";
		}
		
		// Object를 String으로 형변환해서 넘겨줍니다.
		AdminMemberDto signInedAdminMemberDto = 
				adminMemberService.modifyAccountForm(String.valueOf(object));
		
		model.addAttribute("signInedAdminMemberDto", signInedAdminMemberDto);
		
		return nextPage;
	}

	@PostMapping("/modifyAccountConfirm")
	public String modifyAccountConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("modifyAccountConfirm()"));
		
		String nextPage = "admin/member/modify_account_ok";
		
		int result = adminMemberService.modifyAccountConfirm(adminMemberDto);
		
		if (result <= 0)
			nextPage = "admin/member/modify_account_ng";
			
		return nextPage;
	}
	
	@GetMapping("/findPasswordForm")
	public String findPasswordForm() {
		System.out.println(CLASS_NAME.concat("findPasswordForm()"));
	
		String nextPage = "admin/member/find_password_form";
		
		return nextPage;
	}
	
	/*
	 * 비밀번호 찾기 확인
	 */
	@PostMapping("/findPasswordConfirm")
	public String findPasswordConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("findPasswordConfirm()"));
		
		String nextPage = "admin/member/find_password_ok";
		
		int result = adminMemberService.findPasswordConfirm(adminMemberDto);
		
		if (result <= 0) {
			nextPage = "admin/member/find_password_ng";
		}
		
		return nextPage;
	}
	
}
