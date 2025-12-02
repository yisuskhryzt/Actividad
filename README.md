# API Liga de Fútbol - Spring Boot

API REST para gestionar la Liga Provincial de Santiago 2026.

## 🚀 Cómo Ejecutar la Aplicación

### Opción 1: Desde VS Code (Recomendado)
1. Abre el archivo `LigaDeFutbolApplication.java`
2. Haz clic en el botón ▶️ **Run** que aparece sobre el método `main`
3. O haz clic derecho → **Run Java**

### Opción 2: Desde Terminal
```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

### Opción 3: Compilar y Ejecutar JAR
```bash
.\mvnw.cmd clean package
java -jar target\Actividad-0.0.1-SNAPSHOT.jar
```

## 📡 Endpoints Disponibles

### 1️⃣ Listar todos los equipos
```http
GET http://localhost:8080/api/equipos
```

**Respuesta:**
```json
[
  {
    "id": 1,
    "nombre": "Atlético Nueva Providencia",
    "anioFundacion": 1962,
    "comunaLocal": "Providencia",
    "historia": "Fundado por comerciantes y estudiantes..."
  }
]
```

### 2️⃣ Buscar equipos por nombre
```http
GET http://localhost:8080/api/equipos/buscar?nombre=ferroviarios
```

**Ejemplos:**
- `?nombre=ferroviarios`
- `?nombre=quinta`
- `?nombre=providencia`

### 3️⃣ Consultar partidos por fecha
```http
GET http://localhost:8080/api/partidos?fecha=2026-03-14
```

**Respuesta:**
```json
[
  {
    "id": 11,
    "jornada": 2,
    "fecha": "2026-03-14",
    "hora": "12:00",
    "equipoLocal": "Unión San Miguel",
    "equipoVisita": "Deportivo Lo Prado Unido",
    "marcador": null
  }
]
```

### 4️⃣ Actualizar marcador de un partido
```http
PUT http://localhost:8080/api/partidos/1/marcador
Content-Type: application/json

{
  "golesLocal": 2,
  "golesVisita": 1
}
```

## 🗄️ Base de Datos H2

**Consola H2:** http://localhost:8080/h2-console

**Credenciales:**
- JDBC URL: `jdbc:h2:mem:ligadb`
- Usuario: `sa`
- Password: *(vacío)*

## 🏗️ Arquitectura

```
src/main/java/cl/ipss/ligadefutbol/
├── entity/           # Entidades JPA (Equipo, Liga, Partido)
├── repository/       # Repositorios Spring Data JPA
├── service/          # Lógica de negocio
├── controller/       # Controladores REST
└── dto/              # DTOs para respuestas
```

## 🛠️ Tecnologías

- Java 21
- Spring Boot 3.5.8
- Spring Data JPA
- Base de datos H2 (en memoria)
- Maven

## 📋 Datos Precargados

- ✅ 20 equipos de la provincia de Santiago
- ✅ 1 liga (Liga Provincial de Santiago 2026)
- ✅ 50 partidos programados (5 jornadas)

## ❗ Solución de Problemas

### Error: Puerto 8080 ocupado
Agrega en `application.properties`:
```properties
server.port=8081
```

### Error: Java no encontrado
Verifica que tienes Java 21 instalado:
```bash
java -version
```

### Error al iniciar
Revisa los logs en la consola para ver el mensaje de error específico.
