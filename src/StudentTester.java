public class StudentTester {
    public static void main(String[] args) {
        // Создаем нового студента
        Student student = new Student("Иван Петров");

        // Добавляем баллы за тесты
        student.addQuiz(85);
        student.addQuiz(92);
        student.addQuiz(78);
        student.addQuiz(95);

        // Выводим информацию о студенте
        System.out.println("Имя студента: " + student.getName());
        System.out.println("Общая сумма баллов: " + student.getTotalScore());
        System.out.println("Количество тестов: 4");
        System.out.println("Средний балл: " + student.getAverageScore());

        // Проверяем случай без тестов
        Student newStudent = new Student("Анна Сидорова");
        System.out.println("\nИмя студента: " + newStudent.getName());
        System.out.println("Общая сумма баллов: " + newStudent.getTotalScore());
        System.out.println("Средний балл: " + newStudent.getAverageScore());
    }
}