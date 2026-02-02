import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

class Currency {
    private String code;
    private double rate;

    public Currency(String code, double rate) {
        this.code = code;
        this.rate = rate;
    }

    public String getCode() {
        return code;
    }

    public double getRate() {
        return rate;
    }
}

public class CurrencyProcessor {
    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("currencies.txt"));
            String line;
            Map<String, Double> currencyRates = new HashMap<>();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                String code = parts[0];
                double rate = Double.parseDouble(parts[1]);
                currencyRates.put(code, rate);
            }

            if (!currencyRates.isEmpty()) {
                Currency highestCurrency = findHighestCurrency(currencyRates);
                System.out.println("The currency with the highest rate is " +
                        highestCurrency.getCode() + " with a rate of " + highestCurrency.getRate());
            } else {
                System.out.println("No currency rates found in the file.");
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }

    private static Currency findHighestCurrency(Map<String, Double> currencyRates) {
        Currency highestCurrency = null;
        double highestRate = Double.MIN_VALUE;

        for (Map.Entry<String, Double> entry : currencyRates.entrySet()) {
            if (entry.getValue() > highestRate) {
                highestRate = entry.getValue();
                highestCurrency = new Currency(entry.getKey(), entry.getValue());
            }
        }
        return highestCurrency;
    }
}