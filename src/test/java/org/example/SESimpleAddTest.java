package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SESimpleAddTest {

    // ==========================================
    // 1. UNIT TESTING EXAMPLES
    // Menguji setiap fungsi matematika secara terisolasi
    // ==========================================

    @Test
    public void testAdd() {
        // Menguji apakah 2 + 3 menghasilkan 5
        assertEquals(5, SESimpleAdd.add(2, 3), "Fungsi penjumlahan harusnya menghasilkan 5");
        // Menguji angka negatif
        assertEquals(-1, SESimpleAdd.add(2, -3));
    }

    @Test
    public void testMultiply() {
        // Menguji apakah 4 * 3 menghasilkan 12
        assertEquals(12, SESimpleAdd.multiply(4, 3));
        // Menguji perkalian dengan nol
        assertEquals(0, SESimpleAdd.multiply(5, 0));
    }

    @Test
    public void testSubtract() {
        // Menguji apakah 10 - 4 menghasilkan 6
        assertEquals(6, SESimpleAdd.subtract(10, 4));
    }

    // ==========================================
    // 2. INTEGRATION TESTING EXAMPLES
    // Menguji integrasi antara parsing String dan operasi logika penjumlahan di dalamnya
    // ==========================================

    @Test
    public void testAddString_SuccessIntegration() {
        SESimpleAdd app = new SESimpleAdd();
        // Menguji apakah integrasi sistem mengubah String "10" dan "20" lalu menjumlahkannya menjadi 30 berhasil
        assertEquals(30, app.AddString("10", "20"));
    }

    @Test
    public void testAddString_FailedIntegration() {
        SESimpleAdd app = new SESimpleAdd();
        // Menguji skenario ketika integrasi gagal karena format string bukan angka (melempar NumberFormatException)
        assertThrows(NumberFormatException.class, () -> {
            app.AddString("sepuluh", "20");
        }, "Harusnya melemparkan NumberFormatException karena kata 'sepuluh' tidak bisa diubah jadi int");
    }
}