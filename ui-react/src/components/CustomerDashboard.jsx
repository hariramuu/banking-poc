import React, { useState, useEffect } from 'react'
import api from '../services/api'
import './CustomerDashboard.css'

const CustomerDashboard = ({ user, onLogout }) => {
  const [balance, setBalance] = useState(user.balance)
  const [transactions, setTransactions] = useState([])
  const [topupAmount, setTopupAmount] = useState('')
  const [loading, setLoading] = useState(false)
  const [message, setMessage] = useState('')
  const [loadingTransactions, setLoadingTransactions] = useState(true)

  useEffect(() => {
    loadTransactions()
  }, [])

  const loadTransactions = async () => {
    try {
      const data = await api.getTransactionsByCard(user.cardNumber)
      setTransactions(data)
    } catch (err) {
      console.error('Failed to load transactions:', err)
    } finally {
      setLoadingTransactions(false)
    }
  }

  const handleTopup = async (e) => {
    e.preventDefault()
    setMessage('')
    setLoading(true)

    try {
      const response = await api.processTransaction({
        cardNumber: user.cardNumber,
        pin: user.pin,
        amount: parseFloat(topupAmount),
        type: 'topup'
      })

      if (response.status === 'success') {
        setBalance(response.balance)
        setTopupAmount('')
        setMessage('Top-up successful!')
        loadTransactions()
      } else {
        setMessage(`Error: ${response.reason}`)
      }
    } catch (err) {
      setMessage('Failed to process top-up. Please try again.')
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="dashboard-container">
      <div className="dashboard-header">
        <h1>Customer Dashboard</h1>
        <button onClick={onLogout} className="logout-button">
          Logout
        </button>
      </div>

      <div className="dashboard-content">
        <div className="balance-card">
          <h2>Current Balance</h2>
          <div className="balance-amount">${balance.toFixed(2)}</div>
          <div className="card-number">Card: {user.cardNumber}</div>
        </div>

        <div className="topup-section">
          <h2>Top Up Account</h2>
          <form onSubmit={handleTopup} className="topup-form">
            <input
              type="number"
              step="0.01"
              min="0.01"
              value={topupAmount}
              onChange={(e) => setTopupAmount(e.target.value)}
              placeholder="Enter amount"
              required
            />
            <button type="submit" disabled={loading} className="topup-button">
              {loading ? 'Processing...' : 'Top Up'}
            </button>
          </form>
          {message && (
            <div className={message.includes('Error') ? 'error-message' : 'success-message'}>
              {message}
            </div>
          )}
        </div>

        <div className="transactions-section">
          <h2>Transaction History</h2>
          {loadingTransactions ? (
            <div className="loading">Loading transactions...</div>
          ) : transactions.length === 0 ? (
            <div className="no-transactions">No transactions found</div>
          ) : (
            <table className="transactions-table">
              <thead>
                <tr>
                  <th>Date & Time</th>
                  <th>Type</th>
                  <th>Amount</th>
                  <th>Status</th>
                </tr>
              </thead>
              <tbody>
                {transactions.map((tx) => (
                  <tr key={tx.id}>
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
          )}
        </div>
      </div>
    </div>
  )
}

export default CustomerDashboard

