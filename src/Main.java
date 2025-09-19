//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
/*    1.1 верхний регистр.
toUpperCase() — преобразует все символы строки в верхний регистр;
toLowerCase() — преобразует все символы строки в нижний регистр;
replace(1,2) - подстановка вместо символа 1 символа 2;
replaceAll (1,2) - замена всех символов 1 в текст на символ 2;
substring() - извлечение конкретного символа;
ignoreCase() - игнорирование регистра;
String.valueOf() - изменение типа данных на строковой.
indexOf() - поиск индекса элемента в тексте (значение int, поиск в int, String)
findWord() - поиск слова
contains("cлово") - проверка содержит ли строка заданное слово
trim() - обрезание строки
*/
    Scanner sc = new Scanner(System.in);
/*    IO.println("Введите текст. ");
    String text = sc.nextLine();
    IO.println(text.toUpperCase());*/
    //1.2. верхний регистр, если toUpperCase равно true, и в нижний регистр, если toUpperCase равно false.
/*    IO.println("Введите текст. ");
    String text = sc.nextLine();
    boolean toUpperCase = false;
    if (text == text.toUpperCase()) {
        toUpperCase = true;
        IO.println(text.toUpperCase());
    } else {
        IO.println(text.toLowerCase());
    }*/
    //1.3. который возвращает подстроку, начиная с индекса start и заканчивая end, переведённую в верхний регистр.
/*    IO.println("Введите текст. ");
    String text = sc.nextLine();
    IO.println("Введите начальный индекс ");
    int start = sc.nextInt();
    IO.println("Введите конечный индекс ");
    int end = sc.nextInt();
    String text1 = text.substring(start,end);
    IO.println("Получившееся форматирование - " + text1.toUpperCase());*/
    //2.1 Напишите метод containsSubstring, который принимает строку text и подстроку substring. Метод должен возвращать true, если подстрока присутствует в строке, и false — если нет.
/*    IO.println("Введите текст. ");
    String text = sc.nextLine();
    IO.println("Введите начальный индекс ");
    int start = sc.nextInt();
    IO.println("Введите конечный индекс ");
    int end = sc.nextInt();
    IO.println("Введите искомое слово");
    String substring1 = sc.next();
    String substring2 = text.substring(start,end);
    IO.println(substring2);
    boolean sub = false;

    if (substring1.equals(substring2)) {
        sub = true;
        IO.println("true");
    }else {
        IO.println("false");
    }*/
//2.2 который игнорирует регистр, если ignoreCase равно true.
/*    String text = sc.nextLine();
    IO.println("Введите начальный индекс ");
    int start = sc.nextInt();
    IO.println("Введите конечный индекс ");
    int end = sc.nextInt();
    IO.println("Введите искомое слово");
    String substring1 = sc.next();
    String substring2 = text.substring(start,end);
    IO.println(substring2);
    boolean ignoreCase = false;

    if (substring1.equalsIgnoreCase(substring2)) {
        ignoreCase = true;
        IO.println("true");
    }else {
        IO.println("false");
    }*/
    //2.3 который проверяет, содержится ли символ в строке.
/*    IO.println("Введите текст ");
    String text = sc.nextLine();
    IO.println("Введите искомы символ ");
    char simvol = sc.next().charAt(0);
    int vol =0;
    for(int i = 0; i < text.length(); i++){
       if (text.charAt(i) == simvol){
           vol++;
       }
    }
    if (vol > 0) {
        IO.println("Символ " + simvol + " есть " + " " + vol + " раз ");
    } else IO.println("Символа в тексте нет");*/
    //3.1 который заменяет один символ на другой.
/*    IO.println("Введите текст ");
    String text = sc.nextLine();
    IO.println("Введите искомый символ");
    char oldChar = sc.next().charAt(0);
    IO.println("Введите символ для подстановки");
    char newChar = sc.next().charAt(0);
    int vol = 0;
    String text1 = text;
    for (int i = 0; i < text.length(); i++) {
        if (text.charAt(i) == oldChar) {
            text1 = text.replace(oldChar, newChar);
            vol++;
        }
    }
    if (vol > 0) {
        IO.println("Получивший текст " + text1 + " " + vol + " раз");
    }*/
    //3.2 который заменяет символ на строку.
/*    IO.println("Введите текст");
    String text = sc.nextLine();
    IO.println("Введите искомый символ");
    char oldChar = sc.next().charAt(0);
    IO.println("Введите строку для подстановки");
    String newString = sc.next();
    String text1 = text;
    int vol = 0;
    for (int i = 0; i < text.length(); i++) {
        if (text.charAt(i) == oldChar) {
            text1 = text.replace(String.valueOf(oldChar),newString);
            vol++;
        }
    }
    if (vol > 0) {
        IO.println("Получивший текст " + text1 + " " + " Замена была " + vol + " раз");*/
    //3.3. который заменяет одну подстроку на другую
/*    IO.println("Введите текст");
    String text = sc.nextLine();
    IO.println("Введите искомый символ");
    String element  = sc.nextLine();
    String newString = element.toUpperCase() ;
    String text1 = text;
    text1 = text.replaceAll(element,newString);
        IO.println("Получивший текст " + text1);*/
    //4.1 который принимает текст и слово и возвращает индекс первого вхождения слова в тексте. Если слово не найдено, метод возвращает -1.
/*    IO.println("Введите текст");
    String text = sc.nextLine();
    IO.println("Введите искомое слово");
    String word  = sc.nextLine();
    boolean wordBe = false;
    if (text.contains(word)) {
        wordBe = true;
        IO.println("Слово есть и его индекс = " + text.indexOf(word));
    }else {
        IO.println("Слова нет => " + text.indexOf(word));
    }*/
    //4.2 который ищет слово, игнорируя регистр, если ignoreCase равно true.
/*    IO.println("Введите текст");
    String text = sc.nextLine();
    IO.println("Введите искомое слово");
    String word  = sc.nextLine();
    boolean ignoreCase = text.toLowerCase().contains(word.toLowerCase());
    if (ignoreCase) {
        IO.println("Слово есть " + text.toLowerCase().indexOf(word.toLowerCase()));
    }else {
        IO.println("Слова нет => " + text.indexOf(word));
    }*/

    //5.1 который принимает строку, обрезает пробелы в начале и в конце, и переводит её в верхний регистр.
/*    IO.println("Введите текст");
    String text = sc.nextLine();
    String noSpace = text.trim();
    IO.println("Строка без пробелов " + noSpace.toUpperCase());*/
    //5.2 который переводит строку в верхний или нижний регистр в зависимости от значения toUpperCase.
    /*IO.println("Введите текст");
    String text = sc.nextLine();
    String noSpace = text.trim();
    boolean toUpperCase = false;
    if (text.equals(text.toLowerCase())){
        toUpperCase = true;
        IO.println(noSpace.toUpperCase());
    }else {
        IO.println(noSpace.toLowerCase());
        }*/
    //5.3 который, помимо обрезки пробелов в начале и конце, удаляет все пробелы в строке, если removeAllSpacesremoveAllSpaces равно true.
    /*IO.println("Введите текст");
    String text = sc.nextLine();
    boolean removeAllSpaces = false;
    String noSpace = text.replaceAll(" ", "");
    if (text != noSpace) {
        removeAllSpaces = true;
        IO.println(noSpace);
    } else {
        IO.println(text);
}*/
    //6.1 который принимает массив строк и объединяет их в одно предложение.

    //6.2 который соединяет слова с указанным разделителем.

}