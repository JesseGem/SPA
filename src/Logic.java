public class Logic {
    
    // Method to analyze student performance
    public String analyzePerformance(double grades, double attendance) {
        if (grades >= 90 && attendance >= 90) {
            return "Excellent";
        } else if (grades >= 75 && attendance >= 75) {
            return "Good";
        } else if (grades >= 50 && attendance >= 50) {
            return "Average";
        } else {
            return "Poor";
        }
    }
}
