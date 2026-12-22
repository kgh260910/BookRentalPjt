<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>

	const loginForm = () => {
		console.log('loginForm()');
		
		let form = document.login_form;
		if (form.u_m_id.value === '') {
			alert('Input member ID!!');
			form.u_m_id.focus();
			
		} else if (form.u_m_pw.value === '') {
			alert('Input member PW!!');
			form.u_m_pw.focus();
		
		} else {
			form.submit();
		}	
		
	}

</script>