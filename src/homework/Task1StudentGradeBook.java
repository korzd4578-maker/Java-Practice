package Homework;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task1StudentGradeBook {
    public static void main(String[] args) {
        StudentGradeBook book = new StudentGradeBook("Олександр Коваленко");
        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        if (!book.setGrade("Java", 120)) {
            System.out.println("Відхилено некоректну оцінку: Java -> 120");
        }

        System.out.printf("Середній бал: %.2f%n", book.getAverageGrade());
        System.out.println("Найкращий предмет: " + book.getBestSubject());
        System.out.println("Оцінка з \"Англійська\" (getOrDefault): " + book.getGrade("Англійська"));

        int removed = book.removeFailingSubjects(60);
        System.out.println("Видалено предметів: " + removed);
        System.out.printf("Новий середній бал: %.2f%n", book.getAverageGrade());

        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        System.out.println("Розмір copy після clear(): " + copy.size() + " | Розмір у журналі: " + book.getGradesCopy().size());
    }
}

class StudentGradeBook {
    private String studentName;
    private HashMap<String, Integer> grades = new HashMap<>();

    public StudentGradeBook(String studentName) {
        this.studentName = studentName;
    }

    public boolean setGrade(String subject, int score) {
        if (subject == null || subject.trim().isEmpty() || score < 0 || score > 100) {
            return false;
        }
        grades.put(subject, score);
        return true;
    }

    public int getGrade(String subject) {
        return grades.getOrDefault(subject, 0);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) return 0.0;
        int sum = 0;
        for (int score : grades.values()) {
            sum += score;
        }
        return (double) sum / grades.size();
    }

    public String getBestSubject() {
        if (grades.isEmpty()) return "Немає";
        String best = "";
        int max = -1;
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                best = entry.getKey() + " (" + max + ")";
            }
        }
        return best;
    }

    public int removeFailingSubjects(int minPassScore) {
        int count = 0;
        Iterator<Map.Entry<String, Integer>> it = grades.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() < minPassScore) {
                it.remove();
                count++;
            }
        }
        return count;
    }

    public HashMap<String, Integer> getGradesCopy() {
        return new HashMap<>(grades);
    }
}
