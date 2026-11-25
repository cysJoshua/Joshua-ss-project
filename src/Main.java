public class Main {
    public static void main(String[] args) {

        // Step 1: Using variables, values, and assignment operators
        int examScore = 82;
        int homeworkScore = 90;
        String finalGrade = "";

        // Step 2: Applying arithmetic operators to find the average
        // Note: Using double prevents integer division issues
        double averageScore = (examScore + homeworkScore) / 2.0;
        System.out.println("Average Score: " + averageScore); // Results in 86.0

        // Step 3: Combining conditions using if-else and Logical Operators (&&)
        if (averageScore >= 90 && averageScore <= 100) {
            finalGrade = "A";
        } else if (averageScore >= 80 && averageScore < 90) {
            finalGrade = "B";
        } else if (averageScore >= 70 && averageScore < 80) {
            finalGrade = "C";
        } else if (averageScore >= 50 && averageScore < 70) {
            finalGrade = "D";
        } else {
            finalGrade = "F";
        }

        System.out.println("Final Grade Letter: " + finalGrade);

        // Step 4: Using switch for exact matching to give custom feedback
        switch (finalGrade) {
            case "A":
                System.out.println("🌟 Excellent work! Keep it up.");
                break;
            case "B":
            case "C":
                System.out.println("👍 Well done! Great effort.");
                break;
            case "D":
                System.out.println("📚 You passed, but there is room for improvement.");
                break;
            case "F":
                System.out.println("❌ Failed. Please see the teacher for extra help.");
                break;
            default:
                System.out.println("⚠️ Invalid Grade.");
        }
    }
}
