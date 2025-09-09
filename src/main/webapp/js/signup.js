function validation(){
  if(document.signupForm.full_name.value ==""){
    alert("Name cannot be empty")
	document.signupForm.full_name.focus();
	return false;
  }
  
  if(document.signupForm.email.value == ""){
	  alert("Enter a valid email")
	  document.signupForm.email.focus();
	  return false;
  }
  
  if(!/^[0-9]{10}$/.test(document.signupForm.phone.value))
  {
	  alert("Enter valid phone number")
	  document.signupForm.phone.focus();
	  return false;
  }
  
  if(document.signupForm.address.value == ""){
	  alert("Address cannot be empty")
	  document.signupForm.address.focus();
	  return false;
  }
  
  if(!/^[0-9]{6}$/.test(document.signupForm.pincode.value))
  {
	  alert("Enter valid picode")
	  document.signupForm.pincode.focus();
	  return false
  }
  
  if(document.signupForm.password.value == "")
  {
	  alert("Password caanot be empty")
	  document.signupForm.password.focus();
	  return false
  }
  
  return true;
  
  
}