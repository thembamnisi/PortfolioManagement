import React, { useState } from 'react';
import PortfolioDashboard from './components/PortfolioDashboard';
import WithdrawalForm from './components/WithdrawalForm';
import WithdrawalHistory from './components/WithdrawalHistory';

/**
 * Main App Component
 * Orchestrates all features and manages state
 * Combines Portfolio Dashboard, Withdrawal Form, and Withdrawal History
 * AI Usage: App structure generated with AI assistance - integration implemented manually
 */
function App() {
    const [selectedInvestor, setSelectedInvestor] = useState(null);
    const [currentTab, setCurrentTab] = useState('dashboard');
    const [refreshWithdrawals, setRefreshWithdrawals] = useState(0);

    const handleInvestorSelect = (investor) => {
        setSelectedInvestor(investor);
    };

    const handleWithdrawalCreated = (withdrawal) => {
        // Trigger refresh of withdrawal history
        setRefreshWithdrawals(prev => prev + 1);
        setCurrentTab('history');
    };

    return (
        <div className="container">
            <header>
                <h1>🏢 Enviro365 Investment Withdrawal System</h1>
                <p>Manage your investment portfolio and submit withdrawal requests</p>
            </header>

            <nav>
                <button 
                    onClick={() => setCurrentTab('dashboard')}
                    className={currentTab === 'dashboard' ? 'active' : ''}
                >
                    📊 Dashboard
                </button>
                <button 
                    onClick={() => setCurrentTab('form')}
                    className={currentTab === 'form' ? 'active' : ''}
                    disabled={!selectedInvestor}
                    title={!selectedInvestor ? 'Please select an investor first' : ''}
                >
                    💰 Withdrawal Request
                </button>
                <button 
                    onClick={() => setCurrentTab('history')}
                    className={currentTab === 'history' ? 'active' : ''}
                >
                    📋 History
                </button>
            </nav>

            {currentTab === 'dashboard' && (
                <div className="main-content">
                    <PortfolioDashboard 
                        selectedInvestor={selectedInvestor}
                        onInvestorSelect={handleInvestorSelect}
                    />
                </div>
            )}

            {currentTab === 'form' && selectedInvestor && (
                <div className="main-content">
                    <WithdrawalForm 
                        selectedInvestor={selectedInvestor}
                        onWithdrawalCreated={handleWithdrawalCreated}
                    />
                </div>
            )}

            {currentTab === 'history' && (
                <div className="main-content">
                    <WithdrawalHistory 
                        selectedInvestor={selectedInvestor}
                        triggerRefresh={refreshWithdrawals}
                    />
                </div>
            )}
        </div>
    );
}

export default App;
