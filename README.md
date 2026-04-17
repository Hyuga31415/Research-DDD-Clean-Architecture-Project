# Research DDD + Clean Architecture. Luyện tập tạo Project DDD + Clean Architecture

## Tổng Quan

Dự án này là một ứng dụng **Spring Boot** được thiết kế để minh họa và nghiên cứu việc áp dụng **Domain-Driven Design (DDD)** kết hợp với **Clean Architecture** trong các ứng dụng Java hiện đại.

Dự án cung cấp một hệ thống quản lý đơn đặt hàng (Order Management) đơn giản, nhưng với cấu trúc kiến trúc rõ ràng, dễ bảo trì, mở rộng và test.

### Mục Đích Chính

- 📚 Nghiên cứu và làm rõ các nguyên tắc của **Domain-Driven Design**
- 🏛️ Áp dụng **Clean Architecture** để tách biệt các lớp (layer)
- 📖 Cung cấp tài liệu rõ ràng cho developer mới

---

## 🛠️ Stack Công Nghệ

| Công Nghệ | Phiên Bản | Mục Đích |
|-----------|----------|---------|
| **Java** | 17 | Ngôn ngữ lập trình chính |
| **Spring Boot** | 4.0.5 | Framework chính |
| **Spring Data JPA** | - | ORM và quản lý dữ liệu |
| **Spring Web** | - | REST API |
| **H2 Database** | - | In-memory database cho development |
| **Lombok** | - | Giảm boilerplate code |
| **Maven** | 3.6+ | Build tool |

---

## 📋 Yêu Cầu Hệ Thống

### Bắt Buộc
- **Java 17** trở lên
- **Maven 3.6.0** trở lên
- Git

### Tùy Chọn
- IDE: IntelliJ IDEA, VS Code, Eclipse (có Lombok plugin)
- Postman hoặc REST Client để test API

---

## 🚀 Cài Đặt & Chạy Ứng Dụng

### 1. Clone Repository

```bash
git clone https://github.com/Hyuga31415/Research-DDD-Clean-Architecture-Project.git
cd Research-DDD-Clean-Architecture-Project
```

### 2. Build Project

```bash
# Sử dụng Maven wrapper
./mvnw clean install

# Hoặc nếu dùng Windows
mvnw.cmd clean install
```

### 3. Chạy Ứng Dụng

```bash
# Sử dụng Maven
./mvnw spring-boot:run

# Hoặc chạy file JAR sau khi build
java -jar target/Research-DDD-Clean-Architecture-0.0.1-SNAPSHOT.jar
```

### 4. Kiểm Tra Ứng Dụng Đã Chạy

Ứng dụng sẽ khởi động trên `http://localhost:8080`

#### Truy cập H2 Console (để xem database)
- URL: `http://localhost:8080/h2-console`
- Trong trường JDBC URL, nhập: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (để trống)

### 5. Chạy Project Trên IntelliJ IDEA

#### Cách 1: Sử Dụng Run Configuration

1. **Mở project trong IntelliJ:**
   - Chọn `File > Open` hoặc `File > Open Recent`
   - Chọn thư mục project

2. **Chờ IntelliJ index project (khoảng 1-2 phút)**
   - Xem progress bar ở dưới cùng
   - Chắc chắn không có errors (màu đỏ)

3. **Tìm main class:**
   - Mở file: `src/main/java/.../ResearchDddCleanArchitectureApplication.java`
   - Hoặc dùng `Ctrl+Shift+A` (hoặc `Cmd+Shift+A` trên Mac) > type "Run"

4. **Chạy ứng dụng:**
   - Click vào biểu tượng **▶️ (Play)** ở bên trái tên class
   - Hoặc nhấn `Ctrl+Shift+F10` (Windows/Linux) hoặc `Ctrl+Shift+R` (Mac)
   - Hoặc `Run > Run 'ResearchDddCleanArchitectureApplication'`

5. **Kiểm tra output:**
   - Xem Run tab ở dưới cùng
   - Tìm dòng: `Application started on port(s): 8080`

#### Cách 2: Sử Dụng Maven trong IntelliJ

1. **Mở Maven panel:**
   - `View > Tool Windows > Maven` hoặc `Ctrl+Alt+M`

2. **Chạy Maven command:**
   - Mở rộng: `Research-DDD-Clean-Architecture > Plugins > spring-boot`
   - Double-click vào `spring-boot:run`
   - Hoặc click chuột phải: `Run Maven Goal`

3. **Hoặc gõ lệnh trực tiếp:**
   - Mở Maven panel
   - Click biểu tượng **terminal** ở dưới cùng
   - Gõ: `mvn spring-boot:run`

