import React, { useState, useEffect } from 'react';
import { portfolioService, withdrawalService } from '../services/apiService';

/**
 * Withdrawal Form Component
 * Allows investors to submit withdrawal requests
 * Advanced Features:
 * - Input validation (required fields, amount > 0, amount <= 90%)
 * - Business rule validation on frontend
 * - Real API integration
 * - Error handling with meaningful messages
 */
function WithdrawalForm({ selectedInvestor, onWithdrawalCreated }) {
    const [investments, setInvestments] = useState([]);
    const [formData, setFormData] = useState({
        investorId: selectedInvestor?.id || '',
        investmentId: '',
        withdrawalAmount: '',
        withdrawalType: 'PARTIAL'
    });
    const [errors, setErrors] = useState({});
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState(null);
    const [selectedInvestment, setSelectedInvestment] = useState(null);

    // Update form when investor changes
    useEffect(() => {
        if (selectedInvestor) {
            setFormData(prev => ({
                ...prev,
                investorId: selectedInvestor.id
            }));
            loadInvestments();
        }
    }, [selectedInvestor]);

    const loadInvestments = async () => {
        try {
            const response = await portfolioService.getAllInvestments();
            setInvestments(response.data);
        } catch (err) {
            setMessage({
                type: 'error',
                text: 'Failed to load investments: ' + (err.response?.data?.details || err.message)
            });
        }
    };

    const validateForm = () => {
        const newErrors = {};

        if (!formData.investorId) newErrors.investorId = 'Please select an investor first';
        if (!formData.investmentId) newErrors.investmentId = 'Investment product is required';
        if (!formData.withdrawalAmount) newErrors.withdrawalAmount = 'Withdrawal amount is required';
        
        if (formData.withdrawalAmount) {
            const amount = parseFloat(formData.withdrawalAmount);
            
            if (isNaN(amount) || amount <= 0) {
                newErrors.withdrawalAmount = 'Withdrawal amount must be greater than 0';
            }

            // Frontend validation: Check 90% limit
            if (selectedInvestment && amount > selectedInvestment.maximumWithdrawalAmount) {
                newErrors.withdrawalAmount = `Withdrawal cannot exceed 90% of balance (R${parseFloat(selectedInvestment.maximumWithdrawalAmount).toFixed(2)})`;
            }

            // Frontend validation: Check balance
            if (selectedInvestment && amount > selectedInvestment.currentBalance) {
                newErrors.withdrawalAmount = `Withdrawal cannot exceed available balance (R${parseFloat(selectedInvestment.currentBalance).toFixed(2)})`;
            }
        }

        if (!formData.withdrawalType) newErrors.withdrawalType = 'Withdrawal type is required';

        // Age validation for retirement
        if (formData.withdrawalType === 'RETIREMENT' && selectedInvestor && selectedInvestor.age <= 65) {
            newErrors.withdrawalType = `Retirement withdrawals only allowed for age > 65. Your age: ${selectedInvestor.age}`;
        }

        setErrors(newErrors);
        return Object.keys(newErrors).length === 0;
    };

    const handleInputChange = (e) => {
        const { name, value } = e.target;
        setFormData(prev => ({
            ...prev,
            [name]: value
        }));

        // Update selected investment when investment changes
        if (name === 'investmentId') {
            const investment = investments.find(inv => inv.id === parseInt(value));
            setSelectedInvestment(investment);
        }

        // Clear errors for this field
        setErrors(prev => ({
            ...prev,
            [name]: ''
        }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setMessage(null);

        if (!validateForm()) {
            return;
        }

        setLoading(true);
        try {
            const withdrawalRequest = {
                investorId: parseInt(formData.investorId),
                investmentId: parseInt(formData.investmentId),
                withdrawalAmount: parseFloat(formData.withdrawalAmount),
                withdrawalType: formData.withdrawalType,
                status: 'PENDING'
            };

            const response = await withdrawalService.createWithdrawal(withdrawalRequest);
            
            setMessage({
                type: 'success',
                text: `Withdrawal request submitted successfully! ID: ${response.data.id}`
            });

            // Reset form
            setFormData({
                investorId: selectedInvestor?.id || '',
                investmentId: '',
                withdrawalAmount: '',
                withdrawalType: 'PARTIAL'
            });
            setSelectedInvestment(null);

            // Notify parent component
            if (onWithdrawalCreated) {
                onWithdrawalCreated(response.data);
            }
        } catch (err) {
            setMessage({
                type: 'error',
                text: err.response?.data?.details || err.message || 'Failed to submit withdrawal request'
            });
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="card">
            <h2>💰 Withdrawal Form</h2>

            {message && (
                <div className={`alert ${message.type}`}>
                    {message.text}
                </div>
            )}

            <form onSubmit={handleSubmit}>
                <div className="form-group">
                    <label htmlFor="investorId">Investor *</label>
                    <input
                        type="text"
                        id="investorId"
                        value={selectedInvestor ? 
                            `${selectedInvestor.firstName} ${selectedInvestor.lastName}` : 
                            'Please select an investor from the dashboard'}
                        disabled
                        style={{background: '#f5f5f5', cursor: 'not-allowed'}}
                    />
                    {errors.investorId && <div className="validation-error">{errors.investorId}</div>}
                </div>

                <div className="form-group">
                    <label htmlFor="investmentId">Investment Product *</label>
                    <select
                        id="investmentId"
                        name="investmentId"
                        value={formData.investmentId}
                        onChange={handleInputChange}
                    >
                        <option value="">-- Select an investment --</option>
                        {investments.map(inv => (
                            <option key={inv.id} value={inv.id}>
                                {inv.productName} (Balance: R{parseFloat(inv.currentBalance).toFixed(2)})
                            </option>
                        ))}
                    </select>
                    {errors.investmentId && <div className="validation-error">{errors.investmentId}</div>}
                </div>

                {selectedInvestment && (
                    <div className="alert info">
                        <strong>Investment Details:</strong>
                        <br />Current Balance: R{parseFloat(selectedInvestment.currentBalance).toFixed(2)}
                        <br />Maximum Withdrawal (90%): R{parseFloat(selectedInvestment.maximumWithdrawalAmount).toFixed(2)}
                        <br />Type: {selectedInvestment.investmentType}
                    </div>
                )}

                <div className="form-group">
                    <label htmlFor="withdrawalAmount">Withdrawal Amount (R) *</label>
                    <input
                        type="number"
                        id="withdrawalAmount"
                        name="withdrawalAmount"
                        value={formData.withdrawalAmount}
                        onChange={handleInputChange}
                        placeholder="0.00"
                        step="0.01"
                        min="0.01"
                    />
                    {errors.withdrawalAmount && <div className="validation-error">{errors.withdrawalAmount}</div>}
                    {selectedInvestment && formData.withdrawalAmount && (
                        <div className="hint">
                            {parseFloat(formData.withdrawalAmount) <= selectedInvestment.maximumWithdrawalAmount 
                                ? '✓ Amount is within limits' 
                                : '✗ Amount exceeds limits'}
                        </div>
                    )}
                </div>

                <div className="form-group">
                    <label htmlFor="withdrawalType">Withdrawal Type *</label>
                    <select
                        id="withdrawalType"
                        name="withdrawalType"
                        value={formData.withdrawalType}
                        onChange={handleInputChange}
                    >
                        <option value="PARTIAL">Partial Withdrawal</option>
                        <option value="FULL">Full Withdrawal</option>
                        <option value="RETIREMENT">Retirement Withdrawal (Age > 65)</option>
                    </select>
                    {errors.withdrawalType && <div className="validation-error">{errors.withdrawalType}</div>}
                    {formData.withdrawalType === 'RETIREMENT' && selectedInvestor && (
                        <div className={`hint ${selectedInvestor.age > 65 ? 'success' : 'warning'}`}>
                            {selectedInvestor.age > 65 
                                ? `✓ Your age (${selectedInvestor.age}) qualifies for retirement withdrawal` 
                                : `✗ You must be 65+ for retirement withdrawals (Current age: ${selectedInvestor.age})`}
                        </div>
                    )}
                </div>

                <button 
                    type="submit" 
                    disabled={loading || !selectedInvestor}
                >
                    {loading ? 'Submitting...' : '📤 Submit Withdrawal Request'}
                </button>
            </form>

            <div className="hint" style={{marginTop: '15px', textAlign: 'center'}}>
                <strong>Business Rules:</strong><br />
                ✓ Age must be &gt; 65 for retirement withdrawals<br />
                ✓ Cannot withdraw more than balance<br />
                ✓ Cannot withdraw more than 90% of balance
            </div>
        </div>
    );
}

export default WithdrawalForm;
