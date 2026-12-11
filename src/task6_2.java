
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class PhoneDirectory {
    private Map<String, List<String>> contacts = new HashMap<>();

    public void add(String surname, String phone) {
        contacts.putIfAbsent(surname, new ArrayList<>());
        contacts.get(surname).add(phone);
    }

    public List<String> get(String surname) {
        return contacts.getOrDefault(surname, new ArrayList<>());
    }
}

public class task6_2 {

    public static void main(String[] args) {
        PhoneDirectory phoneDirectory = new PhoneDirectory();

        phoneDirectory.add("Иванов", "89123456789");
        phoneDirectory.add("Петров", "89234567890");
        phoneDirectory.add("Иванов", "89345678901");
        phoneDirectory.add("Сидоров", "89456789012");
        phoneDirectory.add("Иванов", "89567890123");

        System.out.println("Телефоны Иванова: " + phoneDirectory.get("Иванов"));
        System.out.println("Телефоны Петрова: " + phoneDirectory.get("Петров"));
        System.out.println("Телефоны Сидорова: " + phoneDirectory.get("Сидоров"));
    }
}

