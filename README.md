Congratulations! You have just developed a web application using Spring Boot and Spring AI 

[![Open in GitHub Codespaces](https://github.com/codespaces/badge.svg)](https://github.com/codespaces/new?hide_repo_select=true&ref=main&repo=1152851304&machine=standardLinux32gb&devcontainer_path=.devcontainer%2Fdevcontainer.json&location=SouthEastAsia)


Note: Although it is possible to package this service as a traditional web application archive or WAR file 
for deployment to an external application server, the simpler approach demonstrated below creates a 
standalone application. You package everything in a single, executable JAR file, driven by 
a good old Java main() method. We use Spring’s support for embedding the Tomcat servlet container 
as the HTTP runtime, instead of deploying to an external instance.

A quick test can be performed using the link below to check if this Spring Boot application is UP: 
 * http://localhost:8080/health
 * http://localhost:8080/api/chatbot/chat (requires API key setup - see AI Chatbot section below)
   

Various Actuator RESTful end points which are added to this application are: 
 * http://localhost:8080/actuator/health
 * http://localhost:8080/actuator/info 
 * http://localhost:8080/actuator/mappings 
 * http://localhost:8080/actuator/env
 * http://localhost:8080/actuator/metrics 
 
To shut down the application, make a POST request to /actuator/shutdown, as shown in the following curl-based example:
$ curl 'http://localhost:8080/actuator/shutdown' -i -X POST or using Postman. You would get a JSON response:

{
    "message": "Shutting down, bye..."
}

For more on Actuator end points documentation, check here: https://docs.spring.io/spring-boot/docs/2.7.6/actuator-api/html/#shutdown
For Spring Boot Documentation, refer here: https://docs.spring.io/spring-boot/docs/2.7.6/reference/htmlsingle/

### Want to run it?
This Spring Boot application can also be launched from command-line by the developer using the command: ```mvn spring-boot:run ```

## AI Chatbot Endpoint

This application includes an AI-powered chatbot endpoint that uses Google's Gemini API to provide intelligent responses to customer queries.

### Prerequisites

Before using the chatbot endpoint, you need to obtain a Google Gemini API key:

1. Visit [Google AI Studio](https://makersuite.google.com/app/apikey)
2. Sign in with your Google account
3. Click "Create API Key" to generate a new key
4. Copy the generated API key (it will look like: `AIzaSy...`)

### Setting up the Environment Variable

The application reads the Gemini API key from the `GEMINI_API_KEY` environment variable. You must set this variable before starting the application.

#### Windows (PowerShell)
```powershell
# Set for current session only
$env:GEMINI_API_KEY="your-api-key-here"

# Then start the application
mvn spring-boot:run

# Or set permanently (user level)
[System.Environment]::SetEnvironmentVariable('GEMINI_API_KEY', 'your-api-key-here', 'User')
```

#### Windows (Command Prompt)
```cmd
set GEMINI_API_KEY=your-api-key-here
mvn spring-boot:run
```

#### Linux/Mac (Bash)
```bash
# Set for current session
export GEMINI_API_KEY="your-api-key-here"
mvn spring-boot:run

# Or add to ~/.bashrc or ~/.zshrc for permanent setup
echo 'export GEMINI_API_KEY="your-api-key-here"' >> ~/.bashrc
source ~/.bashrc
```

### Using the Chatbot Endpoint

Once the application is running with the API key configured, you can interact with the chatbot using the following endpoint:

**Endpoint:** `POST /api/chatbot/chat`

**Request Body:**
```json
{
  "query": "Your question here"
}
```

**Response:**
```json
{
  "response": "AI-generated answer to your question"
}
```

### Example Requests

#### Using PowerShell (Windows)
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/chatbot/chat" `
  -Method POST `
  -ContentType "application/json" `
  -Body '{"query": "How do I reset my password?"}'
```

#### Using curl (Linux/Mac/Windows Git Bash)
```bash
curl -X POST "http://localhost:8080/api/chatbot/chat" \
  -H "Content-Type: application/json" \
  -d '{"query": "How do I reset my password?"}'
```

#### Using Postman
1. Set method to `POST`
2. Enter URL: `http://localhost:8080/api/chatbot/chat`
3. Go to Headers tab and add: `Content-Type: application/json`
4. Go to Body tab, select "raw" and "JSON", then enter:
   ```json
   {
     "query": "How do I track my order?"
   }
   ```
5. Click Send

### Sample Queries to Try

* "How do I reset my password?"
* "What are your business hours?"
* "How can I track my order?"
* "What is your return policy?"
* "How do I contact customer support?"

### Troubleshooting

**Error: "The Gemini API key is not configured"**
- Make sure you've set the `GEMINI_API_KEY` environment variable correctly
- Restart the application after setting the environment variable
- Verify the environment variable is set: `echo $env:GEMINI_API_KEY` (PowerShell) or `echo $GEMINI_API_KEY` (Linux/Mac)

**Error: 401 or 403 from Gemini API**
- Check that your API key is valid and hasn't expired
- Ensure there are no extra spaces or quotes in the API key value
- Verify your Google Cloud project has the Gemini API enabled

**Error: SSL/Certificate errors**
- The application is configured to handle SSL certificates
- If issues persist, check your corporate proxy or firewall settings

### Guides
The following guides illustrate how to use some features concretely:

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.4.5/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/3.4.5/maven-plugin/build-image.html)
* [Spring Web](https://docs.spring.io/spring-boot/3.4.5/reference/web/servlet.html)
* [Spring Boot DevTools](https://docs.spring.io/spring-boot/3.4.5/reference/using/devtools.html)