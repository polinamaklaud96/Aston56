
public class task5_2 {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};

        try {
            System.out.println(array[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: обращение к несуществующему индексу массива");
        }
    }
}

