# Optional Spring Boot lab — serve the same endpoint over HTTP and HTTPS

An independent minimal Spring Boot 3.4.x/JDK 21 example using synthetic in-memory tickets. Same build generation as Day 1 for consistency; not a production deployment or a second full database application. It binds to loopback only. Maven 3.9+ and a full JDK are needed.

## 1. Plain HTTP
From this lab folder:
```sh
mvn test
mvn spring-boot:run
```
From a second terminal:
```sh
curl -i http://127.0.0.1:8080/tickets/101
curl -i http://127.0.0.1:8080/tickets/999
```
Use curl.exe on Windows. Expected status 200 and 404 respectively. Stop the server before changing profiles.

## 2. Generate a short-lived local certificate (optional)
From this directory in PowerShell:
```powershell
New-Item -ItemType Directory -Force local | Out-Null
keytool -genkeypair -alias day2 -keyalg RSA -keysize 2048 -storetype PKCS12 -keystore local/day2.p12 -validity 30 -dname "CN=localhost" -ext "SAN=dns:localhost,ip:127.0.0.1"
keytool -exportcert -alias day2 -keystore local/day2.p12 -rfc -file local/day2.crt
keytool -printcert -file local/day2.crt
keytool -importcert -alias day2 -file local/day2.crt -keystore local/day2-trust.p12 -storetype PKCS12
```
Set the keystore and truststore passwords interactively. Review the certificate fingerprint before importing your own certificate; use a dedicated truststore for this lab only. Never import a stranger's certificate. On Bash use mkdir -p local instead of New-Item.

The private key stays in day2.p12 and must not be committed; day2.crt is its public certificate. SAN allows localhost and 127.0.0.1 to match. Do not change global browser or Java trust settings for the lab.

## 3. Start the TLS profile
Set DAY2_KEYSTORE_PASSWORD in your terminal to the keystore password before running (do not save it in Git). In PowerShell enter it without displaying the secret:
```powershell
$env:DAY2_KEYSTORE_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Keystore password" -AsSecureString)).Password
mvn spring-boot:run "-Dspring-boot.run.profiles=tls"
```
In Bash: read -rs DAY2_KEYSTORE_PASSWORD; export DAY2_KEYSTORE_PASSWORD; then mvn spring-boot:run -Dspring-boot.run.profiles=tls.

The profile changes the sole connector to HTTPS on 8443 and enables HTTP/2 negotiation. It does not also enable HTTP on 8080.

## 4. Compare untrusted and explicitly trusted clients
From a second terminal, still in the lab folder:
```powershell
java ../java-http-client/HttpInspector.java https://localhost:8443/tickets/101
```
This should fail trust validation unless the certificate was already trusted. Then use the scoped truststore:
```powershell
$trustPassword = [System.Net.NetworkCredential]::new("", (Read-Host "Lab truststore password" -AsSecureString)).Password
java "-Djavax.net.ssl.trustStore=local/day2-trust.p12" "-Djavax.net.ssl.trustStoreType=PKCS12" "-Djavax.net.ssl.trustStorePassword=$trustPassword" ../java-http-client/HttpInspector.java https://localhost:8443/tickets/101
Remove-Variable trustPassword
```
The truststore password is visible to local process inspection while Java runs; use only a throwaway lab password. Do not use -k or disable hostname or certificate checks. For curl with support for custom CA files, curl --cacert local/day2.crt https://localhost:8443/tickets/101 is another option.

Expected: HTTP 200; the client prints the negotiated HTTP and TLS versions and cipher. HTTP/2 and TLS 1.3 may be negotiated but are not promised. For a 404, request /tickets/999. Tests use the plain HTTP profile and a random port, so they do not require a local certificate.

```mermaid
flowchart LR
 C[Java HttpClient] -->|TCP then TLS| T[Tomcat:8443]
 T -->|Decrypted HTTP| A[TicketController]
 A --> M[In-memory tickets]
 M --> A
 A --> T
 T -->|Encrypted HTTP response| C
```

## Cleanup
Stop the server, clear DAY2_KEYSTORE_PASSWORD from your shell, and remove the local folder only if you no longer need these throwaway certificates. The folder and common key formats are ignored by Git.

## Verification
Reference source and HTTP integration tests are provided. The authoring environment does not have Maven, so the Spring Boot application and its tests have not been executed here. Run mvn test on a full JDK/Maven installation. The original five core activities were learner-confirmed; this HTTPS server extension is optional, not recorded as learner-completed.
