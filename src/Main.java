public static void main(String[] args) {
    Student student = new Student();
    Scanner scan = new Scanner(System.in);
    int choice = 0;

    System.out.print("Введите имя студента: ");
    student.name = scan.nextLine();
    System.out.print("Введите возраст студента: ");
    student.age = scan.nextInt();
    scan.nextLine();
    while (true) {
        System.out.print("Выберите действие: \n 1 - Добавить оценки \n 2 - Посмотреть средний балл \n 3 - Посмотреть статистику \n 4 - Информация о студенте \n 5 - Информация об университете \n 6 - Сбросить Оценки \n 7 - Выход \n Ввод: ");
        choice = scan.nextInt();
        if (choice == 1) {
            System.out.print("Введите количество оценок: ");
            int amount = scan.nextInt();
            student.amount = amount;

            if (amount == 1) {
                System.out.print("Введите оценку: ");
                int grade = scan.nextInt();
                if (student.addGrade(grade)) {
                    System.out.println("Оценка " + grade + " добавлена!");
                }
                else {
                    System.out.println("Некорректная оценка! Попробуйте снова");
                }
            }
            else {
                for (int i = 0; i < amount; i++) {
                    int grade = 0;
                    System.out.print("Введите оценку: ");
                    grade = scan.nextInt();
                    if (student.addGrade(grade)){
                        System.out.println("Оценка " + grade + " добавлена!");
                    }
                    else {
                        i--;
                        System.out.print("Некорректная оценка! Попробуйте снова");
                    }
                }
                student.showAllGrades();
            }

        }

        if (choice == 2) {
            System.out.println("Средний балл: " + student.getAverage());
        }

        if (choice == 3) {
            student.showStatistics();
        }

        if (choice == 4) {
            student.showInfo();
        }

        if (choice == 5) {
            student.showUniversity();
        }

        if (choice == 6) {
            student.resetGrades();
        }

        if (choice == 7) {
            System.out.println("До свидания!");
            break;
        }
    }
    scan.close();
}
