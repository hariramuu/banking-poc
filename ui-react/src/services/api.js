import axios from 'axios'

const SYSTEM1_URL = import.meta.env.VITE_SYSTEM1_URL || 'http://localhost:8080/api'
const SYSTEM2_URL = import.meta.env.VITE_SYSTEM2_URL || 'http://localhost:8081/api'

const api = {
  // System 1 - Transaction endpoint
  processTransaction: async (transactionData) => {
    const response = await axios.post(`${SYSTEM1_URL}/transaction`, transactionData)
    return response.data
  },

  // System 2 - Auth endpoint
  login: async (cardNumber, pin) => {
    const response = await axios.post(`${SYSTEM2_URL}/auth/login`, {
      cardNumber,
      pin
    })
    return response.data
  },

  // System 2 - Get all transactions (Super Admin)
  getAllTransactions: async () => {
    const response = await axios.get(`${SYSTEM2_URL}/transactions`)
    return response.data
  },

  // System 2 - Get transactions by card (Customer)
  getTransactionsByCard: async (cardNumber) => {
    const response = await axios.get(`${SYSTEM2_URL}/transactions/${cardNumber}`)
    return response.data
  }
}

export default api


