// Разработать программу, которая:
// 11) меняет местами первую букву с последней, вторую с предпоследней и т.д.

public class tsk11 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Белый кот");
        for (int i = 0; i < s.length()/2; i++) {
            char one = s.charAt(i);
            char last = s.charAt(s.length() - 1 - i);
            s.setCharAt(i, last);
            s.setCharAt(s.length() - 1 - i, one);
        }
        System.out.println(s);
    }
}