## MakanGoWhere - Makes making up your mind simpler!

![App Screenshot](screenshot.png)

### Tools Used
#### Frontend
- ReactJS
- Ant Design

### Backend
- Spring Boot
- Spring Security
- JWT
- JUnit (Testing)
- h2database (Testing Database)
- Maven Surefire (Coverage Report)
- Swagger UI (API Documentation)

### Database
- MySQL

### Features
- Create Poll
- Shareable Vote Link
- `Voters` Can Suggest Choices
- `Creator` Can End Vote
- Randomly Choose Choice When Vote Ended
- Winning vote highlighed in `Blue` (Based on highest votes and random if more than 1 choice is draw)

#### Additional
- `Voters & Creator` can vote on choices
- Basic Authentication
- Basic Profile

## Steps to Setup the Spring Boot Back end app (makangowhere-server)

1. **Clone the application**

	```bash
	git clone https://github.com/thefiend/makangowhere.git
	cd makangowhere-server
	```

2. **Create MySQL database**

	```bash
	create database makangowhere
	```

3. **Change MySQL username and password as per your MySQL installation**

	+ open `src/main/resources/application.properties` file.

	+ change `spring.datasource.username` and `spring.datasource.password` properties as per your mysql username and password

4. **Run the app**

	You can run the spring boot app by typing the following command -

	```bash
	mvn spring-boot:run
	```

	The server will start on port 8080.

5. **Default Roles**

	The spring boot app uses role based authorization powered by spring security. The following sql queries have been added in `src/main/resources/data.sql` file to add the default roles. Spring boot will automatically execute this script on startup -

	```sql
	INSERT IGNORE INTO roles(name) VALUES('ROLE_USER');
	INSERT IGNORE INTO roles(name) VALUES('ROLE_ADMIN');
	```

	Any new user who signs up to the app is assigned the `ROLE_USER` by default.

6. **Swagger UI - API Documentation**

	Access Swagger UI with the folllowing URL
	```bash
	http://localhost:8080/swagger-ui.html/
	```

### Testing

Run JUnit Tests

```bash
mvn test
```

## Steps to Setup the React Front end app (makangowhere-client)

First go to the `makangowhere-client` folder -

```bash
cd makangowhere-client
```

Then type the following command to install the dependencies and start the application -

```bash
npm install && npm start
```

The front-end server will start on port `3000`.

### Testing

Run Tests

```bash
npm run test
```

## Resolve Issues

### 1. Error: EMFILE: too many open files, watch at FSWatcher

1. Update brew
`brew update`

2. Install watchman
`brew install watchman`
