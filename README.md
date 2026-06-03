# hibernate-complete-learning
# 🚀 Hibernate ORM Complete Learning Project

<div align="center">

### Java • Hibernate • JPA • MySQL • Maven • Ehcache

A comprehensive hands-on project covering Hibernate ORM fundamentals, relationship mapping, HQL, native SQL, caching, and JPA integration.

</div>

---

# 📌 Overview

This project was created to learn and practice Hibernate ORM concepts from beginner to intermediate level.

The project demonstrates:

✅ Hibernate Configuration

✅ Entity Mapping

✅ Embedded Objects

✅ One-To-One Mapping

✅ One-To-Many Mapping

✅ Many-To-One Mapping

✅ Many-To-Many Mapping

✅ HQL Queries

✅ Native SQL Queries

✅ First Level Cache

✅ Second Level Cache (Ehcache)

✅ Query Cache

✅ JPA (EntityManager)

✅ Session Lifecycle Management

✅ CRUD Operations

---

# 🛠️ Tech Stack

| Technology              | Version              |
| ----------------------- | -------------------- |
| Java                    | 21+                  |
| Hibernate ORM           | 7.x                  |
| Jakarta Persistence API | 3.x                  |
| MySQL                   | 8.x                  |
| Maven                   | Latest               |
| Ehcache                 | 3.x                  |
| IntelliJ IDEA           | Community / Ultimate |

---

# 📂 Project Structure

```text
Hibernate-ORM-Learning-Project
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── org.example
│   │   │
│   │   ├── Alien.java
│   │   ├── AlineName.java
│   │   ├── Laptop.java
│   │   ├── Student.java
│   │   ├── user.java
│   │   └── App.java
│   │
│   └── resources
│       ├── hibernate.cfg.xml
│       ├── ehcache.xml
│       └── META-INF
│           └── persistence.xml
│
├── pom.xml
│
└── README.md
```

---

# 🗄️ Database Setup

## Create Database

```sql
CREATE DATABASE hyper;
USE hyper;
```

---

## Create Alien Table

```sql
CREATE TABLE alien(
    aid INT PRIMARY KEY,
    fname VARCHAR(50),
    lname VARCHAR(50),
    mname VARCHAR(50),
    colour VARCHAR(50)
);
```

---

## Insert Alien Data

```sql
INSERT INTO alien VALUES
(1,'Rohith','E','','Blue'),
(2,'Kavin','Kumar','','Red'),
(3,'Arun','Prasad','','Green'),
(4,'Vijay','Kannan','','Black');
```

---

## Create Laptop Table

```sql
CREATE TABLE laptop(
    lid INT,
    lname VARCHAR(50),
    price INT,
    alien_aid INT
);
```

---

## Insert Laptop Data

```sql
INSERT INTO laptop (lid,lname,price,alien_aid)
VALUES
(101,'Dell',55000,1),
(102,'HP',60000,1),
(103,'Lenovo',50000,4),
(104,'Asus',70000,3),
(105,'MacBook',120000,4);
```

---

# ⚙️ Hibernate Configuration

## hibernate.cfg.xml

```xml
<property name="hibernate.connection.driver_class">
    com.mysql.cj.jdbc.Driver
</property>

<property name="hibernate.connection.url">
    jdbc:mysql://localhost:3306/hyper
</property>

<property name="hibernate.connection.username">
    root
</property>

<property name="hibernate.connection.password">
    root
</property>

<property name="hibernate.show_sql">
    true
</property>

<property name="hibernate.hbm2ddl.auto">
    update
</property>

<property name="hibernate.cache.use_second_level_cache">
    true
</property>

<property name="hibernate.cache.region.factory_class">
    org.hibernate.cache.jcache.internal.JCacheRegionFactory
</property>

<property name="hibernate.javax.cache.provider">
    org.ehcache.jsr107.EhcacheCachingProvider
</property>

<property name="hibernate.javax.cache.uri">
    ehcache.xml
</property>

<property name="hibernate.cache.use_query_cache">
    true
</property>
```

---

# ☕ JPA Configuration

## persistence.xml

```xml
<persistence-unit name="myPersistenceUnit">

    <class>org.example.user</class>

    <exclude-unlisted-classes>true</exclude-unlisted-classes>

    <properties>

        <property name="jakarta.persistence.jdbc.driver"
                  value="com.mysql.cj.jdbc.Driver"/>

        <property name="jakarta.persistence.jdbc.url"
                  value="jdbc:mysql://localhost:3306/hyper"/>

        <property name="jakarta.persistence.jdbc.user"
                  value="root"/>

        <property name="jakarta.persistence.jdbc.password"
                  value="root"/>

        <property name="hibernate.dialect"
                  value="org.hibernate.dialect.MySQLDialect"/>

        <property name="hibernate.show_sql"
                  value="true"/>

        <property name="hibernate.format_sql"
                  value="true"/>

        <property name="hibernate.hbm2ddl.auto"
                  value="update"/>

    </properties>

</persistence-unit>
```

---

# ⚡ Ehcache Configuration

## ehcache.xml

```xml
<config xmlns="http://www.ehcache.org/v3">

    <cache alias="org.example.Alien">

        <resources>
            <heap unit="entries">1000</heap>
        </resources>

    </cache>

</config>
```

---

# 📦 Maven Dependencies (pom.xml)

```xml
<dependencies>

    <!-- Hibernate ORM -->
    <dependency>
        <groupId>org.hibernate.orm</groupId>
        <artifactId>hibernate-core</artifactId>
        <version>7.0.6.Final</version>
    </dependency>

    <!-- MySQL -->
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <version>9.3.0</version>
    </dependency>

    <!-- Jakarta Persistence -->
    <dependency>
        <groupId>jakarta.persistence</groupId>
        <artifactId>jakarta.persistence-api</artifactId>
        <version>3.2.0</version>
    </dependency>

    <!-- Ehcache -->
    <dependency>
        <groupId>org.ehcache</groupId>
        <artifactId>ehcache</artifactId>
        <version>3.10.8</version>
    </dependency>

</dependencies>
```

---

# 🎯 Concepts Demonstrated

### Entity Mapping

* @Entity
* @Id
* @Embedded
* @Embeddable

### Relationship Mapping

* @OneToOne
* @OneToMany
* @ManyToOne
* @ManyToMany

### Hibernate APIs

* SessionFactory
* Session
* Transaction

### JPA APIs

* EntityManagerFactory
* EntityManager

### Querying

* HQL
* Native SQL
* Named Parameters
* Aggregate Functions

### Caching

* First Level Cache
* Second Level Cache
* Query Cache

### Entity Lifecycle

* persist()
* remove()
* detach()
* get()
* load()

---

# 🔐 Database Credentials

This project uses local MySQL configuration.

Update these values according to your environment:

```properties
username=root
password=root
database=hyper
```

⚠️ If your MySQL username or password is different, update both:

* hibernate.cfg.xml
* persistence.xml

before running the project.

---

# 👨‍💻 Author

## Rohith E

Artificial Intelligence & Data Science Student

Focused on:

* Java Development
* Hibernate ORM
* Spring Boot
* Backend Engineering
* Artificial Intelligence
* Machine Learning

---

# ⭐ If you found this project useful

Give the repository a Star ⭐

Happy Coding 🚀
