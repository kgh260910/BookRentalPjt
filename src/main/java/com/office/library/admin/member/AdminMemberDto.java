package com.office.library.admin.member;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Getter
//@Setter
@Data                // 모든 멤버필드 getter , setter
@NoArgsConstructor   // 디폴트 생성자
@AllArgsConstructor  // 모든 멤버필드 주입 받는 생성자
public class AdminMemberDto {
	
	private int a_m_no;			
	private int a_m_approval;	
	private String a_m_id;			
	private String a_m_pw;			
	private String a_m_name;	
	private String a_m_gender;		
	private String a_m_part;		
	private String a_m_position;	
	private String a_m_mail;		
	private String a_m_phone;		
	private String a_m_reg_date;
	private String a_m_mod_date;
	
}
