import React, { useState } from 'react'
import api from '../services/api'
import './Login.css'

const Login = ({ onLogin }) => {
  const [loginType, setLoginType] = useState('customer')
  const [cardNumber, setCardNumber] = useState('')
  const [pin, setPin] = useState('')
  const [adminPassword, setAdminPassword] = useState('')
  const [error, setError] = useState('')
  const [loading, setLoading] = useState(false)

  const handleCustomerLogin = async (e) => {
    e.preventDefault()
    setError('')
    setLoading(true)

    try {
      const response = await api.login(cardNumber, pin)
      if (response.success) {
        onLogin({ cardNumber, pin, balance: response.balance }, 'customer')
      } else {
        setError(response.message || 'Login failed')
      }
    } catch (err) {
      setError(err.response?.data?.message || 'Login failed. Please try again.')
    } finally {
      setLoading(false)
    }
  }

  const handleAdminLogin = (e) => {
    e.preventDefault()
    setError('')
    
    // Hardcoded Super Admin password
    if (adminPassword === 'admin123') {
      onLogin({ username: 'superadmin' }, 'admin')
    } else {
      setError('Invalid admin password')
    }
  }

  return (
    <div className="login-container">
      <div className="login-card">
        <h1>Simplified Banking System</h1>
        <div className="login-tabs">
          <button
            className={loginType === 'customer' ? 'active' : ''}
            onClick={() => {
              setLoginType('customer')
              setError('')
            }}
          >
            Customer
          </button>
          <button
            className={loginType === 'admin' ? 'active' : ''}
            onClick={() => {
              setLoginType('admin')
              setError('')
            }}
          >
            Super Admin
          </button>
        </div>

        {loginType === 'customer' ? (
          <form onSubmit={handleCustomerLogin} className="login-form">
            <div className="form-group">
              <label>Card Number</label>
              <input
                type="text"
                value={cardNumber}
                onChange={(e) => setCardNumber(e.target.value)}
                placeholder="Enter card number"
                required
                maxLength="16"
              />
            </div>
            <div className="form-group">
              <label>PIN</label>
              <input
                type="password"
                value={pin}
                onChange={(e) => setPin(e.target.value)}
                placeholder="Enter PIN"
                required
                maxLength="4"
              />
            </div>
            {error && <div className="error-message">{error}</div>}
            <button type="submit" disabled={loading} className="login-button">
              {loading ? 'Logging in...' : 'Login'}
            </button>
          </form>
        ) : (
          <form onSubmit={handleAdminLogin} className="login-form">
            <div className="form-group">
              <label>Admin Password</label>
              <input
                type="password"
                value={adminPassword}
                onChange={(e) => setAdminPassword(e.target.value)}
                placeholder="Enter admin password"
                required
              />
            </div>
            <div className="admin-hint">Default password: admin123</div>
            {error && <div className="error-message">{error}</div>}
            <button type="submit" className="login-button">
              Login as Admin
            </button>
          </form>
        )}
      </div>
    </div>
  )
}

export default Login

