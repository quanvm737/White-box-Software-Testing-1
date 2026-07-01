package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * SWT302 – Lab: Statement & Branch Coverage
 *
 * Bộ test mẫu (5 test case đã cho):
 *   TC1 → Nhánh 1: trẻ em, là SV    → "30%"
 *   TC2 → Nhánh 2: trẻ em, không SV → "10%"
 *   TC3 → Nhánh 3: người cao tuổi   → "20%"
 *   TC4 → Nhánh 4: SV, mua nhiều    → "15%"
 *   TC5 → Nhánh 5: người thường     → "0%"
 *
 * Chạy test + xem JaCoCo : mvn test
 * Xem báo cáo coverage   : target/site/jacoco/index.html
 * Chạy Mutation Testing  : mvn test-compile org.pitest:pitest-maven:mutationCoverage
 * Xem báo cáo PiTest     : target/pit-reports/index.html
 */
class DiscountServiceTest {

    // ──────────────────────────────────────────────────────────
    // TC1 – Nhánh 1: age < 18, isStudent = true → "30%"
    // ──────────────────────────────────────────────────────────
    @Test
    void youngStudent_shouldGet30Percent() {
        // ARRANGE
        DiscountService svc = new DiscountService();
        int age = 15;
        boolean isStudent = true;
        double amount = 500_000;

        // ACT
        String result = svc.getDiscount(age, isStudent, amount);

        // ASSERT
        assertEquals("30%", result);
    }

    // ──────────────────────────────────────────────────────────
    // TC2 – Nhánh 2: age < 18, isStudent = false → "10%"
    // ──────────────────────────────────────────────────────────
    @Test
    void youngNonStudent_shouldGet10Percent() {
        DiscountService svc = new DiscountService();
        assertEquals("10%", svc.getDiscount(15, false, 500_000));
    }

    // ──────────────────────────────────────────────────────────
    // TC3 – Nhánh 3: age >= 60 → "20%"
    // ──────────────────────────────────────────────────────────
    @Test
    void senior_shouldGet20Percent() {
        DiscountService svc = new DiscountService();
        assertEquals("20%", svc.getDiscount(65, false, 200_000));
    }

    // ──────────────────────────────────────────────────────────
    // TC4 – Nhánh 4: totalAmount > 1_000_000 AND isStudent → "15%"
    // ──────────────────────────────────────────────────────────
    @Test
    void studentHighSpender_shouldGet15Percent() {
        DiscountService svc = new DiscountService();
        assertEquals("15%", svc.getDiscount(22, true, 1_500_000));
    }

    // ──────────────────────────────────────────────────────────
    // TC5 – Nhánh 5: không thoả điều kiện nào → "0%"
    // ──────────────────────────────────────────────────────────
    @Test
    void normalUser_shouldGetNoDiscount() {
        DiscountService svc = new DiscountService();
        assertEquals("0%", svc.getDiscount(30, false, 500_000));
    }

    // ══════════════════════════════════════════════════════════
    //  PHẦN BÀI LÀM – THÊM TEST CASE PHÍA DƯỚI (không xóa TC1–TC5)
    // ══════════════════════════════════════════════════════════

    // ──────────────────────────────────────────────────────────
    // TODO 01 – Tăng Branch Coverage
    // ──────────────────────────────────────────────────────────
    // Bước 1: Chạy lệnh  mvn test
    // Bước 2: Mở file    target/site/jacoco/index.html
    //         → Click vào DiscountService → xem từng dòng
    //         → Dòng ĐỎ  = chưa có test nào đi qua
    //         → Dòng VÀNG = đi qua nhưng thiếu nhánh true/false
    // Bước 3: Với mỗi nhánh bị đỏ/vàng, hỏi:
    //         "Tôi cần truyền giá trị gì để code chạy vào nhánh đó?"
    // Bước 4: Thêm @Test method mới, đặt tên rõ ràng, ví dụ:
    //         exactBoundary_1M_isStudent_shouldGet15Percent()
    // Mục tiêu: Branch Coverage ≥ 80%
    //
    // VÍ DỤ KHUNG TEST CASE:
    // @Test
    // void tenMoTaNhanhDuocTest() {
    //     DiscountService svc = new DiscountService();
    //     assertEquals("???", svc.getDiscount(???, ???, ???));
    // }

    // Test trường hợp: Tiền <= 1M (Biên) và là Sinh Viên -> Vế 1 sai -> Trả về 0%
    @Test
    void boundaryAmountExactly1M_andIsStudent_shouldGet0Percent() {
        DiscountService svc = new DiscountService();
        // age = 25 (hợp lệ), isStudent = true, amount = 1_000_000 (không lớn hơn 1M)
        assertEquals("0%", svc.getDiscount(25, true, 1_000_000));
    }

