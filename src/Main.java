public class Main {
    public static void main(String[] args) {

        int examScore = 82;
        int homeworkScore = 90;
        String finalGrade = "";

        double averageScore = (examScore + homeworkScore) / 2.0;
        System.out.println("Average Score: " + averageScore);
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

        switch (finalGrade) {
            case "A":
                System.out.println(" Excellent work! Keep it up.");
                break;
            case "B":
            case "C":
                System.out.println(" Well done! Great effort.");
                break;
            case "D":
                System.out.println(" You passed, but there is room for improvement.");
                break;
            case "F":
                System.out.println(" Failed. Please see the teacher for extra help.");
                break;
            default:
                System.out.println(" Invalid Grade.");
        }
    }
}
