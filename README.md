# 🎓 Student Management REST API

> **Bài tập lớn môn Điện toán Đám mây** — Xây dựng Cloud-native Backend API

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.0-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Supabase-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Containerized-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Render](https://img.shields.io/badge/Deployed_on-Render-46E3B7?style=for-the-badge&logo=render&logoColor=white)

---

## 📋 Giới thiệu

Dự án triển khai một **RESTful API** hoàn chỉnh để quản lý hồ sơ sinh viên, được xây dựng theo các nguyên tắc **Cloud-native**:

- ✅ **Stateless API** chuẩn RESTful với đầy đủ các thao tác CRUD
- ✅ **Cấu hình qua biến môi trường** — không hard-code thông tin nhạy cảm (12-Factor App)
- ✅ **Containerized bằng Docker** — chạy nhất quán ở mọi môi trường
- ✅ **Tự động deploy** lên Render khi push code lên GitHub

---

## 🛠️ Tech Stack

| Thành phần | Công nghệ |
|---|---|
| Ngôn ngữ | Java 17 |
| Framework | Spring Boot 4.1 (Web MVC + Data JPA) |
| Database | PostgreSQL (Cloud — Supabase) |
| ORM | Hibernate / JPA |
| Build Tool | Apache Maven |
| Containerization | Docker (Multi-stage build) |
| Hosting | Render (PaaS) |
| Code generation | Lombok |

---

## 🗄️ Cấu trúc Database

Bảng `students`:

| Cột | Kiểu dữ liệu | Mô tả |
|---|---|---|
| `id` | `BIGINT` (PK, Auto-increment) | Khóa chính |
| `fullName` | `VARCHAR` | Họ và tên sinh viên |
| `email` | `VARCHAR` | Địa chỉ email |
| `major` | `VARCHAR` | Chuyên ngành học |
| `gpa` | `DOUBLE` | Điểm trung bình tích lũy |

---

## 🔌 API Endpoints

Base URL (Production): `https://<your-app>.onrender.com`

| Method | Endpoint | Mô tả | Status Code |
|---|---|---|---|
| `GET` | `/api/students` | Lấy danh sách toàn bộ sinh viên | `200 OK` |
| `GET` | `/api/students/{id}` | Lấy thông tin một sinh viên theo ID | `200 OK` |
| `POST` | `/api/students` | Thêm mới hồ sơ sinh viên | `201 Created` |
| `PUT` | `/api/students/{id}` | Cập nhật thông tin sinh viên theo ID | `200 OK` |
| `DELETE` | `/api/students/{id}` | Xóa hồ sơ sinh viên theo ID | `204 No Content` |

### Ví dụ Request / Response

<details>
<summary><b>GET /api/students — Lấy danh sách sinh viên</b></summary>

**Response `200 OK`:**
```json
[
  {
    "id": 1,
    "fullName": "Nguyen Van A",
    "email": "nva@gmail.com",
    "major": "Khoa hoc may tinh",
    "gpa": 8.5
  },
  {
    "id": 2,
    "fullName": "Tran Thi B",
    "email": "ttb@gmail.com",
    "major": "He thong thong tin",
    "gpa": 7.9
  }
]
```
</details>

<details>
<summary><b>POST /api/students — Thêm mới sinh viên</b></summary>

**Request Body:**
```json
{
  "fullName": "Le Van C",
  "email": "lvc@gmail.com",
  "major": "Ky thuat phan mem",
  "gpa": 8.1
}
```

**Response `201 Created`:**
```json
{
  "id": 3,
  "fullName": "Le Van C",
  "email": "lvc@gmail.com",
  "major": "Ky thuat phan mem",
  "gpa": 8.1
}
```
</details>

<details>
<summary><b>PUT /api/students/{id} — Cập nhật thông tin sinh viên</b></summary>

**Request Body:**
```json
{
  "fullName": "Le Van C (Updated)",
  "email": "lvc_new@gmail.com",
  "major": "Ky thuat phan mem",
  "gpa": 8.5
}
```

**Response `200 OK`:**
```json
{
  "id": 3,
  "fullName": "Le Van C (Updated)",
  "email": "lvc_new@gmail.com",
  "major": "Ky thuat phan mem",
  "gpa": 8.5
}
```
</details>

<details>
<summary><b>DELETE /api/students/{id} — Xóa sinh viên</b></summary>

**Response `204 No Content`** — không có body.
</details>

---

## 🚀 Hướng dẫn chạy dự án

### Yêu cầu

- Java JDK 17+
- (Tuỳ chọn) Docker Desktop

### ▶️ Cách 1: Chạy trực tiếp bằng Maven

Cần cài sẵn JDK 17 trên máy. Tạo file `.env` hoặc set biến môi trường trước khi chạy:

```bash
# Đặt biến môi trường (Windows PowerShell)
$env:DB_URL="jdbc:postgresql://<host>:<port>/<database>"
$env:DB_USERNAME="your_username"
$env:DB_PASSWORD="your_password"
```

**Windows:**
```powershell
.\mvnw.cmd spring-boot:run
```

**macOS / Linux:**
```bash
./mvnw spring-boot:run
```

Ứng dụng sẽ chạy tại: `http://localhost:8080`

---

### 🐳 Cách 2: Chạy bằng Docker (Khuyến nghị)

```bash
# Build Docker image
docker build -t student-api .

# Chạy container với biến môi trường
docker run -p 8080:8080 \
  -e DB_URL="jdbc:postgresql://<host>:<port>/<database>" \
  -e DB_USERNAME="your_username" \
  -e DB_PASSWORD="your_password" \
  student-api
```

Ứng dụng sẽ chạy tại: `http://localhost:8080`

---

### 📦 Build file JAR (cho Production)

```powershell
# Windows
.\mvnw.cmd clean package -DskipTests
```

```bash
# macOS / Linux
./mvnw clean package -DskipTests
```

Sau khi build xong, chạy file JAR:
```bash
java -jar target/student-api-0.0.1-SNAPSHOT.jar
```

---

## ☁️ Cấu hình & Bảo mật

Dự án tuân theo nguyên tắc **12-Factor App** — toàn bộ thông tin cấu hình được truyền qua **biến môi trường**, không bao giờ hard-code vào mã nguồn:

| Biến môi trường | Mô tả |
|---|---|
| `DB_URL` | JDBC URL kết nối đến PostgreSQL |
| `DB_USERNAME` | Tên đăng nhập database |
| `DB_PASSWORD` | Mật khẩu database |

Trên **Render**, các biến này được thiết lập trong phần **Environment** của dịch vụ.

---

## 📁 Cấu trúc thư mục

```
student-api-cloud/
├── src/
│   └── main/
│       ├── java/com/example/studentapi/
│       │   ├── controller/     # REST Controllers
│       │   ├── service/        # Business Logic
│       │   ├── repository/     # JPA Repositories
│       │   └── model/          # Entity classes
│       └── resources/
│           └── application.properties
├── Dockerfile                  # Multi-stage Docker build
├── pom.xml                     # Maven dependencies
└── README.md
```
