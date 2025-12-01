import React, { useState, useEffect } from 'react'
import api from '../services/api'
import './SuperAdminDashboard.css'

const SuperAdminDashboard = ({ onLogout }) => {
  const [transactions, setTransactions] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    loadTransactions()
    // Refresh every 5 seconds
    const interval = setInterval(loadTransactions, 5000)
    return () => clearInterval(interval)
  }, [])

  const loadTransactions = async () => {
    try {
      const data = await api.getAllTransactions()
      setTransactions(data)
      setError('')
    } catch (err) {
      setError('Failed to load transactions')
      console.error(err)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="admin-dashboard-container">
      <div className="admin-dashboard-header">
        <h1>Super Admin Dashboard</h1>
        <button onClick={onLogout} className="logout-button">
          Logout
        </button>
      </div>

      <div className="admin-content">
        <div className="admin-info">
          <p>Viewing all transactions across all cards</p>
          <p className="transaction-count">Total Transactions: {transactions.length}</p>
        </div>

        {error && <div className="error-message">{error}</div>}

        {loading ? (
          <div className="loading">Loading transactions...</div>
        ) : transactions.length === 0 ? (
          <div className="no-transactions">No transactions found</div>
        ) : (
          <div className="transactions-container">
            <table className="admin-transactions-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Card Number</th>
                  <th>Date & Time</th>
                  <th>Type</th>
                  <th>Amount</th>
                  <th>Status</th>
                </tr>
              </thead>
              <tbody>
                {transactions.map((tx) => (
                  <tr key={tx.id}>
                    <td>{tx.id}</td>
                    <td>{tx.cardNumber}</td>
                    <td>{new Date(tx.timestamp).toLocaleString()}</td>
                    <td>
                      <span className={`type-badge ${tx.type}`}>
                        {tx.type.toUpperCase()}
                      </span>
                    </td>
                    <td>${tx.amount.toFixed(2)}</td>
                    <td>
                      <span className={`status-badge ${tx.status}`}>
                        {tx.status}
                      </span>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  )
}

export default SuperAdminDashboard



