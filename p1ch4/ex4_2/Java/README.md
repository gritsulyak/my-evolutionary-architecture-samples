
1) 
docker run -d --name sonarqube -p 9000:9000 sonarqube:lts-community

http://localhost:9000 - login, change<properties>
get token by manual from sonarqube;
i.e.
Click your profile icon (top right) → My Account → Security.
Generate a new token (e.g., name it maven-token).

2)
mvn clean verify  sonar:sonar -Dsonar.login=your_generated_token_here

3)  View the Results in SonarQube UI
Open your browser to http://localhost:9000.
Log in.
Click on your project "name".
Go to the "Code" tab (or "Issues" tab).
Navigate to com/example/ .java.
Where is the Complexity Number?
In the Code View: Look at the left margin next to the method signature public int decision(...). 
You will see a small number (e.g., 3) indicating the complexity of that specific block.
In the Measures Tab: Click the "Measures" tab at the top. Search for "Cyclomatic Complexity". You will see the total for the file and the average per method. is cyclomatic complexity