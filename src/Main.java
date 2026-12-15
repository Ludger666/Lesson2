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
        System.out.println("Выберите действие: ");
        System.out.println("1 - Добавить оценки");
        System.out.println("2 - Посмотреть средний балл");
        System.out.println("3 - Посмотреть статистику");
        System.out.println("4 - Посмотреть карточку студента");
        System.out.println("5 - Информация об университете");
        System.out.println("6 - Сбросить оценки");
        System.out.println("7 - Количество определенных оценок");
        System.out.println("8 - Найти определенную оценку");
        System.out.println("9 - Изменить оценку");
        System.out.println("10 - Удалить оценку");
        System.out.println("11 - Сортировать по возрастанию");
        System.out.println("12 - Сортировать по убыванию");
        System.out.println("0 - Выход");

        choice = scan.nextInt();
        if (choice == 1) {
            System.out.print("Введите количество оценок: ");
            int amount = scan.nextInt();
            if (amount > 0 && amount <= student.getAvailableSlots()) {
                for (int i = 0; i < amount; i++) {
                    System.out.print("Введите оценку: ");
                    int grade = scan.nextInt();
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
            else {
                System.out.print("Некорректное количество оценок! Попробуйте снова");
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
            System.out.println("Введите искомую оценку, кол-во которых нужно найти: ");
            int grade = scan.nextInt();
            int count = student.countGrade(grade);

            if (count == 0) {
                System.out.println("Таких оценок нет...");
            }
            else{
                System.out.println("Количество искомых оценок: " + count);
            }
        }

        if (choice == 8) {
            System.out.println("Введите искомую оценку: ");
            int grade = scan.nextInt();
            int foundIndex = student.findGrade(grade);

            if (foundIndex > -1) {
                System.out.println("Искомая оценка найдена, её индекс: " + foundIndex);
            }
            else {
                System.out.println("Искомая оценка не найдена!");
            }
        }

        if (choice == 9) {
            System.out.println("Введите индекс оценки: ");
            int index = scan.nextInt();
            System.out.println("Введите новую оценку: ");
            int newGrade = scan.nextInt();
            boolean isGood = student.changeGrade(index, newGrade);
            if (!isGood) {
                System.out.println("Ошибка! Неверный индекс или недопустимая оценка!");
            }
            else {
                student.showAllGrades();
                System.out.println("Средний балл: " + student.getAverage());
            }
        }

        if (choice == 10) {
            System.out.println("Введите индекс оценки для удаления: ");
            int index = scan.nextInt();
            boolean deletedGrade = student.deleteGrade(index);

            if (!deletedGrade) {
                System.out.println("Ошибка! Неверный индекс!");
            }
            else {
                student.showAllGrades();
                System.out.println("Средний балл: " + student.getAverage());
            }
        }
        if (choice == 11) {
            student.sortAscending();
            student.showAllGrades();
        }

        if (choice == 12) {
            student.sortDescending();
            student.showAllGrades();
        }

        if (choice == 0) {
            System.out.println("До свидания!");
            break;
        }
    }
    scan.close();
}
