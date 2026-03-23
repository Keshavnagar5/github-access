# GitHub Access Report Service

## 📌 Overview

This project is a Spring Boot application that connects to GitHub and generates a report showing which users have access to which repositories in an organization.

It fetches repository data and contributor information from GitHub and aggregates it into a structured JSON response.

---

## 🚀 Features

* Fetch all repositories of a GitHub organization
* Fetch contributors for each repository
* Aggregate user-to-repository access mapping
* Expose REST API endpoint
* Handle errors gracefully

---

## 🛠 Tech Stack

* Java
* Spring Boot
* WebClient (Spring WebFlux)
* Maven

---

## 🔑 Authentication

This application uses a GitHub Personal Access Token (PAT).

⚠️ Do NOT hardcode your token in the code.

Set it in `application.properties`:

```
github.token=YOUR_TOKEN
```

---

## ▶️ How to Run

1. Clone the repository:

```
git clone https://github.com/Keshavnagar5/github-access.git
cd github-access
```

2. Add your GitHub token in:

```
src/main/application.properties
```

3. Run the application:

```
mvn spring-boot:run
```

OR run `Application.java` from your IDE.

---

## 🌐 API Endpoint

```
GET /api/access-report?org=ORG_NAME
```

### Example:

```
http://localhost:8080/api/access-report?org=github
```

---

## 📊 Sample Output

```json
{
  "user1": [
    {
      "repo": "repo-name",
      "permission": "read"
    }
  ]
}
```

---

## ⚙️ Design Approach

* Used GitHub REST APIs to fetch repositories and contributors
* Used WebClient for API communication
* Aggregated data into user → repositories mapping
* Implemented clean layered architecture (controller, service, client)

---

## 📈 Scalability Considerations

* Avoided unnecessary sequential calls
* Can be extended with:

  * Pagination support
  * Async processing
  * Caching (Redis)

---

## ⚠️ Assumptions

* GitHub token has required permissions
* Organization is accessible
* Contributors are used as a proxy for repository access

---

## 🔮 Future Improvements

* Add authentication layer
* Add UI dashboard
* Improve error logging
* Support private repositories

---

## 👨‍💻 Author

Keshav Nagar
