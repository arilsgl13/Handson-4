/**
 * Hands-On Practice: Switch Statement
 *
 * LEARNING OBJECTIVES:
 * 1. Understand switch statement syntax
 * 2. Practice using switch with different data types
 * 3. Learn when to use switch vs if-else if
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Try different values to test all cases
 */

public class SwitchStatementPractice {
    public static void main(String[] args) {
        System.out.println("=== SWITCH STATEMENT EXERCISES ===\n");

        // TODO 1: Day of Week
        // Write a switch statement for day numbers (1-7):
        // 1: "Monday", 2: "Tuesday", 3: "Wednesday", 4: "Thursday"
        // 5: "Friday", 6: "Saturday", 7: "Sunday"
        // default: "Invalid day"
        int dayNumber = 3;
        String dayName;
        switch (dayNumber) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
        }
        System.out.println("Day " + dayNumber + ": " + dayName);

        // TODO 2: Grade to GPA
        // Write a switch statement for letter grades:
        // 'A': "4.0 GPA", 'B': "3.0 GPA", 'C': "2.0 GPA"
        // 'D': "1.0 GPA", 'F': "0.0 GPA"
        // default: "Invalid grade"
        char letterGrade = 'B';
        String gpaResult;
        switch (letterGrade) {
            case 'A':
                gpaResult = "4.0 GPA";
                break;
            case 'B':
                gpaResult = "3.0 GPA";
                break;
            case 'C':
                gpaResult = "2.0 GPA";
                break;
            case 'D':
                gpaResult = "1.0 GPA";
                break;
            case 'F':
                gpaResult = "0.0 GPA";
                break;
            default:
                gpaResult = "Invalid grade";
        }
        System.out.println("Grade " + letterGrade + ": " + gpaResult);

