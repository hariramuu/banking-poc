import React, { useState } from 'react'
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom'
import Login from './components/Login'
import CustomerDashboard from './components/CustomerDashboard'
import SuperAdminDashboard from './components/SuperAdminDashboard'
import './App.css'

function App() {
  const [user, setUser] = useState(null)
  const [userType, setUserType] = useState(null)

  const handleLogin = (userData, type) => {
    setUser(userData)
    setUserType(type)
  }

  const handleLogout = () => {
    setUser(null)
    setUserType(null)
  }

  return (
    <Router>
      <div className="App">
        <Routes>
          <Route 
            path="/" 
            element={
              user ? (
                <Navigate to={userType === 'admin' ? '/admin' : '/customer'} />
              ) : (
                <Login onLogin={handleLogin} />
              )
            } 
          />
          <Route 
            path="/customer" 
            element={
              user && userType === 'customer' ? (
                <CustomerDashboard user={user} onLogout={handleLogout} />
              ) : (
                <Navigate to="/" />
              )
            } 
          />
          <Route 
            path="/admin" 
            element={
              user && userType === 'admin' ? (
                <SuperAdminDashboard onLogout={handleLogout} />
              ) : (
                <Navigate to="/" />
              )
            } 
          />
        </Routes>
      </div>
    </Router>
  )
}

export default App



