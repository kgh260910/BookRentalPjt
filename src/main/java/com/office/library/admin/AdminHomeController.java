package com.office.library.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")   //클래스위에 @RequestMapping할 경우 공통부분을 명시할 수 있다.
public class AdminHomeController {
	
	// /admin으로 들어오거나 /admin/으로 들어오는 2가지 경우를 모두 매핑합니다.
	//@RequestMapping({"/admin", "/admin/"})
	// 클래스에 공통부분을 적어놓아 아래와 같이 적어도 인식합니다.
	@RequestMapping({"", "/"})                 
	public String home() {
		System.out.println("[AdminHomeController] home()");
		
		String nextPage = "admin/home";
		
		return nextPage;
	}

}