#### Cách 3: Build và Run JAR

1. **Build project:**
   - `Build > Build Project` hoặc `Ctrl+F9`
   - Hoặc `Build > Build Artifacts > Research-DDD-Clean-Architecture > Build`

2. **Tìm file JAR:**
   - Vào thư mục `target/`
   - Tìm file: `Research-DDD-Clean-Architecture-0.0.1-SNAPSHOT.jar`

3. **Chạy JAR:**
   - Mở Terminal: `View > Tool Windows > Terminal`
   - Gõ: `java -jar target/Research-DDD-Clean-Architecture-0.0.1-SNAPSHOT.jar`

#### Cấu Hình Lombok Plugin (Nếu Cần)

Nếu gặp lỗi Lombok không hoạt động:

1. **Cài plugin:**
   - `IntelliJ IDEA > Preferences/Settings > Plugins`
   - Search: `Lombok`
   - Click `Install`

2. **Enable annotation processing:**
   - `Preferences/Settings > Build, Execution, Deployment > Compiler > Annotation Processors`
   - Tick vào "Enable annotation processing"

3. **Reload project:**
   - `File > Reload All from Disk`

---

## Cấu Trúc Project

```
src/main/java/com/example/researchdddcleanarchitecture/
│
├── domain/
│   ├── model/
│   │   └── Order.java                 # Entity miền (Domain Model)
│   └── repository/
│       └── OrderRepository.java       # Repository interface (Domain Contract)
│
├── application/
│   ├── dto/
│   │   ├── OrderRequest.java         # DTO cho request
│   │   └── OrderResponse.java        # DTO cho response
│   └── usecase/
│       ├── OrderUseCase.java         # Interface Use Case (Business Logic)
│       └── OrderService.java         # Implement Use Case
│
├── infrastructure/
│   ├── config/
│   │   ├── DomainConfig.java         # Cấu hình DI/IoC
│   │   └── DataSeeder.java           # Khởi tạo dữ liệu mẫu
│   └── persistence/
│       ├── entity/
│       │   └── OrderJpaEntity.java   # JPA Entity (Database Model)
│       ├── repository/
│       │   └── SpringDataOrderRepository.java  # Spring Data Repository
│       └── impl/
│           └── OrderRepositoryImpl.java        # Adapter Pattern Implementation
│
├── presentation/
│   └── controller/
│       └── OrderController.java      # REST Endpoints
│
└── ResearchDddCleanArchitectureApplication.java  # Spring Boot Main Class

src/main/resources/
└── application.properties            # Cấu hình ứng dụng

```

---

## 🏛️ Kiến Trúc Chi Tiết

### Domain-Driven Design (DDD)

**DDD** là một cách tiếp cận thiết kế phần mềm tập trung vào "miền" (domain) của bài toán.

#### 4 Khái Niệm Chính:

1. **Entity (Thực thể)**
   - Trong DDD: `Order` (domain model)
   - Có identity duy nhất (UUID)
   - Chứa logic nghiệp vụ core
   - Không phụ thuộc vào database

2. **Repository (Kho lưu trữ)**
   - `OrderRepository.java`: Interface (Domain Contract)
   - Ẩn chi tiết về cách lưu/lấy dữ liệu
   - Không code database trực tiếp trong domain

3. **Value Object (Đối tượng giá trị)**
   - DTO: `OrderRequest`, `OrderResponse`
   - Không có identity riêng
   - Immutable

4. **Use Cases**
   - `OrderUseCase.java`: Xác định các thao tác có thể làm
   - Chứa application logic
   - Điều phối giữa domain và infrastructure

### Clean Architecture

**Clean Architecture** chia ứng dụng thành các lớp đồng tâm (concentric layers):

```
┌─────────────────────────────────────────┐
│          Presentation Layer             │ HTTP Controllers
│        (OrderController)                │ Request/Response handling
├─────────────────────────────────────────┤
│         Application Layer               │ Use Cases
│    (OrderUseCase, OrderService)         │ DTO, Business Logic
├─────────────────────────────────────────┤
│            Domain Layer                 │ Entity, Repository Interface
│         (Order, OrderRepository)        │ Core Business Rules
├─────────────────────────────────────────┤
│        Infrastructure Layer             │ Databases, External Services
│   (JPA, Persistence Impl, Config)       │ Framework Details
└─────────────────────────────────────────┘
```

#### Quy Tắc Phụ Thuộc (Dependency Rule)

```
Presentation → Application → Domain ← Infrastructure
               ↓
            Infrastructure
```

**Quy tắc vàng:** Code trong các lớp bên trong KHÔNG PHỤ THUỘC vào các lớp bên ngoài.

### Flow Xử Lý Request

