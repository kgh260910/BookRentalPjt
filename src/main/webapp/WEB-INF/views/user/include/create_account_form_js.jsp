<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>

	const createAccountForm = () => {
		console.log('createAccountForm()');
		
		let form = document.create_account_form;
		if (form.u_m_id.value === '') {
			alert('Input new member ID!!');
			form.u_m_id.focus();
			
		} else if (form.u_m_pw.value === '') {
			alert('Input new member PW!!');
			form.u_m_pw.focus();
			
		} else if (form.u_m_pw_again.value === '') {
			alert('Input new member AGAIN!!');
			form.u_m_pw_again.focus();
			
		} else if (form.u_m_pw.value !== form.u_m_pw_again.value) {
			alert('Please check your password again!!');
			form.u_m_pw.value = '';
			form.u_m_pw_again.value = '';
			form.u_m_pw.focus();
			
		} else if (form.u_m_name.value === '') {
			alert('Input new member NAME!!');
			form.u_m_name.focus();
		
		} else if (form.u_m_gender.value === '') {
			alert('Input new member GENDER!!');
			form.u_m_gender.focus();
		
		} else if (form.u_m_mail.value === '') {
			alert('Input new member MAIL!!');
			form.u_m_mail.focus();
		
		} else if (form.u_m_phone.value === '') {
			alert('Input new member PHONE!!');
			form.u_m_phone.focus();
		
		} else {
			form.submit();
		}	
		
	}

</script>