    // Test trường hợp: Tiền > 1M nhưng KHÔNG phải Sinh Viên -> Vế 2 sai -> Trả về 0%
    @Test
    void highSpender_butNotStudent_shouldGet0Percent() {
        DiscountService svc = new DiscountService();
        // age = 25 (hợp lệ), isStudent = false, amount = 1_500_000 (> 1M)
        assertEquals("0%", svc.getDiscount(25, false, 1_500_000));
    }

    // TODO 02 – Kiểm thử theo đường đi CFG (Path Coverage)
    // ──────────────────────────────────────────────────────────
    // Bước 1: Mở file cfg-tool.html bằng trình duyệt
    //         → Xem đồ thị CFG của hàm getDiscount()
    //         → Nhấn P1–P5 để highlight từng đường đi
    // Bước 2: Với mỗi đường đi Px chưa được test bởi TC1–TC5,
    //         xác định bộ đầu vào (age, isStudent, totalAmount)
    //         khiến code đi đúng đường đó
    // Bước 3: Thêm test case, đặt tên theo đường đi: path1_...()
    // Mục tiêu: Mỗi đường đi độc lập có ít nhất 1 test case
    // Đường đi P1: N0 → N1[T] → N2[T] → N3 ("30%") → N10
    // Điều kiện: age < 18 AND isStudent == true
    @Test
    void path1_under18_isStudent_shouldGet30Percent() {
        DiscountService svc = new DiscountService();
        // age = 17 (< 18), isStudent = true, totalAmount = 100_000
        assertEquals("30%", svc.getDiscount(17, true, 100_000));
    }

    // Đường đi P2: N0 → N1[T] → N2[F] → N4 ("10%") → N10
    // Điều kiện: age < 18 AND isStudent == false
    @Test
    void path2_under18_notStudent_shouldGet10Percent() {
        DiscountService svc = new DiscountService();
        // age = 16 (< 18), isStudent = false, totalAmount = 200_000
        assertEquals("10%", svc.getDiscount(16, false, 200_000));
    }

    // Đường đi P3: N0 → N1[F] → N5[T] → N6 ("20%") → N10
    // Điều kiện: age >= 60
    @Test
    void path3_seniorCitizen_shouldGet20Percent() {
        DiscountService svc = new DiscountService();
        // age = 62 (>= 60), isStudent = false, totalAmount = 500_000
        assertEquals("20%", svc.getDiscount(62, false, 500_000));
    }

    // Đường đi P4: N0 → N1[F] → N5[F] → N7[T] → N8 ("15%") → N10
    // Điều kiện: 18 <= age < 60 AND totalAmount > 1_000_000 AND isStudent == true
    @Test
    void path4_adultStudent_highSpender_shouldGet15Percent() {
        DiscountService svc = new DiscountService();
        // age = 20 (thỏa 18<=age<60), isStudent = true, totalAmount = 1_200_000 (> 1M)
        assertEquals("15%", svc.getDiscount(20, true, 1_200_000));
    }

    // Đường đi P5: N0 → N1[F] → N5[F] → N7[F] → N9 ("0%") → N10
    // Điều kiện: 18 <= age < 60 AND NOT (totalAmount > 1_000_000 AND isStudent)
    @Test
    void path5_normalAdult_noDiscount_shouldGet0Percent() {
        DiscountService svc = new DiscountService();
        // age = 25 (thỏa 18<=age<60), isStudent = false, totalAmount = 300_000
        assertEquals("0%", svc.getDiscount(25, false, 300_000));
    }

    // TODO 03 – MC/DC cho điều kiện kép
    // ──────────────────────────────────────────────────────────
    // Điều kiện cần kiểm thử: (totalAmount > 1_000_000) AND (isStudent)
    //
    // Bảng MC/DC (điền kết quả vào cột Kết quả trước khi code):
    //
    //  Test | totalAmount > 1M | isStudent | Kết quả (True/False)
    //  -----|-----------------|-----------|----------------------
    //  A    |      True        |   True    |
    //  B    |      True        |   False   |
    //  C    |      False       |   True    |
    //
    // Cặp chứng minh totalAmount ảnh hưởng độc lập: A và C
    // Cặp chứng minh isStudent ảnh hưởng độc lập:   A và B
    //
    // Thêm 3 @Test method tương ứng với A, B, C
    // Test A: totalAmount > 1M (True), isStudent (True)
    // Kết quả biểu thức: True -> Trả về "15%"
    @Test
    void mcdc_TestA_highAmount_andIsStudent_shouldGet15Percent() {
        DiscountService svc = new DiscountService();
        // age = 22 (Vượt qua bộ lọc tuổi < 18 và >= 60)
        // amount = 1_500_000 (> 1M), isStudent = true
        assertEquals("15%", svc.getDiscount(22, true, 1_500_000));
    }

