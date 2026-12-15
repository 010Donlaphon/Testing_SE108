import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class GradeCalculatorTest {

    // 1. ทดสอบกรณีคะแนนถูกต้อง (0, 49, 50, 59, 60, 69, 70, 79, 80, 100)
    @ParameterizedTest
    @CsvSource({
        "0, F",
        "49, F",
        "50, D",
        "59, D",
        "60, C",
        "69, C",
        "70, B",
        "79, B",
        "80, A",
        "100, A"
    })
    void testValidGrades(int score, String expectedGrade) {
        GradeCalculator calculator = new GradeCalculator();
        String actualGrade = calculator.calculateGrade(score);
        
        // ตรวจว่าเกรดที่คาดหวัง ตรงกับเกรดที่ได้จริงหรือไม่
        assertEquals(expectedGrade, actualGrade);
    }

    // 2. ทดสอบกรณีคะแนนผิดปกติ (-1, 101)
    @ParameterizedTest
    @ValueSource(ints = {-1, 101}) // หรือใช้ @CsvSource({"-1", "101"}) ก็ได้เช่นกัน
    void testInvalidScoresThrowException(int invalidScore) {
        GradeCalculator calculator = new GradeCalculator();

        // ตรวจว่าเมื่อเรียก calculateGrade ด้วยคะแนนที่ผิด จะต้องโยน IllegalArgumentException ออกมา
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateGrade(invalidScore);
        });
    }
}