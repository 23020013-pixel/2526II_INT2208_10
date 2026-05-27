
public class LoanApproval {

    public static String evaluateLoan(int age, double income, int creditScore, String employment) {
        if (age < 18 || age > 65) return "Invalid Input";
        if (income < 5.0 || income > 500.0) return "Invalid Input";
        if (creditScore < 300 || creditScore > 850) return "Invalid Input";
        if (employment == null || (!employment.equals("C") && !employment.equals("F"))) return "Invalid Input";

        String risk = (creditScore <= 500) ? "High" : (creditScore <= 700) ? "Medium" : "Low";

        if (risk.equals("High")) return "REJECT";

        if (income < 15.0) {
            if (risk.equals("Medium") || employment.equals("F")) return "REJECT";
            if (risk.equals("Low") && employment.equals("C")) return "MANUAL REVIEW";
        } else {
            if (employment.equals("C")) return "APPROVE";
            if (employment.equals("F")) return "MANUAL REVIEW";
        }
        
        return "UNKNOWN ERROR";
    }
}
