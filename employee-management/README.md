# How to execute?
# Run these two commands from the powershell terminal
.\mvnw.cmd clean package

# If successful

.\mvnw.cmd spring-boot:run

# How to generate JWT_SECRET ?

# Step 1: Generate the secret
open PowerShell in VS Code and execute:
python -c "import secrets,base64; print(base64.b64encode(secrets.token_bytes(32)).decode())"

# Step 2: Set the environment variable
In the same PowerShell terminal, execute:
$env:JWT_SECRET="PASTE_YOUR_GENERATED_SECRET_HERE"

This makes the secret available to Spring Boot when you run the application from that terminal.

# Step 3: Reference it in application.properties
jwt.secret=${JWT_SECRET}
jwt.expiration=3600000

Spring Boot resolves ${JWT_SECRET} using the environment variable.

## Jwt authorization and Security filter

