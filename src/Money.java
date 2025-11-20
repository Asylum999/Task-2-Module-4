import java.util.*;
import java.text.*;
import java.util.Date;

public class Money {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        // Input
        System.out.print("Masukan Jumlah Uang: ");
        double jumlahUang = sc.nextDouble();

        System.out.print("Masukan Tanggal (dd-MM-yyyy): ");
        String tanggal = sc.next();

        DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        Date date = dateFormat.parse(tanggal);

        

        // Daftar Negara
        Locale[] locales = {
                new Locale("Indonesia", "ID"), // Indonesia
                new Locale("Japan", "JP"), // Jepang
                new Locale("United State", "US")  // Amerika
        };

        for (Locale locale : locales) {
            System.out.println("\n=== Locale: " + locale.toString() + " ===");
            Currency currency = Currency.getInstance(locale);
            NumberFormat format = NumberFormat.getCurrencyInstance(locale);
            DateFormat dateFormat2 = DateFormat.getDateInstance(DateFormat.LONG, locale);

            System.out.println("Country: " + locale.getDisplayCountry());
            System.out.println("Currency Code: " + currency.getCurrencyCode());
            System.out.println("Currency Symbol: " + currency.getSymbol(locale));
            System.out.println("Formatted Currency: " + format.format(jumlahUang));
            System.out.println("Formatted Date: " + dateFormat2.format(date));
        }

        sc.close();
    }
}
