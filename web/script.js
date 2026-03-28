const form= document.querySelector("form");

form.addEventListener("submit",function(event){
    event.preventDefault();
    const name=document.querySelector("input[type='text']").value.trim();
    const email =document.querySelector("input[type='email']").value.trim();
    const number =document.querySelector("input[type='tel']").value.trim();

     if(name===""||number === "" ||email === ""){
        alert("Please fill all fields!");
        return;
     }

     if(number.length !== 10){
        alert("Enter a valid 10-digit number!");
        return;
     }
     if(!email.includes("@") || !email.includes(".")){
        alert("Enter a valid email !");
        return;
     }
     alert("Login Successfull");

     form.reset();
});