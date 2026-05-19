import java.io.FileReader;
import java.io.IOException;

class CustomException extends Exception {
    public CustomException(String message) {
        super(message);
    }
}

public class Lab5 {

    public static void validateTemperature(int temp) throws CustomException {
        if (temp > 100) {
            throw new CustomException("Критична температура: " + temp);
        }
        System.out.println("Температура в нормі: " + temp);
    }

    public static void main(String[] args) {
        try {
            validateTemperature(105);
        } catch (CustomException e) {
            System.out.println(e.getMessage());
        }

        try {
            FileReader reader = new FileReader("non_existent_file.txt");
            reader.read();
            reader.close();
        } catch (IOException e) {
            System.out.println("Перехоплено IOException: " + e.toString());
        }

        try {
            Object[] stringArray = new String[5];
            stringArray[0] = 123;
        } catch (ArrayStoreException e) {
            System.out.println("Перехоплено ArrayStoreException: " + e.toString());
        }
    }
}
