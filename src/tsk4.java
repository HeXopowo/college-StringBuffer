// Разработать программу, которая:
// 4) удваивает каждое вхождение заданной подстроки x;

public class tsk4 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Уран очень вкусный очень вкусный");
        int index = s.indexOf("очень");
        while(index != -1) {
            s.insert(index + "очень".length(), " очень");
            index = s.indexOf("очень", index + "очень".length() * 2); // следующий вход, пропуская вставленное
        }
        System.out.println("Новая строка: " + s);
    }
}