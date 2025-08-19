package DiabetesManagement;
class DiabetesAnalyzer {
    public static String analyzeSugarLevel(double bsl) {
        if (bsl < 100) {
            return "Hypoglycemia (Low Blood Sugar)";
        } else if (bsl > 180) {
            return "Hyperglycemia (High Blood Sugar)";
        } else {
            return "Normal Blood Sugar Level";
        }
    }
}