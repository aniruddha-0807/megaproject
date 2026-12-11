import React, { createContext, useState, useContext } from 'react';
import axiosClient from '../api/axiosClient';

const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);

  const login = async (username, password) => {
    const res = await axiosClient.post('/auth/login', { username, password });
    const { token, username: uname, role } = res.data;
    localStorage.setItem('token', token);
    setUser({ username: uname, role });
  };

  const register = async (name, username, email, password, role) => {
    await axiosClient.post('/auth/register', { name, username, email, password, role });
  };

  const logout = () => {
    localStorage.removeItem('token');
    setUser(null);
  };

  return (
    <AuthContext.Provider value={{ user, login, register, logout }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => useContext(AuthContext);
