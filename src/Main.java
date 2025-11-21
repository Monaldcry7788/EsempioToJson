import com.google.gson.Gson;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        ArrayList<String> emails = new ArrayList<>();
        emails.add("ciaog@gmail.com");
        emails.add("dd@gmail.com");
        Anagrafica anagrafica = new Anagrafica("Mario", "Rossi", "Via Roma 1", "1234567890", emails);
        String json = Anagrafica.toJson(anagrafica);
        System.out.println(json);

        Gson gson = new Gson();
        Anagrafica anagraficaFromJson = gson.fromJson(json, Anagrafica.class);
        System.out.println(anagraficaFromJson.toString());
    }
}