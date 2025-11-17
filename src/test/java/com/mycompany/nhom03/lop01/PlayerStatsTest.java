package com.mycompany.nhom03.lop01;

import com.mycompany.nhom03.lop01.PlayerStats.State;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;


public class PlayerStatsTest {

    private static final double EPS = 1e-6;
    private PlayerStats p;   // nhân vật mặc định dùng cho phần lớn test

    // Chỉ in log để thầy dễ xem, không làm gì thêm
    @BeforeClass
    public static void beforeAll() {
        System.out.println("=== START PlayerStats JUnit tests ===");
    }

    @AfterClass
    public static void afterAll() {
        System.out.println("=== END PlayerStats JUnit tests ===");
    }

    @Before
    public void setUp() {
        // name, level, maxHp, maxEnergy, vip
        p = new PlayerStats("Alice", 10, 100.0, 50, false);
    }

    @After
    public void tearDown() {
        p = null;
    }

    // ===================== Constructors =====================

    // testTC01: tạo nhân vật với maxHp = 0 -> phải báo lỗi
    @Test(expected = IllegalArgumentException.class)
    public void testTC01() {
        new PlayerStats("Bob", 1, 0.0, 10, false);
    }

    // testTC02: tạo nhân vật hợp lệ, kiểm tra giá trị ban đầu
    @Test
    public void testTC02() {
        PlayerStats s = new PlayerStats("Bob", 5, 120.0, 20, true);
        assertEquals(120.0, s.getHp(), EPS);
        assertEquals(20, s.getEnergy());
        assertTrue(s.isVip());
    }

    // ===================== Getters / Setters =====================

    // testTC03: theo bảng excel mong đợi giữ nguyên "  Bob  " -> test này CỐ Ý FAIL
    @Test
    public void testTC03() {
        p.setName("  Bob  ");
        // thực tế getName() sẽ trả về "Bob", nên dòng dưới sẽ làm test FAIL
        assertEquals("  Bob  ", p.getName());
    }

    // testTC04: setLevel(0) không hợp lệ -> phải báo lỗi
    @Test(expected = IllegalArgumentException.class)
    public void testTC04() {
        p.setLevel(0);
    }

    // ===================== Method A – takeDamage =====================

    // testTC05: đánh quá nhiều, máu về 0 và state chuyển sang DEAD
    @Test
    public void testTC05() {
        p.takeDamage(200.0);
        assertEquals(0.0, p.getHp(), EPS);
        assertEquals(State.DEAD, p.getState());
    }

    // testTC06: bảng excel mong đợi heal sau khi chết sẽ lên 50 -> CỐ Ý FAIL
    @Test
    public void testTC06() {
        p.takeDamage(200.0);   // chết, hp = 0, state = DEAD
        p.heal(50.0);          // code hiện tại không cho hồi
        // mong đợi sai theo bảng testcase để tạo test FAIL
        assertEquals(50.0, p.getHp(), EPS);
    }

    // ===================== Method B – calcAttack / consumeEnergy =====================

    // testTC07: tính damage khi level = 10, base = 100, non-VIP
    @Test
    public void testTC07() {
        double damage = p.calcAttack(100.0);
        assertEquals(150.0, damage, EPS);
    }

    // testTC08: tiêu hao năng lượng lớn hơn energy -> phải báo lỗi
    @Test(expected = IllegalStateException.class)
    public void testTC08() {
        p.consumeEnergy(100);  // energy đang = 50
    }

    // ===================== Method C – canEnterDungeon (Condition) =====================

    // testTC09: bảng excel ghi "Không được vào dungeon" -> ta mong đợi FALSE (CỐ Ý FAIL)
    @Test
    public void testTC09() {
        // điều kiện thực tế: level 10, reqLevel 8, state ACTIVE -> hàm trả về TRUE
        // nhưng ở đây cố tình kiểm tra FALSE để test này Fail đúng như bảng
        assertFalse(p.canEnterDungeon(8, 5));
    }

    // testTC10: trường hợp VIP, party đủ -> được vào dungeon
    @Test
    public void testTC10() {
        PlayerStats vip = new PlayerStats("Vip", 5, 100.0, 0, true);
        assertTrue(vip.canEnterDungeon(12, 10));
    }

    // ===================== "Parameterized" – calcAttack =====================
    // (Ở đây mình viết 2 test riêng, mỗi test dùng một bộ data giống như dòng Parameterized trong excel)

    // testTC11: base = 100, level = 1, non-VIP, expected cố ý sai (~120) -> FAIL
    @Test
    public void testTC11() {
        p.setLevel(1);
        double actual = p.calcAttack(100.0); // thực tế ≈ 105
        double expected = 120.0;             // mong đợi sai để test FAIL
        assertEquals(expected, actual, EPS);
    }

    // testTC12: base = 80, level = 5, VIP, expected cố ý sai (~90) -> FAIL
    @Test
    public void testTC12() {
        PlayerStats vip = new PlayerStats("Bob", 5, 100.0, 0, true);
        double actual = vip.calcAttack(80.0); // thực tế ≈ 110
        double expected = 90.0;               // mong đợi sai để test FAIL
        assertEquals(expected, actual, EPS);
    }
}
