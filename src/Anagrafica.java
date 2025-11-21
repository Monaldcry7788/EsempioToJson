import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class Anagrafica {
    private String nome;
    private String cognome;
    private String indirizzo;
    private String telefono;
    private ArrayList<String> emails;

    public Anagrafica(String nome, String cognome, String indirizzo, String telefono, ArrayList<String> emails) {
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.telefono = telefono;
        this.emails = emails;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public ArrayList<String> getEmails() {
        return emails;
    }

    public static String toJson(Anagrafica anagrafica) {
        StringBuilder builder = new StringBuilder();

        builder.append("{");
        Field[] fields = anagrafica.getClass().getDeclaredFields();
        for(int i = 0; i < fields.length; i++) {
            fields[i].setAccessible(true);
            try {
                builder.append("\"").append(fields[i].getName()).append("\": ");
                if (fields[i].getType().equals(String.class)) {
                    builder.append("\"");
                    builder.append(fields[i].get(anagrafica));
                    builder.append("\"");
                } else if (fields[i].getType().equals(ArrayList.class)) {
                    builder.append(handleArrayList(fields[i], anagrafica));
                } else {
                    builder.append(fields[i].get(anagrafica));
                }
                if (i < fields.length - 1) {
                    builder.append(", ");
                }
            } catch (IllegalAccessException e) {
                System.out.println("Errore di accesso al campo: " + e.getMessage());
            }
        }

        builder.append("}");
        return builder.toString();
    }

    private static String handleArrayList(Field field, Anagrafica anagrafica) throws IllegalAccessException {
        StringBuilder builder = new StringBuilder();
        builder.append("[");
        Object value = field.get(anagrafica);
        List<?> list = new ArrayList<>();
        if (value.getClass().isArray()) {
            list = Arrays.asList((Object[]) value);
        } else if (value instanceof Collection) {
            list = new ArrayList<>((Collection<?>) value);
        }

        for(int i = 0; i < list.size(); i++) {
            Object item = list.get(i);
            if (item instanceof String) {
                builder.append("\"").append(item).append("\"");
            } else {
                builder.append(item);
            }
            if (i < list.size() - 1) {
                builder.append(", ");
            }
        }
        builder.append("]");
        return builder.toString();
    }

    @Override
    public String toString() {
        String anagrafica = "Anagrafica{" +
                "nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", indirizzo='" + indirizzo + '\'' +
                ", telefono='" + telefono + '\'' +
                ", emails=";

        for (String email : emails) {
            anagrafica += email + ", ";
        }

        anagrafica += '}';
        return anagrafica;
    }
}