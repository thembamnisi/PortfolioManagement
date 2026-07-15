import axios from 'axios';

const API_URL = 'http://localhost:8080/api';

const apiClient = axios.create({
    baseURL: API_URL,
    headers: {
        'Content-Type': 'application/json'
    }
});

/**
 * Investor API Service
 * AI Usage: Service methods generated with AI - API integration implemented manually
 */
export const investorService = {
    getAllInvestors: () => apiClient.get('/investors'),
    getInvestorById: (id) => apiClient.get(`/investors/${id}`),
    getInvestorByEmail: (email) => apiClient.get(`/investors/email/${email}`)
};

/**
 * Portfolio API Service
 */
export const portfolioService = {
    getPortfolioById: (id) => apiClient.get(`/portfolios/${id}`),
    getPortfoliosByInvestor: (investorId) => apiClient.get(`/portfolios/investor/${investorId}`),
    getAllInvestments: () => apiClient.get('/portfolios/investments'),
    getInvestmentById: (id) => apiClient.get(`/portfolios/investments/${id}`),
    getInvestmentsByType: (type) => apiClient.get(`/investments/type/${type}`)
};

/**
 * Withdrawal API Service
 * Handles withdrawal requests and exports
 */
export const withdrawalService = {
    createWithdrawal: (request) => apiClient.post('/withdrawals', request),
    getWithdrawalById: (id) => apiClient.get(`/withdrawals/${id}`),
    getWithdrawalsByInvestor: (investorId) => apiClient.get(`/withdrawals/investor/${investorId}`),
    getAllWithdrawals: () => apiClient.get('/withdrawals'),
    exportWithdrawalsCSV: (investorId) => 
        apiClient.get('/withdrawals/export/csv', {
            params: { investorId },
            responseType: 'blob'
        })
};

export default apiClient;
