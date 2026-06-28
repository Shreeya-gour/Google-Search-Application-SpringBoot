# 🔍 Google Search Application - Spring Boot

## 📖 Overview

This is a simple Search Engine web application developed using **Spring Boot** and **JSP**. The application accepts a search keyword from the user and redirects the request to **Google Search** using Spring MVC's **RedirectView**.

This project was created to learn core Spring Boot MVC concepts such as Controllers, Request Mapping, Request Parameters, View Resolver, and RedirectView.

---

## ✨ Features

* Search any keyword
* Redirect to Google Search
* User-friendly interface
* JSP-based frontend
* Spring MVC Controller
* RedirectView implementation

---

## 🛠️ Technologies Used

* Java 17
* Spring Boot 3.5.6
* Spring MVC
* JSP
* Maven
* Embedded Apache Tomcat
* HTML5
* CSS3
* Bootstrap 4

---

## 📂 Project Structure

```text
src
├── main
│   ├── java
│   ├── resources
│   └── webapp
│       └── views
│           └── home.jsp
```

---

## ⚙️ How It Works

1. The user enters a search keyword.
2. Spring Boot receives the request.
3. The controller reads the keyword using `@RequestParam`.
4. RedirectView creates the Google Search URL.
5. The browser redirects the user to Google Search.

---

## 🌐 URL

```text
http://localhost:8888/SearchEngine/
```

---

## 💻 Controller Example

```java
@GetMapping("/search")
public RedirectView search(@RequestParam("querybox") String query) {

    String url = "https://www.google.com/search?q=" + query;

    return new RedirectView(url);
}
```

---

## 🚀 Future Improvements

* Search history
* Multiple search engines
* Voice Search
* Dark/Light Theme
* Responsive UI
* Recent Searches

---

## 👩‍💻 Author

**Shreeya Gour**
