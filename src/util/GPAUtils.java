package util;

import entities.Enrollment;

public class GPAUtils {
    
    public static double calculateGPA(Enrollment[] enrollments, int count) {
        if (count == 0) {
            return 0.0;
        }

        double totalPoints = 0;
        int totalCredits = 0;

        for (int i = 0; i < count; i++) {
            // We only calculate GPA for graded courses
            if (enrollments[i].getGrade() != null && enrollments[i].getGrade() != enums.Grade.NA) {
                double gradeValue = enrollments[i].getGrade().getNumericValue();
                int credits = enrollments[i].getCourse().getCredits();

                totalPoints += gradeValue * credits;
                totalCredits += credits;
            }
        }

        if (totalCredits == 0) {
            return 0.0;
        }

        return totalPoints / totalCredits;
    }
}
