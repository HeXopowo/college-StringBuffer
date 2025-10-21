// Разработать программу, которая:
// 2) вставляет в строку подстроку x после каждого вхождения подстроки y

public class tsk2 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Уран очень вкусный очень вкусный");
        StringBuffer a = new StringBuffer(" не");
        int index = s.indexOf("очень");
        while(index != -1) {
            s.insert(index + "очень".length(), a);
            // нахождение длины для того,
            // чтобы вставить подстроку после указанной (а не вместо неё)
            index = s.indexOf("очень", index + 1);
        }
        System.out.println("Новая строка: " + s);
    }
}