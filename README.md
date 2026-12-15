# Yarn Stash

## Problem Statement

For many crocheters and knitters, managing a growing collection of yarn can become overwhelming. Crafters often purchase yarn for future projects, accumulate leftovers from completed projects, or simply buy yarn because they like the color or texture.

Keeping track of yarn using notebooks or spreadsheets can make it difficult to search inventory, organize planned projects, and remember important details such as yarn weight, recommended hook size, and purchase location.

Yarn Stash is a web application designed to help crafters organize their yarn inventory and manage their crochet projects in one centralized location. Users can track their available yarn, associate yarn with planned or ongoing projects, and discover new crochet patterns based on yarn they already own.

The goal of this application is to make managing a yarn collection easier while encouraging crafters to use their existing supplies.

## Project Technologies/Techniques

- **Security and Authentication**
  - AWS Cognito
  - Session management
  - User-specific data access
  - Server-side ownership verification
- **Database**
  - MySQL 8.x
  - AWS Relational Database Service (RDS)
- **ORM Framework**
  - Hibernate
  - Java Persistence API (JPA)
  - Generic DAO implementation
  - One-to-many, many-to-one, and many-to-many relationships
- **Dependency Management**
  - Maven
- **Web Services Consumed Using Java**
  - Tavily Search API
  - Jersey Client
  - Jackson for JSON deserialization
- **Web Services Produced**
  - RESTful API using Jersey and JAX-RS
  - JSON responses
- **Frontend Development and CSS**
  - HTML
  - CSS
  - Bootstrap
  - JavaServer Pages (JSP)
  - JavaServer Pages Standard Tag Library (JSTL)
- **Data Validation**
  - Client-side HTML validation
  - Server-side Java validation
  - Reusable validation methods
  - Custom HTTP error pages
- **Logging**
  - Log4j2
- **Hosting**
  - AWS Elastic Beanstalk
  - AWS RDS
  - Apache Tomcat
- **Technology Exploration**
  - AI-powered search using the Tavily API
  - Crochet pattern discovery based on yarn weight
- **Unit Testing**
  - JUnit
  - Dedicated test database
  - CRUD operation testing
  - Entity relationship testing
  - External API integration testing
- **IDE**
  - IntelliJ IDEA
- **Version Control**
  - Git
  - GitHub

## Application Features

### User Authentication

- Register and log in securely using AWS Cognito.
- Maintain authenticated user sessions.
- Restrict access to personal yarn and project records.

### Yarn Inventory Management

- Add yarn to a personal inventory.
- View existing yarn records.
- Edit yarn information.
- Delete yarn from the inventory.
- Track yarn brand, color, quantity, weight, recommended hook size, and purchase location.

### Project Management

- Create and manage crochet projects.
- Track project descriptions and progress.
- Associate multiple yarn records with a project.
- Save links to crochet patterns.
- Edit and delete existing projects.

### Crochet Pattern Discovery

- Search for free crochet patterns using yarn already in the user's inventory.
- Retrieve relevant pattern results through the Tavily Search API.
- View links and descriptions for suggested patterns.
- Add suggested patterns directly to the user's project list.

## REST API

The application provides a RESTful web service that returns yarn information in JSON format.

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/yarn` | Retrieves yarn records |
| GET | `/api/yarn/{id}` | Retrieves a specific yarn record by ID |

Both endpoints require an authenticated user session and enforce user-specific data access to protect personal yarn inventory information.

## Database Design

The application uses a relational MySQL database with Hibernate to manage persistent data.

The primary entities include:

- **User:** Stores user information associated with authentication.
- **Yarn:** Stores individual yarn inventory records.
- **Project:** Stores project information, progress, and pattern links.

Each user can have multiple yarn records and projects. Projects can be associated with multiple yarn records, and yarn can be associated with multiple projects through a many-to-many relationship.

## Testing

JUnit tests verify database operations and entity relationships using a separate test database.

Test coverage includes:

- Creating, retrieving, updating, and deleting users.
- Creating, retrieving, updating, and deleting yarn.
- Creating, retrieving, updating, and deleting projects.
- Searching database records by property.
- Verifying entity relationships.
- Retrieving crochet pattern results through the Tavily API.

The test database is reset before each DAO test to maintain consistent and repeatable results.

## Documentation

- [Generated JavaDoc](javadoc/index.html)
- [Minimum Viable Product](MVP.md)

## Security and Error Handling

The application uses reusable authentication and ownership verification methods to protect user-specific data.

Reusable server-side validation classes validate yarn and project information before it is saved to the database.

Authentication and ownership verification are centralized to reduce duplicate code and protect user-specific records.

Custom error pages provide user-friendly messages for invalid requests, unauthorized access, missing resources, and unexpected server errors.

Application credentials and API keys are managed separately from the source code.

### Welcome Page
![Welcome Page](Screenshots/HomePage.png)

### Dashboard
![Dashboard](Screenshots/Dashboard.png)

### My Stash
![My Stash](Screenshots/Stash.png)

### My Projects
![My Projects](Screenshots/Projects.png)

### Find Projects
![Find Patterns](Screenshots/FindProjects.png)

## Live Application

[Yarn Stash - Live Application](https://yarn-application-env.eba-mm3mg23t.us-east-2.elasticbeanstalk.com/)

## Application Demonstration

https://docs.google.com/videos/d/1ppwYZtZg4w_3P-2vrRDexyctUiBeivwC9RA0Q4_R4Mo/play?usp=sharing

## Future Enhancements

Potential future improvements include:

- Advanced yarn inventory filtering and searching.
- Uploading photographs of yarn and completed projects.
- Tracking the amount of yarn used in individual projects.
- Supporting knitting patterns in addition to crochet patterns.
- Adding project completion dates.

## Author

Katie Schmidt

Web Software Development — Madison College

Individual Enterprise Java Project
