function encrypt(){

    let e = document.getElementById("ebtn")
    let d = document.getElementById("dbtn")

    e.style.backgroundColor ="green"
    e.style.color = "white"


    d.style.backgroundColor= "white"
    d.style.color = "black"

    document.getElementById("eform").style.display = "flex"
    document.getElementById("dform").style.display ="none"  
}

function decrypt(){

    let e = document.getElementById("ebtn")
    let d = document.getElementById("dbtn")

    e.style.backgroundColor ="white"
    e.style.color = "black"


    d.style.backgroundColor= "green"
    d.style.color = "white"

    document.getElementById("eform").style.display = "none"
    document.getElementById("dform").style.display ="flex"  

}
function encryptMessage(){
   let msg = document.getElementById("amsg").value
    let pwd = document.getElementById("epwd").value


    if(msg.trim()=="" || pwd.trim()==""){
        alert ("Please fill all the details")
    }

    fetch(`http://localhost:8080/encode?msg=${msg.trim()}&password=${pwd.trim()}`,{
         method :"POST"
    }).then((res)=>res.text()
       .then((data)=>{
         alert(+ data)
    }
       )
    ).catch()
    document.getElementById("amsg").value =""
    document.getElementById("epwd").value = ""

}
function decryptMessage(){
   let msg = document.getElementById("emsg").value
    let pwd = document.getElementById("dpwd").value


    if(msg.trim()=="" || pwd.trim()==""){
        alert ("Please fill all the details")
    }

    fetch(`http://localhost:8080/decode?encrypted=${msg.trim()}&password=${pwd.trim()}`,{
         method :"POST"
    }).then((res)=>res.text()
       .then((data)=>{
         alert("Your actual message is : "+data)
    }
       )
    ).catch()
    document.getElementById("emsg").value =""
    document.getElementById("dpwd").value = ""

}
