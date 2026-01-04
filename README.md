# GitHub Client

## 1. Application description and purpose

This application was created as part of a **Java Developer recruitment task**. It is written in **Java** using the **Spring Boot** framework.

The purpose of the application is to expose a REST API that allows listing all GitHub repositories of a given user **that are not forks**. For each repository, the application returns:

* repository name,
* owner login,
* list of branches together with the SHA of the last commit for each branch.

The application integrates directly with the public GitHub API.

---

## 2. Environment requirements

The application was developed using the following technologies:

* **Java 25**
* **Spring Boot 4.0.1**
* **Gradle-Kotlin**

### Used dependencies

* `spring-boot-starter-webmvc`
* `spring-boot-starter-restclient`

To run the application, the following are required:

* JDK 25
* Gradle (or the included `./gradlew` wrapper)

---

## 3. Running the application

1. Clone the project repository:

   ```bash
   git clone https://github.com/Zdzimi/ghc.git
   ```

2. Navigate to the project directory:

   ```bash
   cd ghc
   ```

3. Run the application using the Gradle Wrapper:

   ```bash
   ./gradlew bootRun
   ```

   or on Windows:

   ```bash
   gradlew.bat bootRun
   ```

4. After successful startup, the application will be available at:

   ```
   http://localhost:8080
   ```

---

## 4. Endpoints description

### Get GitHub user repositories

* **Endpoint:**

  ```
  GET http://localhost:8080/ghc/user-login
  ```

* **Description:**
  Returns a list of GitHub repositories for the given user that are not forks, along with branch information and the SHA of the last commit.

* **Path parameters:**

    * `userLogin` – GitHub user login

* **Example response (200 OK):**

  ```json
  [
    {
      "name": "example-repo",
      "fork": false,
      "owner": {
        "login": "example-login"
      },
      "branches": [
        {
          "name": "main",
          "commit": {
            "sha": "abc123"
          }
        }
      ]
    }
  ]
  ```

* **Example response for non-existing user (404 Not Found):**

  ```json
  {
    "status": 404,
    "message": "GitHub user not found"
  }
  ```

---

## 5. Notes

* The application uses the public GitHub API.
* Since no authentication is used, GitHub rate limits for unauthenticated requests apply.