```
1. HTTP Request
   ↓
2. OrderController (Presentation)
   ↓ (gọi use case)
3. OrderUseCase (Application)
   ↓ (gọi repository)
4. OrderRepository (Domain Interface)
   ↓ (thực thi qua)
5. OrderRepositoryImpl (Infrastructure - Adapter)
   ↓ (thao tác với)
6. OrderJpaEntity & SpringDataOrderRepository (JPA)
   ↓ (lưu/lấy từ)
7. H2 Database
```

---

## 📡 API Documentation

### Base URL
```
http://localhost:8080/api/orders
```

### 1. Tạo Đơn Hàng Mới (Create Order)

**Request:**
```http
POST /api/orders
Content-Type: application/json

{
  "productName": "Laptop Dell",
  "quantity": 5,
  "price": 15000000
}
```

**Response:**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "productName": "Laptop Dell",
  "quantity": 5,
  "price": 15000000,
  "status": "CREATED"
}
```

**Status Code:** `200 OK`

---

### 2. Lấy Tất Cả Đơn Hàng (Get All Orders)

**Request:**
```http
GET /api/orders
```

**Response:**
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "productName": "Laptop Dell",
    "quantity": 5,
    "price": 15000000,
    "status": "CREATED"
  },
  {
    "id": "550e8400-e29b-41d4-a716-446655440001",
    "productName": "iPhone 15",
    "quantity": 10,
    "price": 25000000,
    "status": "CREATED"
  }
]
```

**Status Code:** `200 OK`

---

### 3. Lấy Chi Tiết Một Đơn Hàng (Get Order by ID)

**Request:**
```http
GET /api/orders/{id}
```

**Example:**
```http
GET /api/orders/550e8400-e29b-41d4-a716-446655440000
```

**Response:**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "productName": "Laptop Dell",
  "quantity": 5,
  "price": 15000000,
  "status": "CREATED"
}
```

**Status Code:** `200 OK`

---

### 4. Cập Nhật Đơn Hàng (Update Order)

**Request:**
```http
PUT /api/orders/{id}
Content-Type: application/json

{
  "productName": "Laptop Dell XPS",
  "quantity": 3,
  "price": 20000000
}
```

**Example:**
```http
PUT /api/orders/550e8400-e29b-41d4-a716-446655440000
```

**Response:**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "productName": "Laptop Dell XPS",
  "quantity": 3,
  "price": 20000000,
  "status": "CREATED"
}
```

**Status Code:** `200 OK`

---

### 5. Xóa Đơn Hàng (Delete Order)

**Request:**
```http
DELETE /api/orders/{id}
```

**Example:**
```http
DELETE /api/orders/550e8400-e29b-41d4-a716-446655440000
```

**Response:** (Không có body)

**Status Code:** `204 No Content`

---

## 🗄️ Cấu Hình Database

### H2 In-Memory Database

Project sử dụng **H2 Database** chạy trong memory, thích hợp cho development và testing.

#### Cấu Hình trong `application.properties`

```properties
# Cấu hình H2 Database
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# Dialect cho Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# Tự động tạo bảng từ Entity
spring.jpa.hibernate.ddl-auto=update

# Hiển thị SQL trên console
spring.jpa.show-sql=true
```

---

## 🔍 Troubleshooting

### Vấn Đề: "Port 8080 already in use"

**Giải pháp:**
```bash
# Tìm process sử dụng port 8080
lsof -i :8080  # macOS/Linux
netstat -ano | findstr :8080  # Windows

# Hoặc đổi port trong application.properties
server.port=8081
```

### Vấn Đề: "Lombok not working"

**Giải pháp:**
- Cài Lombok plugin trong IDE
- Hoặc enable annotation processing: `Settings > Compiler > Annotation Processors > Enable annotation processing`

### Vấn Đề: Maven build thất bại

**Giải pháp:**
```bash
# Xóa cache Maven
./mvnw clean

# Tải lại dependencies
./mvnw dependency:resolve

# Build lại
./mvnw clean install
```

---

## 🚨 Build Thất Bại - Chi Tiết & Cách Sửa

### Lỗi: "Annotation processing" lỗi (Lombok)

**Biểu hiện:**
```
Lombok annotation processor could not find lombok.launch.AnnotationProcessorHider$AnnotationProcessor
```

**Nguyên nhân:**
- Lombok plugin chưa được cài/enable
- Annotation processing bị disable

**Cách sửa:**

**Trong IntelliJ:**
1. `Settings > Compiler > Annotation Processors`
2. ✅ Tick vào "Enable annotation processing"
3. Click OK

**Hoặc:**
1. `Plugins > Search Lombok`
2. Install Lombok plugin
3. Restart IntelliJ

