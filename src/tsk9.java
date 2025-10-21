// Разработать программу, которая:
// 9) заменяет все вхождения подстроки str1 на подстроку str2 (при этом str1 может являться частью str2)

public class tsk9 {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Белыйкот кот бежит");
        String substr = "кот";
        String substr2 = "котёнок";
        int index; // индекс первого вхождения сабстринга в буффере
        while ((index = s.indexOf(substr)) != -1) {
            s.replace(index, index + substr.length(), substr2); // чекает начало и конец заданного сабстринга, меняет его на второй
        }
        System.out.println("Новая строка: " + s);
    }
}