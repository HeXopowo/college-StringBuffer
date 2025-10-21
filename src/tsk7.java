// Разработать программу, которая:
// 7) удаляет из строки все цифры

public class tsk7 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("1Белый 2кот 3бежит");
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                s.deleteCharAt(i);
                i++;
            }
        }
        System.out.println("Новая строка: " + s);
    }
}