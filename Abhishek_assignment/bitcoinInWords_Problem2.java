
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


/*
problem 2 - fetch bitcoin price in inr from coingecko API and print in words

 */
 /*  Approach :
- make HTTP GET request to coinFeco Api.
- parse json manually to extract inr value.
- convert num to words in inr

 */
public class bitcoinInWords_Problem2 {

    // words for 1 -19
    static final String[] ONES = {
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "sixteen", "Seventeen", "Eighteen", "Ninteen"
    };

    // words for tens place like 20, 30...90
    static final String[] TENS = {
        "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };


    
// converts num below 1000 to words

    static String belowThousand(int n) {
        if (n == 0) return "";

               if (n < 20) {
            return ONES[n];

        } else if (n < 100) {
            String result = TENS[n / 10];
            if (n % 10 != 0) result += " " + ONES[n % 10];
                return result;
            
        } else {

            String result = ONES[n / 100] + "Hundred";

            if (n % 100 != 0) result += " and " + belowThousand(n % 100);
                return result;
            
        }
    }


    
//  converts a long number to inr system word 


    static String numberToWords(long number) {
        if (number == 0) {
            return "Zero";
        }

        StringBuilder result = new StringBuilder();

        //crore
        long crore = number / 10000000;
        number %= 10000000;

        //lakh
        long lakh = number / 100000;
        number %= 100000;

        //Thousand
        long thousand = number / 1000;
        number %= 1000;

        long remainder = number;

        if (crore > 0) {
            result.append(belowThousand((int) crore)).append(" Crore ");
        }

        if (lakh > 0) {
            result.append(belowThousand((int) lakh)).append(" Lakh ");
        }
        if (thousand > 0) {
            result.append(belowThousand((int) thousand)).append(" Thousand ");
        }

        if (remainder > 0) {
            result.append(belowThousand((int) remainder));
        }

        return result.toString().trim();

    }

    public static void main(String[] args) throws Exception {

        String apiUrl = "https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd,inr,eur";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(apiUrl)).GET().build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String json = response.body();

        System.out.println("API Response: " + json);

        // parse json to find "inr" : value
        // response format :  "bitcoin": { "usd."..." inr"..."eur"...}}
        int inrIndex = json.indexOf("\"inr\":");
        if (inrIndex == -1) {
            System.out.println("INR value not found.");

            return;
        }

        int valuestart = inrIndex + 6;
        while (valuestart < json.length() && json.charAt(valuestart) == ' ') {
            valuestart++;
        }

        int valueEnd = valuestart;
        while (valueEnd < json.length() && (Character.isDigit(json.charAt(valueEnd)) || json.charAt(valueEnd) == '.')) {
            valueEnd++;
        }

        long inrValue = (long) Double.parseDouble(json.substring(valuestart, valueEnd));

        System.out.println("Bitcoin Price in INR (number):" + inrValue);
        System.out.println("Bitcoin price in INR (words): " + numberToWords(inrValue));

    }
}
