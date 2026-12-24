# EAD Lab 12: Spring Boot microservices

## Architecture
Postman -> API Gateway (8080) -> service found through Eureka (8761) -> MySQL
AI: Gateway -> ai-qa-service (8084) -> MySQL query -> Ollama -> answer
Config: Git config repo -> Config Server (8888) -> all services

Services: customer (8081), order (8082), product (8083), AI Q&A (8084).

## Setup (Windows, no Docker)
1. Install JDK 17+, Git, MySQL 8 (with Workbench), Ollama. Run `check-env.cmd`.
2. `ollama pull qwen2.5:3b`
3. In `db/init.sql` replace CHANGE_ME (don't commit that change), then run it in Workbench as root.
4. Set an encryption key, then open a NEW terminal: `setx ENCRYPT_KEY "a-long-random-text-of-your-own"`
5. Build: `mvnw.cmd clean package`
6. Start only Config Server: `java -jar config-server\target\config-server.jar`
   (it needs your config repo pushed to GitHub).
7. In PowerShell, encrypt your database password:
   `Invoke-RestMethod -Method Post -Uri http://localhost:8888/encrypt -ContentType text/plain -Body 'YOUR_PASSWORD'`
8. In the config repo's `application.yml`, replace REPLACE_WITH_ENCRYPTED_PASSWORD with the result
   (keep `{cipher}` and the quotes). Commit and push.
9. Stop Config Server, then run `start-all.cmd`.

## Check
- http://localhost:8888/order-service/default shows the config
  (it shows the password decrypted, so keep this server local and off screen shares)
- http://localhost:8761 lists the services
- Import `postman_collection.json` into Postman
- Expected: customer 101 has 2 orders (3 items); customer 102 ordered Samsung 29.
  The model's wording varies; compare it with the `facts` field.
images
<img width="960" height="540" alt="image" src="https://github.com/user-attachments/assets/9e41a351-026a-44a1-9e9f-7188d8e37d58" />
and postman test <img width="960" height="504" alt="image" src="https://github.com/user-attachments/assets/8f1d6954-8fb4-4018-811b-473ffb43a14b" />


## Stop
Close the service windows.
