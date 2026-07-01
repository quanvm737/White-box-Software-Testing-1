package com.example;

/**
 * SWT302 – Tuần 5: Kiểm thử Hộp Trắng
 *
 * Lớp tính mức giảm giá – dùng cho lab
 *
 * CFG có 7 nhánh:
 *   Nhánh 1: age < 18  AND  isStudent == true   → "30%"
 *   Nhánh 2: age < 18  AND  isStudent == false  → "10%"
 *   Nhánh 3: age >= 60                          → "20%"
 *   Nhánh 4: totalAmount > 1_000_000 AND isStudent → "15%"
 *   Nhánh 5: không thoả điều kiện nào           → "0%"
 *
 * Branch Coverage 100% cần tối thiểu 5 test case (1 per branch).
 */
public class DiscountService {

    public String getDiscount(int age, boolean isStudent, double totalAmount) {
        if (age < 18) {
            return isStudent ? "30%" : "10%";
        } else if (age >= 60) {
            return "20%";
        } else if (totalAmount > 1_000_000 && isStudent) {
            return "15%";
        }
        return "0%";
    }
}