        // TODO 3: Month Days
        // Write a switch statement for months (1-12) showing number of days:
        // 1,3,5,7,8,10,12: "31 days"
        // 4,6,9,11: "30 days"
        // 2: "28 or 29 days"
        // default: "Invalid month"
        int month = 4;
        String monthDays;
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                monthDays = "31 days";
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                monthDays = "30 days";
                break;
            case 2:
                monthDays = "28 or 29 days";
                break;
            default:
                monthDays = "Invalid month";
        }
        System.out.println("Month " + month + ": " + monthDays);

        // TODO 4: Traffic Light Action
        // Write a switch statement for traffic light colors:
        // "red": "Stop and wait"
        // "yellow": "Prepare to stop"
        // "green": "Go safely"
        // default: "Invalid signal"
        String trafficLight = "yellow";
        String action;
        switch (trafficLight) {
            case "red":
                action = "Stop and wait";
                break;
            case "yellow":
                action = "Prepare to stop";
                break;
            case "green":
                action = "Go safely";
                break;
            default:
                action = "Invalid signal";
        }
        System.out.println("Traffic light " + trafficLight + ": " + action);

        // TODO 5: Calculator Operations
        // Write a switch statement for basic math operations:
        // '+': "Addition operation"
        // '-': "Subtraction operation"
        // '*': "Multiplication operation"
        // '/': "Division operation"
        // default: "Unknown operation"
        char operation = '*';
        String operationType;
        switch (operation) {
            case '+':
                operationType = "Addition operation";
                break;
            case '-':
                operationType = "Subtraction operation";
                break;
            case '*':
                operationType = "Multiplication operation";
                break;
            case '/':
                operationType = "Division operation";
                break;
            default:
                operationType = "Unknown operation";
        }
        System.out.println("Operation " + operation + ": " + operationType);

        // TODO 6: Season by Month
        // Write a switch statement grouping months into seasons:
        // 12,1,2: "Winter"
        // 3,4,5: "Spring"
        // 6,7,8: "Summer"
        // 9,10,11: "Fall"
        // default: "Invalid month"
        int seasonMonth = 7;
        String season;
        switch (seasonMonth) {
            case 12:
            case 1:
            case 2:
                season = "Winter";
                break;
            case 3:
            case 4:
            case 5:
                season = "Spring";
                break;
            case 6:
            case 7:
            case 8:
                season = "Summer";
                break;
            case 9:
            case 10:
            case 11:
                season = "Fall";
                break;
            default:
                season = "Invalid month";
        }
        System.out.println("Month " + seasonMonth + ": " + season);

        // TODO 7: Exam Grade Range
        // Write a switch statement for score ranges (use score/10):
        // 10,9: "Excellent"
        // 8: "Very good"
        // 7: "Good"
        // 6: "Satisfactory"
        // default: "Needs improvement"
        int examScore = 85; // Hint: use examScore/10 in switch
        String gradeRange;
        switch (examScore / 10) {
            case 10:
            case 9:
                gradeRange = "Excellent";
                break;
            case 8:
                gradeRange = "Very good";
                break;
            case 7:
                gradeRange = "Good";
                break;
            case 6:
                gradeRange = "Satisfactory";
                break;
            default:
                gradeRange = "Needs improvement";
        }
        System.out.println("Score " + examScore + ": " + gradeRange);

        // TODO 8: Browser Type
        // Write a switch statement for browser names:
        // "chrome": "Google Chrome browser"
        // "firefox": "Mozilla Firefox browser"
        // "safari": "Apple Safari browser"
        // "edge": "Microsoft Edge browser"
        // default: "Unknown browser"
        String browser = "chrome";
        String browserType;
        switch (browser) {
            case "chrome":
                browserType = "Google Chrome browser";
                break;
            case "firefox":
                browserType = "Mozilla Firefox browser";
                break;
            case "safari":
                browserType = "Apple Safari browser";
                break;
            case "edge":
                browserType = "Microsoft Edge browser";
                break;
            default:
                browserType = "Unknown browser";
        }
        System.out.println("Browser " + browser + ": " + browserType);

        // TODO 9: Priority Level
        // Write a switch statement for priority numbers:
        // 1: "Critical priority"
        // 2: "High priority"
        // 3: "Medium priority"
        // 4: "Low priority"
        // default: "Invalid priority"
        int priority = 2;
        String priorityLevel;
        switch (priority) {
            case 1:
                priorityLevel = "Critical priority";
                break;
            case 2:
                priorityLevel = "High priority";
                break;
            case 3:
                priorityLevel = "Medium priority";
                break;
            case 4:
                priorityLevel = "Low priority";
                break;
            default:
                priorityLevel = "Invalid priority";
        }
        System.out.println("Priority " + priority + ": " + priorityLevel);

        // TODO 10: File Extension
        // Write a switch statement for file extensions:
        // "jpg", "png", "gif": "Image file"
        // "mp4", "avi", "mkv": "Video file"
        // "txt", "doc", "pdf": "Document file"
        // default: "Unknown file type"
        String fileExtension = "png";
        String fileType;
        switch (fileExtension) {
            case "jpg":
            case "png":
            case "gif":
                fileType = "Image file";
                break;
            case "mp4":
            case "avi":
            case "mkv":
                fileType = "Video file";
                break;
            case "txt":
            case "doc":
            case "pdf":
                fileType = "Document file";
                break;
            default:
                fileType = "Unknown file type";
        }
        System.out.println("Extension " + fileExtension + ": " + fileType);
    }
}

/**
 * SYNTAX REMINDER:
 * ===============
 * switch (variable) {
 *     case value1:
 *         // code for value1
 *         break;
 *     case value2:
 *         // code for value2
 *         break;
 *     default:
 *         // code for default case
 * }
 *
 * KEY POINTS:
 * - Use break; to prevent fall-through
 * - default case is optional but recommended
 * - Switch works with: int, char, String, enum
 * - Multiple cases can share the same code block
 * - Cases must be constant values (not variables)
 */