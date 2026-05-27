
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class LoanApprovalTest {

    @ParameterizedTest(name = "{index} => {0}: age={1}, income={2}, score={3}, emp={4} -> {5}")
    @CsvSource({
            // Nhóm 1: Invalid Inputs
            "TC_INV_01, 17, 257.0, 600, C, Invalid Input",
            "TC_INV_02, 66, 257.0, 600, C, Invalid Input",
            "TC_INV_03, 36, 4.9,   600, C, Invalid Input",
            "TC_INV_04, 36, 500.1, 600, C, Invalid Input",
            "TC_INV_05, 36, 257.0, 299, C, Invalid Input",
            "TC_INV_06, 36, 257.0, 851, C, Invalid Input",
            "TC_INV_07, 36, 257.0, 600, X, Invalid Input",

            // Nhóm 2: Logic Nghiệp vụ (Valid Rules)
            "TC_VAL_01, 18, 10.0,  300, C, REJECT",
            "TC_VAL_02, 65, 257.0, 500, F, REJECT",
            "TC_VAL_03, 19, 5.0,   501, C, REJECT",
            "TC_VAL_04, 64, 14.9,  700, F, REJECT",
            "TC_VAL_05, 36, 14.8,  701, F, REJECT",
            "TC_VAL_06, 36, 5.1,   850, C, MANUAL REVIEW",
            "TC_VAL_07, 36, 15.0,  502, C, APPROVE",
            "TC_VAL_08, 36, 500.0, 849, C, APPROVE",
            "TC_VAL_09, 36, 15.1,  699, F, MANUAL REVIEW",
            "TC_VAL_10, 36, 499.9, 775, F, MANUAL REVIEW"
    })
    void testEvaluateLoan(String testId, int age, double income, int creditScore, String employment, String expected) {
        String actual = LoanApproval.evaluateLoan(age, income, creditScore, employment);
        assertEquals(expected, actual, "Test Failed at: " + testId);
    }
}