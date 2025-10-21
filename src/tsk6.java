// Разработать программу, которая:
// 6) удаляет все символы х;

public class tsk6 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Белый кот бежит");
        char x = 'е';
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == x) {
                s.deleteCharAt(i);
                i++;
            }
        }
        System.out.println("Новая строка: " + s);
    }
}