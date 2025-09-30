import React, { useState } from 'react'
import axios from 'axios';

const Login = () => {

  const [password, setPasswordValue] = useState("");
  const [userId, setUserIdValue] = useState("");

  const setUserId = (e) => {
    setUserIdValue(e.target.value);
  }

  const setPassword = (e) => {
      setPasswordValue(e.target.value)
  }


  const handleSubmit = async (e) => {
    e.preventDefault();
    console.log("Form submit  - " + userId +"    " + password);

    // create an object with userId and password for passing the api
    const data = {
      "userId" : userId,
      "password" : password
    }

    try{
      const response = await axios.post("http://localhost:8080/loginUser", data);

      console.log("this is the response  " + response.data)
      if(!response.data ){
        alert("Invalid User Id or Password");
      }
      else{
        alert("Login successfilly ");
      }
    } catch(error){
      console.log(error);
    }

  }

  const redirectToRegister = () =>{
    window.location.href = "./Register"
  }
 
  return (
    <>
      <div className="container">
        <form onSubmit={handleSubmit}>
          <label> Enter your Email </label>
          <input type="email" placeholder='Enter email' value={userId} onChange={setUserId} />
          <br />
          <label >Password</label>
          <input type='password' placeholder='Enter password' value={password} onChange={setPassword} />
          <br />
          <a onClick={redirectToRegister}> Dont have an account</a>
          <button>Submit</button>
        </form>
      </div>
    </>

  )
}

export default Login