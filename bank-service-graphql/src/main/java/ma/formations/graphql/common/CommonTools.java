package ma.formations.graphql.common;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

@Component
public class CommonTools {

    @Value("${graphql.date.format}")
    private String dateFormat;

    /**
     * Convertit un objet Date en String selon le format défini dans application.properties.
     */
    public String convertDateToString(Date date) {
        if (date == null) return null;
        SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
        return sdf.format(date);
    }

    /**
     * Convertit une chaîne de caractères en objet Date selon le même format.
     */
    public Date convertStringToDate(String dateString) {
        if (dateString == null || dateString.isEmpty()) return null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
            return sdf.parse(dateString);
        } catch (Exception e) {
            throw new RuntimeException("Format de date invalide : " + dateString);
        }
    }
}