    // Test B: totalAmount > 1M (True), isStudent (False)
    // Kết quả biểu thức: False -> Trả về "0%"
    @Test
    void mcdc_TestB_highAmount_butNotStudent_shouldGet0Percent() {
        DiscountService svc = new DiscountService();
        // age = 22 (Vượt qua bộ lọc tuổi < 18 và >= 60)
        // amount = 1_500_000 (> 1M), isStudent = false
        assertEquals("0%", svc.getDiscount(22, false, 1_500_000));
    }

    // Test C: totalAmount > 1M (False), isStudent (True)
    // Kết quả biểu thức: False -> Trả về "0%"
    @Test
    void mcdc_TestC_lowAmount_andIsStudent_shouldGet0Percent() {
        DiscountService svc = new DiscountService();
        // age = 22 (Vượt qua bộ lọc tuổi < 18 và >= 60)
        // amount = 500_000 (<= 1M), isStudent = true
        assertEquals("0%", svc.getDiscount(22, true, 500_000));
    }

    // TODO 04 – Kill Mutant (Mutation Testing)
    // ──────────────────────────────────────────────────────────
    // Bước 1: Chạy lệnh  mvn test-compile org.pitest:pitest-maven:mutationCoverage
    //         (chờ ~30–60 giây)
    // Bước 2: Mở file    target/pit-reports/index.html
    //         → Click vào DiscountService → xem từng mutant
    //         → KILLED   = test suite đã phát hiện → tốt ✓
    //         → SURVIVED = test suite bỏ sót → cần thêm test ✗
    // Bước 3: Với mutant SURVIVED, đọc mô tả thay đổi, ví dụ:
    //
    //   Mutant M1 – Conditional Boundary:
    //     Code gốc : totalAmount >  1_000_000
    //     Mutant   : totalAmount >= 1_000_000
    //     → Để kill: cần test với totalAmount = 1_000_000 (đúng boundary)
    //                và kiểm tra kết quả KHÁC nhau giữa > và >=
    //
    //   Mutant M2 – Negate Condition:
    //     Code gốc : isStudent == true
    //     Mutant   : isStudent == false
    //     → Để kill: cần test với isStudent = true VÀ isStudent = false
    //                ở cùng mức totalAmount, kết quả phải khác nhau
    //
    // Bước 4: Thêm test case nhắm đúng vào boundary/condition đó
    // Mục tiêu: Mutation Score ≥ 70%
    // Diệt Mutant M1 (Boundary): Thay đổi > thành >= tại mốc 1_000_000
    // Nếu Mutant đổi thành >=, giá trị 1M sẽ bị tính nhầm thành "15%".
    // Test case này sẽ ép Mutant lộ diện và bị KILLED

    // Diệt Mutant dòng 20 (age < 18 biến thành age <= 18)
    @Test
    void killMutant_ageExactly18_isStudent_shouldGetDiscountBasedOnAmount() {
        DiscountService svc = new DiscountService();
        int age = 18; // Điểm biên nhạy cảm của dòng 20
        boolean isStudent = true;
        double amount = 500_000; // Số tiền nhỏ (<= 1M)

        // Code gốc: 18 < 18 là FALSE -> Chạy xuống dưới -> Trả về "0%"
        // Mutant <=: 18 <= 18 là TRUE -> Lọt vào dòng 21 -> Trả về "30%" (Sẽ làm hỏng assert này và bị KILLED)
        String result = svc.getDiscount(age, isStudent, amount);

        assertEquals("0%", result);
    }

    // Diệt Mutant dòng 22 (age >= 60 biến thành age > 60)
    @Test
    void killMutant_ageExactly60_shouldGet20Percent() {
        DiscountService svc = new DiscountService();
        int age = 60; // Điểm biên nhạy cảm của dòng 22
        boolean isStudent = false;
        double amount = 200_000;

        // Code gốc: 60 >= 60 là TRUE -> Trả về "20%"
        // Mutant >:  60 > 60 là FALSE -> Trôi xuống dưới -> Trả về "0%" (Sẽ làm hỏng assert này và bị KILLED)
        String result = svc.getDiscount(age, isStudent, amount);

        assertEquals("20%", result);
    }
}
