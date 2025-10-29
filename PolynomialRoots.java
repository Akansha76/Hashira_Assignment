import java.io.FileReader;
import java.util.Iterator;
import java.util.Set;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class PolynomialRoots {
    public static void main(String[] args) {
        JSONParser parser = new JSONParser();

        try {
            JSONObject jsonObject = (JSONObject) parser.parse(new FileReader("input.json"));

            //  Access nested "keys" object
            JSONObject keys = (JSONObject) jsonObject.get("keys");
            long n = (long) keys.get("n");
            long k = (long) keys.get("k");
            long m = k - 1; // Degree of polynomial

            System.out.println("Number of roots (n): " + n);
            System.out.println("Minimum roots required (k): " + k);
            System.out.println("Degree of polynomial (m): " + m);

            //  Loop through remaining entries
            Set<String> allKeys = jsonObject.keySet();
            System.out.println("\nRoots provided:");

            for (String key : allKeys) {
                if (key.equals("keys")) continue; // skip the metadata
                JSONObject root = (JSONObject) jsonObject.get(key);
                String baseStr = (String) root.get("base");
                String valueStr = (String) root.get("value");

                int base = Integer.parseInt(baseStr);
                long decimalValue = Long.parseLong(valueStr, base);
                System.out.println("Key " + key + ": Base " + base + ", Value " + valueStr + " => Decimal " + decimalValue);
            }

        } catch (Exception e) {
            System.out.println("Unexpected error occurred:");
            e.printStackTrace();
        }
    }
}
