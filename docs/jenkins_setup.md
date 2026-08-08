# CI/CD with Jenkins — Setup Guide

## Option A — Jenkins via Docker (Recommended, Zero Install)

### Prerequisites
- Docker Desktop installed and running
- Git installed

### Step 1: Start Jenkins in Docker

```bash
docker run -d \
  --name jenkins \
  -p 8080:8080 \
  -p 50000:50000 \
  -v jenkins_home:/var/jenkins_home \
  -v /var/run/docker.sock:/var/run/docker.sock \
  jenkins/jenkins:lts
```

### Step 2: Unlock Jenkins
1. Open http://localhost:8080 in your browser
2. Run `docker exec jenkins cat /var/jenkins_home/secrets/initialAdminPassword`
3. Paste the password, install recommended plugins

### Step 3: Install Required Plugins
Go to **Manage Jenkins → Plugins → Available**:
- ✅ **HTML Publisher** — for Extent Reports
- ✅ **TestNG Results** — for TestNG XML reports  
- ✅ **Pipeline** (usually pre-installed)
- ✅ **Git** (usually pre-installed)

### Step 4: Configure JDK & Maven
Go to **Manage Jenkins → Global Tool Configuration**:
- **JDK**: Add JDK 17, name it `JDK-17`
- **Maven**: Add Maven 3.9, name it `Maven-3.9`

---

## Option B — Local Jenkins (Windows)

### Using the Jenkins WAR
```powershell
# Download Jenkins WAR
Invoke-WebRequest -Uri "https://get.jenkins.io/war-stable/latest/jenkins.war" `
  -OutFile "jenkins.war"

# Run it
java -jar jenkins.war --httpPort=8080
```

Open http://localhost:8080 and follow the setup wizard.

---

## Creating the Pipeline Job

1. Click **New Item** → name it `saucedemo-automation` → select **Pipeline**
2. In **Pipeline** section, set **Definition** to `Pipeline script from SCM`
3. **SCM**: Git
4. **Repository URL**: `https://github.com/YOUR_USERNAME/saucedemo-automation.git`
5. **Branch**: `*/main`
6. **Script Path**: `Jenkinsfile`
7. Click **Save**

---

## Running the Pipeline

- Click **Build with Parameters**
- Choose: `Browser → chrome`, `Headless → true`
- Click **Build**

### After the build:
- **Test Results**: Click the build number → **Test Results** (TestNG plugin)
- **Extent Report**: Click **Extent Test Report** in the sidebar
- **Screenshots**: Click **Artifacts** → browse `test-output/screenshots/`

---

## Jenkinsfile Summary

```
Checkout → Compile → Run Tests → Publish Reports
```

| Parameter | Default | Description |
|---|---|---|
| `BROWSER` | `chrome` | `chrome` or `firefox` |
| `HEADLESS` | `true` | Set `false` to see the browser |
| `SUITE_FILE` | `testng.xml` | Which TestNG XML to run |

### Override via Maven CLI (no Jenkins required):
```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```
