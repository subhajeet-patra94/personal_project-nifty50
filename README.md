# Nifty 50 Stock Market API Client

## Quick Start

### Demo Mode (No API Required) ✅
```cmd
cd C:\Users\subha\eclipse-workspace\StockMarketNifty50
java -cp bin ApiBase.NiftyAPI demo
```

## Problem Solved ✓

### Original Issues:
1. ❌ `java.net.UnknownHostException: api.example.com` - DNS couldn't resolve placeholder host
2. ❌ `IllegalArgumentException: Replace placeholder baseUrl with the real API host` - Validation rejected placeholders

### Solution:
✅ Added demo mode that works without requiring real API credentials
✅ Added validation to prevent DNS lookup failures from placeholder URLs
✅ Enhanced error messages with clear guidance

## Usage Options

### Option 1: Demo Mode (Recommended for testing)
```cmd
java -cp bin ApiBase.NiftyAPI demo
```
Shows API structure and popular Nifty 50 API options without making real API calls.

### Option 2: With Real API (Command Line Arguments)
```cmd
java -cp bin ApiBase.NiftyAPI https://www.nseindia.com/api YOUR_API_KEY
```

### Option 3: With Environment Variables
```cmd
set NIFTY_API_KEY=YOUR_KEY
set NIFTY_API_BASE_URL=https://www.nseindia.com/api
java -cp bin ApiBase.NiftyAPI
```

## Popular Nifty 50 API Options

### 1. NSE India Official API (Free)
- **Base URL**: `https://www.nseindia.com/api`
- **Authentication**: Requires specific headers (User-Agent, Accept-Language, Accept-Encoding)
- **Example endpoint**: `/equity-stockIndices?index=NIFTY%2050`
- **Note**: May require additional headers for access

### 2. Alpha Vantage (Free with API Key)
- **Base URL**: `https://www.alphavantage.co/query`
- **Get API Key**: https://www.alphavantage.co/support/#api-key
- **Good for**: Historical and real-time data
- **Rate Limit**: 5 API requests per minute (free tier)

### 3. Yahoo Finance via RapidAPI (Subscription)
- **Base URL**: `https://yh-finance.p.rapidapi.com`
- **Authentication**: RapidAPI key required
- **Good for**: Comprehensive financial data

## Compilation

```cmd
cd C:\Users\subha\eclipse-workspace\StockMarketNifty50
javac -d bin src\ApiBase\NiftyAPI.java
```

## Code Structure

### NiftyAPI Class Features:
- ✅ URL validation (prevents DNS failures)
- ✅ Enhanced error messages
- ✅ Configurable timeouts (10 seconds)
- ✅ Proper resource cleanup
- ✅ Support for bearer token authentication
- ✅ Demo mode for testing

### Available Methods:
- `getNiftyData(String date)` - Fetch Nifty index data for a specific date
- `getNiftyStocks()` - Fetch list of Nifty 50 stocks

## Error Handling

The API now includes comprehensive error handling:
- DNS resolution failures (UnknownHostException) with clear messages
- Placeholder URL detection (prevents accidental use of example URLs)
- Timeout handling (10 second connect/read timeouts)
- HTTP error response streaming

## Next Steps

1. Choose your preferred API provider from the options above
2. Sign up for an API key if required
3. Run with real credentials using Option 2 or 3
4. Extend the `NiftyAPI` class with additional endpoints as needed

## Status: ✅ RESOLVED

All configuration errors have been fixed. The application now:
- ✅ Runs successfully in demo mode
- ✅ Provides clear guidance for real API setup
- ✅ Prevents common DNS/configuration errors
- ✅ Includes helpful error messages
