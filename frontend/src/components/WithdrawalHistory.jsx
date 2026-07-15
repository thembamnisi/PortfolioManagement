import React, { useState, useEffect } from 'react';
import { withdrawalService } from '../services/apiService';

/**
 * Withdrawal History Component
 * Displays all withdrawal requests with filtering and CSV export
 * Advanced Features:
 * - Real-time data loading
 * - Filtering by investor
 * - CSV export functionality
 * - Status badges
 */
function WithdrawalHistory({ selectedInvestor, triggerRefresh }) {
    const [withdrawals, setWithdrawals] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);
    const [exportLoading, setExportLoading] = useState(false);

    // Load withdrawals on component mount and when refresh is triggered or investor changes
    useEffect(() => {
        loadWithdrawals();
    }, [selectedInvestor, triggerRefresh]);

    const loadWithdrawals = async () => {
        setLoading(true);
        setError(null);
        try {
            let response;
            if (selectedInvestor) {
                response = await withdrawalService.getWithdrawalsByInvestor(selectedInvestor.id);
            } else {
                response = await withdrawalService.getAllWithdrawals();
            }
            setWithdrawals(response.data);
        } catch (err) {
            setError('Failed to load withdrawals: ' + (err.response?.data?.details || err.message));
        } finally {
            setLoading(false);
        }
    };

    const handleExportCSV = async () => {
        setExportLoading(true);
        try {
            const response = await withdrawalService.exportWithdrawalsCSV(selectedInvestor?.id);
            
            // Create blob and download
            const url = window.URL.createObjectURL(new Blob([response.data]));
            const link = document.createElement('a');
            link.href = url;
            link.setAttribute('download', `withdrawals_${new Date().toISOString().split('T')[0]}.csv`);
            document.body.appendChild(link);
            link.click();
            link.parentNode.removeChild(link);
            window.URL.revokeObjectURL(url);
        } catch (err) {
            setError('Failed to export CSV: ' + (err.response?.data?.details || err.message));
        } finally {
            setExportLoading(false);
        }
    };

    const getStatusBadge = (status) => {
        const statusClass = `status-${status.toLowerCase()}`;
        return `<span class="status-badge ${statusClass}">${status}</span>`;
    };

    const formatAmount = (amount) => {
        return `R${parseFloat(amount).toFixed(2).replace(/\B(?=(\d{3})+(?!\d))/g, ',')}`;
    };

    const formatDate = (dateString) => {
        if (!dateString) return '-';
        const date = new Date(dateString);
        return date.toLocaleString('en-ZA', {
            year: 'numeric',
            month: '2-digit',
            day: '2-digit',
            hour: '2-digit',
            minute: '2-digit'
        });
    };

    return (
        <div className="card">
            <h2>📋 Withdrawal History</h2>

            {error && <div className="alert error">{error}</div>}

            <div style={{marginBottom: '15px'}}>
                <button 
                    onClick={loadWithdrawals}
                    className="btn-secondary"
                    style={{marginRight: '10px'}}
                    disabled={loading}
                >
                    🔄 Refresh
                </button>
                <button 
                    onClick={handleExportCSV}
                    className="btn-success"
                    disabled={exportLoading || withdrawals.length === 0}
                >
                    {exportLoading ? '⏳ Exporting...' : '📥 Download CSV'}
                </button>
            </div>

            {loading && <div className="loading">Loading withdrawal history...</div>}

            {!loading && withdrawals.length === 0 && (
                <div className="alert info">
                    {selectedInvestor 
                        ? 'No withdrawals found for this investor.' 
                        : 'No withdrawals in the system yet.'}
                </div>
            )}

            {!loading && withdrawals.length > 0 && (
                <div className="table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Investor</th>
                                <th>Product</th>
                                <th>Amount</th>
                                <th>Type</th>
                                <th>Status</th>
                                <th>Created Date</th>
                                <th>Processed Date</th>
                            </tr>
                        </thead>
                        <tbody>
                            {withdrawals.map(withdrawal => (
                                <tr key={withdrawal.id}>
                                    <td>#{withdrawal.id}</td>
                                    <td>{withdrawal.investorName}</td>
                                    <td>{withdrawal.investmentProductName}</td>
                                    <td>{formatAmount(withdrawal.withdrawalAmount)}</td>
                                    <td>{withdrawal.withdrawalType}</td>
                                    <td>
                                        <span className={`status-badge status-${withdrawal.status.toLowerCase()}`}>
                                            {withdrawal.status}
                                        </span>
                                    </td>
                                    <td>{formatDate(withdrawal.createdDate)}</td>
                                    <td>{formatDate(withdrawal.processedDate)}</td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                    {withdrawal.rejectionReason && (
                        <div className="alert error" style={{marginTop: '15px'}}>
                            <strong>Rejection Reason:</strong> {withdrawal.rejectionReason}
                        </div>
                    )}
                </div>
            )}

            <div style={{marginTop: '20px', fontSize: '12px', color: '#999'}}>
                <p>Total withdrawals: {withdrawals.length}</p>
                <p>
                    Total amount: {formatAmount(
                        withdrawals.reduce((sum, w) => sum + parseFloat(w.withdrawalAmount), 0)
                    )}
                </p>
            </div>
        </div>
    );
}

export default WithdrawalHistory;
