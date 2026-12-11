import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Register() {
  const [form, setForm] = useState({
    name: '',
    username: '',
    email: '',
    password: '',
    role: 'CUSTOMER',
  });
  const { register } = useAuth();
  const navigate = useNavigate();

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await register(form.name, form.username, form.email, form.password, form.role);
      navigate('/login');
    } catch (err) {
      alert('Registration failed');
    }
  };

  return (
    <div style={{ padding: 20 }}>
      <h2>Register</h2>
      <form onSubmit={handleSubmit}>
        <input name="name" placeholder="Name" onChange={handleChange} required /><br/><br/>
        <input name="username" placeholder="Username" onChange={handleChange} required /><br/><br/>
        <input name="email" type="email" placeholder="Email" onChange={handleChange} required /><br/><br/>
        <input name="password" type="password" placeholder="Password" onChange={handleChange} required /><br/><br/>
        <select name="role" onChange={handleChange} value={form.role}>
          <option value="CUSTOMER">Customer</option>
          <option value="EMPLOYEE">Employee</option>
          <option value="ADMIN">Admin</option>
        </select><br/><br/>
        <button type="submit">Register</button>
      </form>
    </div>
  );
}
