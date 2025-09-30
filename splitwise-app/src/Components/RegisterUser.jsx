import React, { useState } from "react";
import "../CSS/RegisterUser.css"; // Add a CSS file for styling

const RegisterUser = () => {
  const [formData, setFormData] = useState({
    name: "",
    email: "",
    password: "",
    repeatPassword: ""
  });

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (formData.password !== formData.repeatPassword) {
      alert("Passwords do not match");
      return;
    }
    
    try {
      const response = await fetch("http://localhost:8080/api/users/register", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({
          name: formData.name,
          email: formData.email,
          password: formData.password
        })
      });
      
      if (response.ok) {
        alert("User registered successfully");
      } else {
        alert("Registration failed");
      }
    } catch (error) {
      console.error("Error registering user", error);
    }
  };

  return (
    <div className="register-container">
      <div className="register-box">
        <h2>Register</h2>
        <p>Kindly fill in this form to register.</p>
        <form onSubmit={handleSubmit}>
          <div className="input-group">
            <label>Username</label>
            <input type="text" name="name" placeholder="Enter username" value={formData.name} onChange={handleChange} required />
          </div>
          <div className="input-group">
            <label>Email</label>
            <input type="email" name="email" placeholder="Enter email" value={formData.email} onChange={handleChange} required />
          </div>
          <div className="input-group">
            <label>Password</label>
            <input type="password" name="password" placeholder="Enter password" value={formData.password} onChange={handleChange} required />
          </div>
          <div className="input-group">
            <label>Repeat Password</label>
            <input type="password" name="repeatPassword" placeholder="Repeat password" value={formData.repeatPassword} onChange={handleChange} required />
          </div>
          <button type="submit" className="register-button">Register</button>
        </form>
        <p className="login-link">Already have an account? <a href="/login">Log in.</a></p>
      </div>
    </div>
  );
};

export default RegisterUser;
