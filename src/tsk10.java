// Разработать программу, которая:
// 10) меняет местами первую букву со второй, третью с четвертой и т.д.

public class tsk10 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Белый кот!");
        for (int i = 0; i < s.length() - 1; i += 2) {
            char one = s.charAt(i); // текущий символ
            char two = s.charAt(i + 1); // следующий символ
            s.setCharAt(i, two);
            s.setCharAt(i + 1, one);
        }
        System.out.println(s);
    }
}