**Trong VS Code:**
```bash
# Thêm vào Extension Lombok
# Hoặc dùng Extension Pack for Java
```

---

### Lỗi: "ClassNotFoundException: Order" với RestartClassLoader

**Đây là "đặc sản" phổ biến khi sử dụng Spring Boot DevTools trên IntelliJ IDEA.**

**Biểu hiện:**
```
Caused by: java.lang.ClassNotFoundException: 
  com.example.researchdddcleanarchitecture.domain.model.Order
    
ClassLoader [org.springframework.boot.devtools.restart.classloader.RestartClassLoader...]
```

Lỗi này xuất hiện khi:
- Bạn vừa thay đổi một file Java
- Ứng dụng attempt restart qua DevTools
- Nhưng class không được load lại đúng cách từ RestartClassLoader

**Nguyên nhân Gốc Rễ:**

Spring Boot DevTools sử dụng một **RestartClassLoader** riêng biệt để:
- Reload code mà không cần restart toàn bộ JVM
- Giữ lại application context (bean, config...)

Nhưng khi có thay đổi bất thường (VD: thay đổi signature của class, thay đổi parent class...), classloader cũ không nhận ra class mới → ClassNotFoundException

**Cách Sửa:**

#### 1️⃣ **Cách Nhanh Nhất: Bấm Ctrl+F5 (hoặc Cmd+F5) - Full Restart**

```

Hoặc trong IntelliJ:
- `Run > Restart 'ResearchDddCleanArchitectureApplication'`

**Kết quả:** ✅ Cả ứng dụng sẽ restart hoàn toàn (mất vài giây), class sẽ được load lại đúng cách

---

#### **Cách 1: Rebuild Project (90% Thành Công)** ⭐

Đây là cách ép IntelliJ phải biên dịch lại toàn bộ source code thành các file `.class` mới nhất.

**Bước thực hiện:**

1. Trên thanh công cụ trên cùng của IntelliJ, chọn tab **Build**
2. Chọn **Rebuild Project** (hoặc nhấn biểu tượng cái búa 🔨)
3. Đợi quá trình compile hoàn thành
4. Sau khi xong, nhấn nút **Run** (▶️) để khởi động lại ứng dụng

**Kết quả:** ✅ Hầu hết lỗi sẽ biến mất

---

#### **Cách 2: Clean và Compile bằng Maven**

Nếu Cách 1 chưa ổn, có thể thư mục `target/` đang bị kẹt file cũ. Hãy dùng Maven để dọn dẹp sạch sẽ:

**Bước thực hiện:**

1. Nhìn sang **cạnh phải** của IntelliJ, mở tab **Maven**
2. Mở rộng thư mục **Lifecycle**
3. **Click đúp** vào `clean` (để xóa thư mục `target/` cũ)
4. Đợi chạy xong
5. **Click đúp** vào `compile` (để biên dịch lại)
6. Chạy lại file `ResearchDddCleanArchitectureApplication.java`

**Hoặc từ terminal:**
```bash
./mvnw clean
./mvnw compile
./mvnw spring-boot:run
```

---

#### **Cách 3: Kiểm Tra Cấu Trúc Thư Mục và Package**

Đôi khi việc copy/paste code khiến **khai báo package** trên đầu file không khớp với thư mục vật lý thực tế.

**Kiểm tra:**

1. Mở file `Order.java`
2. Đảm bảo dòng đầu tiên **chính xác tuyệt đối** là:
   ```java
   package com.example.researchdddcleanarchitecture.domain.model;
   ```

3. Đảm bảo file `Order.java` nằm đúng trong đường dẫn:
   ```
   src/main/java/com/example/researchdddcleanarchitecture/domain/model/Order.java
   ```

**⚠️ Cảnh báo:** Nếu folder viết sai chính tả dù chỉ một chữ (ví dụ: `domian` thay vì `domain`), IDE có thể vẫn nhận diện được nhưng khi chạy runtime sẽ bị fail.

---

#### **Cách 4: Tắt Tính Năng Restart của DevTools (Workaround)**

Nếu bạn đã làm các cách trên mà Spring Boot DevTools vẫn gây lỗi, bạn có thể tạm tắt tính năng tự động restart:

**Bước thực hiện:**

1. Mở file `application.properties`
2. Thêm dòng sau:
   ```properties
   spring.devtools.restart.enabled=false
   ```

3. Sau khi sửa xong, có thể enable lại:
   ```properties
   spring.devtools.restart.enabled=true
   ```

**Lưu ý:** Đây là workaround tạm thời. Thường Cách 1 hoặc Cách 2 sẽ giải quyết bài toán ngay lập tức! 🎯

---
