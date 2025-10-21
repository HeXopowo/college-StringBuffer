// Разработать программу, которая:
// 3) удваивает каждое вхождение заданного символа x;

public class tsk3 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Уран очень вкусный");
        char x = 'у';
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == x) {
                s.insert(i + 1, x);
                i++;
            }
        }
        System.out.println("Новая строка: " + s);
    }
}