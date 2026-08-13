# Bài tập lớn Điện toán đám mây - API Quản lý Sinh viên

Dự án backend REST API xây dựng theo chuẩn Cloud-native.
* **Công nghệ:** Java Spring Boot
* **Database:** PostgreSQL (host trên Supabase)

---

## 1. Hướng dẫn chạy dự án trên máy cá nhân (Local)

**Yêu cầu:** Máy tính đã cài đặt Java JDK (phiên bản 17 hoặc 21).

Mở Terminal (Command Prompt, PowerShell hoặc Terminal của VS Code/IntelliJ) tại thư mục chứa dự án này (`student-api`), sau đó gõ lệnh sau:

### Dành cho Windows:
```powershell
.\mvnw.cmd spring-boot:run
```

### Dành cho macOS / Linux:
```bash
./mvnw spring-boot:run
```

Sau khi chạy lệnh, máy chủ sẽ khởi động. Bạn có thể kiểm thử API tại địa chỉ: `http://localhost:8080`

---

## 2. Hướng dẫn đóng gói dự án (Build for Production)

Khi cần đem dự án này lên các máy chủ Cloud (như Render, EC2, VPS), bạn cần chạy lệnh build để đóng gói toàn bộ code thành một file `.jar` duy nhất:

### Dành cho Windows:
```powershell
.\mvnw.cmd clean package -DskipTests
```

Sau khi chạy xong, file thực thi sẽ nằm trong thư mục `target/`. Lệnh để chạy file `.jar` đó trên server là:
```bash
java -jar target/student-api-0.0.1-SNAPSHOT.jar
```

---

## 3. Tài liệu các Endpoint API (API Documentation)

### 3.1. Lấy danh sách toàn bộ sinh viên
* **Method:** `GET`
* **URL:** `/api/students`
* **Kết quả trả về (200 OK):**
```json
[
  {
    "id": 1,
    "fullName": "Nguyen Van A",
    "email": "nva@gmail.com",
    "major": "Khoa hoc may tinh",
    "gpa": 8.5
  }
]
```

### 3.2. Thêm mới sinh viên
* **Method:** `POST`
* **URL:** `/api/students`
* **Body (JSON):**
```json
{
  "fullName": "Tran Thi B",
  "email": "ttb@gmail.com",
  "major": "He thong thong tin",
  "gpa": 7.9
}
```

### 3.3. Lấy thông tin 1 sinh viên cụ thể
* **Method:** `GET`
* **URL:** `/api/students/{id}` (Ví dụ: `/api/students/1`)

### 3.4. Xóa một sinh viên
* **Method:** `DELETE`
* **URL:** `/api/students/{id}`
