// Разработать программу, которая:
// 5) удаляет среднюю букву, если длина строки нечетная, и две средних, если длина строки четная;

public class tsk5 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Белый кот");
        if (s.length() % 2 == 0) {
            int mid = s.length() / 2;
            s.delete(mid - 1, mid + 1);
        } else {
            int mid = s.length() / 2;
            s.delete(mid, mid + 1);
        }
        System.out.println("Новая строка: " + s);
    }
}