# Quick Start Guide - Enviro365 Investment Withdrawal System

## ⚡ 5-Minute Setup

### Step 1: Start Backend (Terminal 1)
```bash
cd backend
mvn spring-boot:run
```
✅ Backend runs on `http://localhost:8080`

### Step 2: Start Frontend (Terminal 2)
```bash
cd frontend
npm install
npm run dev
```
✅ Frontend runs on `http://localhost:3000`

### Step 3: Open Browser
Navigate to `http://localhost:3000` and start using the application!

---

## 🎯 What You Can Do

1. **View Portfolio Dashboard**
   - Select an investor (John Smith, Jane Doe, Robert Johnson available)
   - View their investment portfolio details

2. **Submit Withdrawal Request**
   - Choose an investment
   - Enter withdrawal amount
   - Submit request
   - See real-time validation errors if rules are violated

3. **View Withdrawal History**
   - See all withdrawal requests
   - Filter by investor
   - Download CSV reports

---

## 🧪 Test Business Rules

### Rule 1: Age > 65 for Retirement
- Select **John Smith** (Age 68) ✅ Eligible
- Select **Retirement Withdrawal** type
- Should succeed

- Select **Jane Doe** (Age 33) ❌ Not Eligible
- Select **Retirement Withdrawal** type
- Should fail with: "Retirement withdrawals are only allowed for investors above 65 years"

### Rule 2: Cannot Exceed Balance
- Choose investment with R100,000 balance
- Try to withdraw R150,000
- Should fail: "Withdrawal amount exceeds available balance"

### Rule 3: Cannot Exceed 90%
- Choose investment with R100,000 balance (90% = R90,000)
- Try to withdraw R95,000
- Should fail: "Withdrawal amount exceeds the maximum allowed (90% of balance)"
- Try to withdraw R90,000
- Should succeed ✅

---

## 📊 Sample Data

**Investors Ready to Test:**
1. John Smith - john.smith@email.com - Age 68 ✅
2. Jane Doe - jane.doe@email.com - Age 33 ❌
3. Robert Johnson - robert.johnson@email.com - Age 63 ❌

**Investments:**
1. Fixed Deposit - R100,000 balance
2. Mutual Fund - R250,000 balance
3. Share Portfolio - R75,000 balance

---

## 🔗 API Endpoints

Test with Postman or cURL:

### Create Withdrawal
```bash
curl -X POST http://localhost:8080/api/withdrawals \
  -H "Content-Type: application/json" \
  -d '{
    "investorId": 1,
    "investmentId": 1,
    "withdrawalAmount": 50000,
    "withdrawalType": "PARTIAL",
    "status": "PENDING"
  }'
```

### Get All Investors
```bash
curl http://localhost:8080/api/investors
```

### Get Withdrawals
```bash
curl http://localhost:8080/api/withdrawals
```

### Export CSV
```bash
curl http://localhost:8080/api/withdrawals/export/csv -o withdrawals.csv
```

---

## 🛠️ Troubleshooting

**Port 8080 already in use?**
- Change `server.port=8080` to another port in `backend/src/main/resources/application.properties`

**Backend not responding?**
- Ensure Maven build succeeded: `mvn clean install`
- Check Java version: `java -version` (need Java 17+)

**Frontend not connecting to backend?**
- Check both servers are running
- Verify CORS is enabled in controllers (it is)
- Check browser console for errors

---

## 📝 Key Features Implemented

✅ **Backend (Spring Boot)**
- Portfolio management API
- Withdrawal management with business rules
- Global exception handling
- DTO layer with mappers
- Input validation
- CSV export
- Unit tests

✅ **Frontend (React)**
- Portfolio dashboard
- Withdrawal form with validation
- Withdrawal history table
- CSV download
- Real API integration
- Responsive design

✅ **Business Rules**
- Age > 65 for retirement withdrawals
- Cannot exceed balance
- Cannot exceed 90% of balance
- Meaningful error messages

---

## 📚 Full Documentation

See `README.md` for:
- Complete architecture details
- API documentation
- Testing instructions
- Deployment guide
- AI usage disclosure

---

**Ready to test? Open http://localhost:3000 in your browser! 🚀**
