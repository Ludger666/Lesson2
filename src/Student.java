public class Student {
    public String name = "";
    public int age = 0;
    private int grades[] = new int[30];
    private int gradeSum = 0;
    private int gradeCount = 0;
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
        return (double) gradeSum / gradeCount;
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
            if (max < grades[i]) {
                max = grades[i];
            }
        }
        return max;
    }

    public int getMinGrade() {
        if (gradeCount == 0){
            return 0;
        }

        int min = grades[0];

        for (int i = 1; i < gradeCount; i++)
        {
            if (min > grades[i]) {
                min = grades[i];
            }
        }
        return min;
    }

    public String getPerformance() {
        if (gradeCount == 0) {
            return "Нет данных";
        }

        double average = getAverage();

        if (average >= 4.5) {
            return "Успеваемость отличная";
        }

        else if (average >= 3.5) {
            return "Успеваемость хорошая";
        }

        else if (average >= 3.0) {
            return "Успеваемость удовлетворительная";
        }

        else {
            return "Успеваемость неудовлетворительная";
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

    public int countGrade(int grade) {
        int count = 0;
        for (int i = 0; i < gradeCount; i++) {
            if (grade == grades[i]) {
                count += 1;
            }
        }
        return count;
    }

    public int findGrade(int grade) {
        for (int i = 0; i < gradeCount; i++) {
            if (grade == grades[i]) {
                return i;
            }
        }
        return -1;
    }

    public boolean changeGrade(int index, int newGrade) {
        if (index < gradeCount && index >= 0 && newGrade <= 5 && newGrade >= 2) {
            gradeSum -= grades[index];
            grades[index] = newGrade;
            gradeSum += newGrade;
            return true;
        }
        else {
            return false;
        }
    }

    public boolean deleteGrade(int index) {
        if (index < gradeCount && index >= 0) {
            gradeSum -= grades[index];
            for (int i = index; i < gradeCount - 1; i++) {
                grades[i] = grades[i + 1];
            }
            gradeCount -= 1;
            grades[gradeCount] = 0;
            return true;
        }
        else {
            return false;
        }
    }

    public void sortAscending() {
        for (int i = 0; i < gradeCount - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < gradeCount - 1 - i; j++) {
                if (grades[j] > grades[j + 1]) {
                        swapped = true;
                        int temp = grades[j];
                        grades[j] = grades[j + 1];
                        grades[j + 1] = temp;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public void sortDescending() {
        for (int i = 0; i < gradeCount - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < gradeCount - 1 - i; j++) {
                if (grades[j] < grades[j + 1]) {
                    swapped = true;
                    int temp = grades[j];
                    grades[j] = grades[j + 1];
                    grades[j + 1] = temp;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public int getAvailableSlots() {
        return grades.length - gradeCount;
    }

}
