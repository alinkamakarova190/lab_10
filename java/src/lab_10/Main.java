package lab_10;

import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Университетская информационная система ===\n");
        Faculty fkn = new Faculty("ФКН");
        Institute toizi = new Institute("ТОиЗИ", "ауд. 297");
        Institute is = new Institute("ИС", "ауд. 387");
        Institute tst = new Institute("ЦТ", "ауд. 311п");
        Institute itu = new Institute("ИТУ", "ауд. 312п");
        Institute piit = new Institute("ПиИТ", "ауд. 380");
        Institute cis = new Institute("ЦИС", "ауд. 291");

        fkn.setInstitutes(new Institute[]{toizi, is, tst, itu, piit, cis});
        Dean dean = new Dean(1001, "Крыловецкий А. А.", "akryl@cs.vsu.ru");
        fkn.setDean(dean);

        ResearchAssociate emp1 = new ResearchAssociate(1234, "Махортов С.Д.", "Математические основы искусственного интеллекта");
        ResearchAssociate emp2 = new ResearchAssociate(1235, "Самойлов Н.К.", "Реализация расширений для языка MongoQL");
        ResearchAssociate emp3 = new ResearchAssociate(1236, "Михайлов Е.М.", "Система управления требованиями пользователей (CRM)");
        piit.setEmployees(new ResearchAssociate[]{emp1, emp2, emp3});

        Lecturer lecturer = new Lecturer(2001, "Малыхин А. Ю.", "malylkin@cs.vsu.ru", "Информационные системы и технологии");
        Course course = new Course(101, "Проектирование и архитектура программных систем", 2.0f);
        Project project = new Project("ПиАПС", new Date(), new Date());
        Participation participation = new Participation(20);
        Student student = new Student("Макарова А.А.");

        Institute[] fkn_institutes = fkn.getInstitutes();
        System.out.println("Кафедры на факультете " + fkn.getName() + ":\n");
        for (int i = 0; i < fkn_institutes.length; i++) {
            System.out.println(fkn_institutes[i].getName());
        }

        System.out.println("\n");
        ResearchAssociate[] isEmployees = piit.getEmployees();
        System.out.println("Сотрудники кафедры " + piit.getName() + ":\n");
        for (int i = 0; i < isEmployees.length; i++) {
            System.out.println(isEmployees[i].getName());
        }

        System.out.println("\n--- Дополнительная информация ---");
        System.out.println("Декан факультета: " + fkn.getDean().getName());
        System.out.println("Преподаватель: " + lecturer.getName() + " (" + lecturer.getFieldOfStudy() + ")");
        System.out.println("Курс: " + course.getName() + " (ID=" + course.getId() + ", " + course.getHours() + " ч/нед)");
        System.out.println("Проект: " + project.getName());
        System.out.println("Участие в проекте: " + participation.getHours() + " часов");
        System.out.println("Студент: " + student.getName());
        System.out.println("Всего сотрудников (counter): " + Employee.getCounter());
    }
}