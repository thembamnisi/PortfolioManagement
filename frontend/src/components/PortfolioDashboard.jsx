import React, { useState, useEffect } from 'react';
import { investorService, portfolioService } from '../services/apiService';

/**
 * Portfolio Dashboard Component
 * Displays investor information and investment portfolio
 * Advanced Feature: UI validation and real-time API integration
 */
function PortfolioDashboard({ selectedInvestor, onInvestorSelect }) {
    const [investors, setInvestors] = useState([]);
    const [portfolios, setPortfolios] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    // Load all investors on component mount
    useEffect(() => {
        loadInvestors();
    }, []);

    // Load portfolios when investor is selected
    useEffect(() => {
        if (selectedInvestor) {
            loadPortfolios(selectedInvestor.id);
        }
    }, [selectedInvestor]);

    const loadInvestors = async () => {
        setLoading(true);
        setError(null);
        try {
            const response = await investorService.getAllInvestors();
            setInvestors(response.data);
        } catch (err) {
            setError('Failed to load investors: ' + (err.response?.data?.details || err.message));
        } finally {
            setLoading(false);
        }
    };

    const loadPortfolios = async (investorId) => {
        setLoading(true);
        setError(null);
        try {
            const response = await portfolioService.getPortfoliosByInvestor(investorId);
            setPortfolios(response.data);
        } catch (err) {
            setError('Failed to load portfolios: ' + (err.response?.data?.details || err.message));
        } finally {
            setLoading(false);
        }
    };

    const handleSelectInvestor = (investor) => {
        onInvestorSelect(investor);
    };

    return (
        <div className="card">
            <h2>📊 Portfolio Dashboard</h2>

            {error && <div className="alert error">{error}</div>}

            <div>
                <h3>Select Investor</h3>
                {loading && <div className="loading">Loading investors...</div>}
                {!loading && (
                    <div className="investor-list">
                        {investors.map(investor => (
                            <div 
                                key={investor.id}
                                className={`investor-item ${selectedInvestor?.id === investor.id ? 'active' : ''}`}
                                onClick={() => handleSelectInvestor(investor)}
                            >
                                <p className="name">👤 {investor.firstName} {investor.lastName}</p>
                                <p className="email">📧 {investor.email}</p>
                                <p>🎂 Age: {investor.age} years</p>
                                {investor.age > 65 && (
                                    <p style={{color: '#28a745', fontSize: '12px'}}>✓ Eligible for Retirement Withdrawal</p>
                                )}
                            </div>
                        ))}
                    </div>
                )}
            </div>

            {selectedInvestor && (
                <div className="portfolio-info">
                    <h3>📋 Investor Information</h3>
                    <p>
                        <span className="info-label">Name:</span>
                        <span className="info-value">{selectedInvestor.firstName} {selectedInvestor.lastName}</span>
                    </p>
                    <p>
                        <span className="info-label">Email:</span>
                        <span className="info-value">{selectedInvestor.email}</span>
                    </p>
                    <p>
                        <span className="info-label">ID Number:</span>
                        <span className="info-value">{selectedInvestor.identificationNumber}</span>
                    </p>
                    <p>
                        <span className="info-label">Account:</span>
                        <span className="info-value">{selectedInvestor.investmentAccount}</span>
                    </p>
                    <p>
                        <span className="info-label">Date of Birth:</span>
                        <span className="info-value">{selectedInvestor.dateOfBirth}</span>
                    </p>
                    <p>
                        <span className="info-label">Age:</span>
                        <span className="info-value">{selectedInvestor.age} years</span>
                    </p>
                </div>
            )}

            {selectedInvestor && portfolios.length > 0 && (
                <div>
                    <h3>💼 Investment Portfolio</h3>
                    {portfolios.map(portfolio => (
                        <div key={portfolio.id} className="portfolio-item">
                            <h4>{portfolio.portfolioName}</h4>
                            <p>
                                <span className="info-label">Product:</span>
                                <span className="info-value">{portfolio.investment.productName}</span>
                            </p>
                            <p>
                                <span className="info-label">Description:</span>
                                {portfolio.investment.productDescription}
                            </p>
                            <p>
                                <span className="info-label">Type:</span>
                                <span className="info-value">{portfolio.investment.investmentType}</span>
                            </p>
                            <p>
                                <span className="info-label">Current Balance:</span>
                                <span className="info-value">R{parseFloat(portfolio.investment.currentBalance).toFixed(2).replace(/\B(?=(\d{3})+(?!\d))/g, ',')}</span>
                            </p>
                            <p>
                                <span className="info-label">Interest Rate:</span>
                                <span className="info-value">{portfolio.investment.interestRate}%</span>
                            </p>
                            <p>
                                <span className="info-label">Max Withdrawal (90%):</span>
                                <span className="info-value">R{parseFloat(portfolio.investment.maximumWithdrawalAmount).toFixed(2).replace(/\B(?=(\d{3})+(?!\d))/g, ',')}</span>
                            </p>
                        </div>
                    ))}
                </div>
            )}

            {selectedInvestor && portfolios.length === 0 && !loading && (
                <div className="alert info">No portfolios found for this investor.</div>
            )}
        </div>
    );
}

export default PortfolioDashboard;
