# SWT302 – Lab: Kiểm thử Hộp Trắng

## Cấu trúc project

```
discount-service/
├── pom.xml                          ← dependency JUnit 5 + JaCoCo + PiTest
├── HUONG_DAN.md                     ← file này
├── cfg-tool.html                    ← mở bằng trình duyệt, xem CFG + highlight đường đi
└── src/
    ├── main/java/com/example/
    │   └── DiscountService.java     ← code production cần test
    └── test/java/com/example/
        └── DiscountServiceTest.java ← test class – thêm test case vào đây
```

---

## Bước 1 – Yêu cầu cài đặt (thực hiện 1 lần)

| Công cụ | Phiên bản | Link tải |
|---------|-----------|----------|
| JDK | 17+ | https://adoptium.net/ |
| Maven | 3.9+ | https://maven.apache.org/download.cgi |
| IntelliJ IDEA Community | Mới nhất | https://www.jetbrains.com/idea/download/ |

> **JUnit 5, JaCoCo, PiTest không cần cài tay** – Maven tự tải khi chạy lệnh đầu tiên (cần internet).

---

## Bước 2 – Mở project trong IntelliJ IDEA

1. Giải nén file ZIP → được thư mục `discount-service/`
2. Mở IntelliJ IDEA → **File → Open** → chọn thư mục `discount-service/`
3. IntelliJ hỏi **"Load Maven Project"** → nhấn **Load** (hoặc nhấn biểu tượng 🐘 góc phải)
4. Đợi IntelliJ tải dependency lần đầu (cần internet, khoảng 1–2 phút)

---

## Bước 3 – Chạy JUnit 5 + xem JaCoCo

```bash
mvn test
```

**Kết quả nhận được:**
- Terminal: `Tests run: 5, Failures: 0` → BUILD SUCCESS
- Mở file: `target/site/jacoco/index.html` bằng trình duyệt
  - Dòng **xanh** = đã được thực thi
  - Dòng **đỏ** = chưa có test đi qua
  - Dòng **vàng** = đi qua một phần (thiếu nhánh true hoặc false)

---

## Bước 4 – Chạy PiTest Mutation Testing

```bash
mvn test-compile org.pitest:pitest-maven:mutationCoverage
```

> Lệnh này chạy lâu hơn `mvn test` (30–60 giây). Đợi đến khi thấy `BUILD SUCCESS`.

**Kết quả nhận được:**
- Mở file: `target/pit-reports/index.html` bằng trình duyệt

**Đọc báo cáo PiTest:**

| Màu | Ý nghĩa | Hành động |
|-----|---------|-----------|
| 🟢 **KILLED** | Test suite phát hiện được lỗi giả → tốt | Không cần làm gì |
| 🔴 **SURVIVED** | Test suite **bỏ sót** lỗi giả → cần fix | Viết thêm test case để kill mutant này |

**Mutation Score = Killed / Total** → mục tiêu ≥ 70%

---

## Bước 5 – Xem CFG

Mở file `cfg-tool.html` bằng trình duyệt (Chrome / Edge / Firefox):
- Xem đồ thị luồng điều khiển (CFG) của hàm `getDiscount()`
- Nhấn **P1–P5** để highlight từng đường đi trên đồ thị
- Xem tính toán Cyclomatic Complexity (CC = 5)

---

## Lộ trình hoàn thiện

| Nhiệm vụ | Lệnh / Tool | Mục tiêu |
|----------|-------------|----------|
| Thêm test case tăng Branch Coverage | `mvn test` → JaCoCo | ≥ 80% Branch Coverage |
| Kill mutant SURVIVED trong báo cáo PiTest | PiTest command | Mutation Score ≥ 70% |

---

## Ghi chú quan trọng

- **Không xóa** 5 test case mẫu – chỉ **thêm** test case mới phía dưới comment `TODO`
- Chạy `mvn clean test` nếu muốn xóa toàn bộ `target/` và build lại từ đầu
- Khi áp dụng cho dự án SWP391: thay `com.example` bằng package nhóm, `DiscountService` bằng class cần test
