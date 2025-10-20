```markdown
# 📚 Bookstore - Ejemplo de Arquitectura Hexagonal en Spring Boot

Este proyecto es un ejemplo de **arquitectura hexagonal (puertos y adaptadores)** implementado con **Spring Boot** y una base de datos **H2 en memoria**.  
Su objetivo es mostrar una estructura limpia, desacoplada y fácil de mantener.

---

## 🚀 Tecnologías utilizadas

- **Java 17** (o superior)
- **Spring Boot 2.1.9** (puede actualizarse a 3.x)
- **Spring Data JPA**
- **H2 Database (en memoria)**
- **Maven**
- **Lombok** *(opcional, para reducir código boilerplate)*

---

## 🏗️ Estructura del proyecto

```

bookstore/
│
├── src/
│   ├── main/
│   │   ├── java/bookstore/
│   │   │   ├── application/        # Casos de uso (servicios de aplicación)
│   │   │   ├── domain/             # Entidades y lógica de negocio
│   │   │   ├── infrastructure/     # Adaptadores (persistencia, controladores, etc.)
│   │   │   └── HexagonalArchitectureApplication.java  # Clase principal
│   │   └── resources/
│   │       ├── application.properties   # Configuración del proyecto
│   │       └── data.sql (opcional)      # Datos iniciales
│   └── test/                            # Tests unitarios y de integración
│
├── pom.xml
└── README.md

````

---

## ⚙️ Configuración de la base de datos H2

📄 `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
````

---

## ▶️ Ejecución del proyecto

### 🧩 Desde Eclipse o IntelliJ

1. Haz clic derecho sobre la clase principal
   `HexagonalArchitectureApplication.java`
2. Selecciona **Run As → Spring Boot App**

### 💻 Desde terminal

```bash
mvn spring-boot:run
```

---

## 🌐 Acceso a la aplicación

* **Consola H2:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

  * JDBC URL: `jdbc:h2:mem:testdb`
  * User: `sa`
  * Password: *(vacío)*

* **API (si está implementada):**
  Ejemplo: `http://localhost:8080/api/books`

---

## 🧠 Conceptos clave de la arquitectura hexagonal

* **Dominio:** Contiene las entidades y reglas de negocio puras.
* **Aplicación:** Define casos de uso (servicios) que orquestan la lógica del dominio.
* **Infraestructura:** Implementa los adaptadores externos (por ejemplo, repositorios o controladores REST).
* **Puertos:** Interfaces que conectan el dominio con los adaptadores.

---

## 🧪 Tests

Ejecutar todos los tests:

```bash
mvn test
```

---

## 🧰 Dependencias principales (`pom.xml`)

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-test</artifactId>
        <scope>test</scope>
    </dependency>
</dependencies>
```

---

## 📄 Licencia

Este proyecto se distribuye bajo la licencia **MIT** — puedes usarlo libremente para aprender o como base de tus propios desarrollos.

---

✉️ **Autor:** Agustín Rodríguez Aguilar

```

---

¿Quieres que te lo personalice con el **nombre real de tu proyecto** (por ejemplo “Bookstore Hexagonal”) y con tu **nombre o GitHub** en el autor?
```
