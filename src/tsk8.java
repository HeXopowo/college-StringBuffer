// Разработать программу, которая:
// 8) удаляет все подстроки substr

public class tsk8 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Белыйкот кот бежит");
        String substr = "кот";
        int index; // индекс первого вхождения сабстринга в буффере
        while ((index = s.indexOf(substr)) != -1) {
            s.delete(index, index + substr.length()); // удаляет сабстринг от начального символа (индекса) до его конца (длины)
        }
        System.out.println("Новая строка: " + s);
    }
}