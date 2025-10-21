// Разработать программу, которая
// 1) вставляет в строку символ x после каждого вхождения символа y

public class tsk1 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Уран очень вкусный");
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'у' || s.charAt(i) == 'У') {
                s.insert(i+1, 'x');
                i++;
            }
        }
        System.out.println("Новая строка: " + s);
    }
}