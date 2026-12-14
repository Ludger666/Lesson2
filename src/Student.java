public class Student {
    public String name = "";
    public int age = 0;
    public int amount = 0;
    private int grades[] = new int[30];
    private int gradeSum = 0;
    private int gradeCount = 0;
    private int maxGrade = 0;
    private int minGrade = 0;
    public static String universityName = "UUST";

    public boolean addGrade(int grade) {
        if (grade >= 2 && grade <= 5 && gradeCount < grades.length) {
            grades[gradeCount] = grade;
            gradeCount += 1;
            gradeSum += grade;

            return true;
        }
        else {
            return false;
        }
    }
    public double getAverage() {
        if (gradeCount == 0) {
            return 0.0;
        }
        return gradeSum / gradeCount;
    }

    public void showAllGrades() {
        System.out.println("Ваши оценки: ");
        for (int i = 0; i < gradeCount; i++) {
            System.out.print(grades[i] + " ");
        }
        System.out.println();
    }

    public void showInfo() {
        System.out.println("Имя: " + name + "\n" + "Возраст: " + age + "\n" + "ВУЗ: " + universityName + "\n" + "Средний балл: " + getAverage() + "\n");
    }

    public int getMaxGrade() {
        if (gradeCount == 0){
            return 0;
        }

        int max = grades[0];

        for (int i = 1; i < gradeCount; i++)
        {
            if (max > grades[i]) {
                continue;
            }
            else {
                max = grades[i];
            }
        }
        return maxGrade = max;
    }

    public int getMinGrade() {
        if (gradeCount == 0){
            return 0;
        }

        int min = grades[0];

        for (int i = 1; i < gradeCount; i++)
        {
            if (min < grades[i]) {
                continue;
            }
            else {
                min = grades[i];
            }
        }
        return minGrade = min;
    }

    public String getPerformance() {
        double average = getAverage();
        if (average >= 4.5 && average <= 5.0) {
            return "Успеваемость отличная";
        }

        else if (average >= 3.5 && average <= 4.49) {
            return "Успеваемость хорошая";
        }

        else if (average >= 3.0 && average <= 3.49) {
            return "Успеваемость удовлетворительная";
        }

        else if (average < 3.0) {
            return "Успеваемость неудовлетворительная";
        }
        else {
            return "Нет данных";
        }
    }

    public void showStatistics() {
        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age);

        System.out.print("Все оценки: ");
        showAllGrades();

        System.out.println("Количество оценок: " + gradeCount);
        System.out.println("Сумма оценок: " + gradeSum);
        System.out.println("Средний балл: " + getAverage());
        System.out.println("Максимальная оценка: " + getMaxGrade());
        System.out.println("Минимальная оценка: " + getMinGrade());
        System.out.println("Успеваемость: " + getPerformance());
    }

    public void resetGrades() {
        for (int i = 0; i < gradeCount; i++) {
            grades[i] = 0;
        }
        gradeSum = 0;
        gradeCount = 0;
        System.out.println("Оценки обнулены успешно!");
    }

    public void showUniversity() {
        System.out.println(universityName);
    }
}
