# JMeter Performance Test — Guide & Metrics Explanation

## Test Plan Configuration

| Setting | Value | Rationale |
|---|---|---|
| Virtual Users (Threads) | 50 | Simulates peak concurrent load |
| Ramp-Up Period | 60 seconds | Gradually adds ~1 user/second to avoid spike |
| Loop Count | 3 | Each VU repeats the flow 3 times |
| Total Requests | 50 VUs × 3 requests × 3 loops = **450 requests** |
| Think Time | 1–4 seconds (Gaussian random) | Realistic user pauses between actions |

## Requests in the Flow

| # | Request | Description |
|---|---|---|
| 01 | GET `/` | Load the login page |
| 02 | POST `/` | Submit login credentials |
| 03 | GET `/inventory.html` | Load the products page |

---

## How to Run

### 1. Download JMeter
https://jmeter.apache.org/download_jmeter.cgi  
Extract to a folder, e.g., `C:\jmeter\`

### 2. Run in GUI Mode (for debugging)
```bash
C:\jmeter\bin\jmeter.bat
```
File → Open → select `SauceDemo_Performance.jmx`
Press the green ▶ button.

### 3. Run in CLI Mode (recommended for actual testing)
```bash
C:\jmeter\bin\jmeter -n \
  -t docs/performance/SauceDemo_Performance.jmx \
  -l test-output/jmeter_results.jtl \
  -e -o test-output/jmeter_html_report/
```

| Flag | Meaning |
|---|---|
| `-n` | Non-GUI (CLI) mode |
| `-t` | Test plan file |
| `-l` | Results log file (.jtl) |
| `-e` | Generate HTML dashboard report |
| `-o` | Output folder for HTML report |

After the run, open `test-output/jmeter_html_report/index.html` in a browser.

---

## Key Metrics Explained

### 1. Average Response Time
- **What it is:** Mean time from sending a request to receiving the full response
- **Target:** < 2,000 ms (2 seconds) — typical web UX threshold
- **SauceDemo baseline:** ~300–800 ms (static demo site)
- **Found in:** Summary Report → Avg column

### 2. Throughput
- **What it is:** Number of requests **per second** the server handled
- **Higher = better** (server can handle more concurrent load)
- **Formula:** Total Requests ÷ Total Duration (seconds)
- **Found in:** Summary Report → Throughput column

### 3. Error Rate
- **What it is:** Percentage of requests that received an error response (4xx, 5xx, or assertion failure)
- **Target:** < 1% (zero errors is ideal for a demo login flow)
- **Formula:** (Failed Requests ÷ Total Requests) × 100
- **Found in:** Summary Report → Error% column

### 4. 90th Percentile (P90)
- **What it is:** 90% of requests completed within this time
- **Why it matters:** More meaningful than average — outliers don't skew it
- **Target:** < 3,000 ms
- **Found in:** Aggregate Report → 90% Line column

### 5. Latency
- **What it is:** Time from request sent to first byte of response received
- **Helps isolate:** Network latency vs server processing time

---

## Interpreting Results

| Metric | Good | Acceptable | Investigate |
|---|---|---|---|
| Avg Response Time | < 1s | 1–3s | > 3s |
| Error Rate | 0% | < 1% | > 1% |
| Throughput | > 10 req/s | 5–10 req/s | < 5 req/s |
| P90 | < 2s | 2–4s | > 4s |

---

## Expected Findings for SauceDemo

SauceDemo is a **static React app** served via a CDN. Under 50 VUs:
- Response times will likely be **< 500ms** (no real database)
- Error rate should be **0%**
- Throughput will be **high** (> 30 req/s)

This makes it an excellent baseline demo — in a real-world interview, you would explain these numbers and contrast them with what you'd expect from a production system with a live database.
