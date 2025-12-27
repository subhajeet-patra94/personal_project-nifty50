package ApiBase;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;

public class NiftyAPI {
    private String apiKey;
    private String baseUrl;

    public NiftyAPI(String apiKey, String baseUrl) {
        this.apiKey = apiKey;
        this.baseUrl = validateBaseUrl(baseUrl);
    }

    private String validateBaseUrl(String baseUrl) {
        if (baseUrl == null || baseUrl.isBlank()) {
            throw new IllegalArgumentException("baseUrl is required");
        }
        // Prevent using placeholder hosts that will fail DNS lookup.
        String normalized = baseUrl.toLowerCase();
        if ("https://api.example.com".equalsIgnoreCase(baseUrl) || "api.example.com".equalsIgnoreCase(baseUrl) || normalized.contains("your-api-host")) {
            throw new IllegalArgumentException("Replace placeholder baseUrl with the real API host");
        }
        return baseUrl;
    }

    // Fetch Nifty index data for a specific date
    public String getNiftyData(String date) throws Exception {
        String endpoint = baseUrl + "/nifty";
        if (date != null && !date.isEmpty()) {
            String separator = endpoint.contains("?") ? "&" : "?";
            endpoint += separator + "date=" + URLEncoder.encode(date, StandardCharsets.UTF_8.name());
        }
        return sendGetRequest(endpoint);
    }

    // Fetch list of Nifty stocks
    public String getNiftyStocks() throws Exception {
        String endpoint = baseUrl + "/nifty/stocks";
        return sendGetRequest(endpoint);
    }

    // Send GET requests with safe resource handling
    @SuppressWarnings("deprecation")
    private String sendGetRequest(String endpoint) throws Exception {
        URL url = new URL(endpoint);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        try {
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Authorization", "Bearer " + apiKey);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setConnectTimeout(10_000);
            conn.setReadTimeout(10_000);

            int responseCode = conn.getResponseCode();
            InputStream stream = (responseCode == HttpURLConnection.HTTP_OK) ? conn.getInputStream() : conn.getErrorStream();
            if (stream == null) {
                throw new java.io.IOException("No response stream available (HTTP code: " + responseCode + ")");
            }

            StringBuilder response = new StringBuilder();
            try (BufferedReader in = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
            }

            return response.toString();
        } catch (UnknownHostException uhe) {
            throw new UnknownHostException("Unable to resolve host '" + url.getHost() + "'. Verify DNS/network and baseUrl.");
        } finally {
            conn.disconnect();
        }
    }

    // Main method for usage example
    public static void main(String[] args) {
        // Check for demo mode
        if (args != null && args.length > 0 && "demo".equalsIgnoreCase(args[0])) {
            runDemoMode();
            return;
        }

        String apiKey = System.getenv("NIFTY_API_KEY");
        String baseUrl = System.getenv("NIFTY_API_BASE_URL");

        // Allow CLI overrides: arg0 = baseUrl, arg1 = apiKey
        if (args != null && args.length > 0 && args[0] != null && !args[0].isBlank()) {
            baseUrl = args[0];
        }
        if (args != null && args.length > 1 && args[1] != null && !args[1].isBlank()) {
            apiKey = args[1];
        }

        // Fallback keeps a visible placeholder but will be rejected to force real values.
        if (apiKey == null || apiKey.isBlank()) {
            apiKey = "YOUR_API_KEY";
        }
        if (baseUrl == null || baseUrl.isBlank()) {
            baseUrl = "https://your-api-host.com";
        }

        try {
            NiftyAPI api = new NiftyAPI(apiKey, baseUrl);
            String niftyData = api.getNiftyData("2025-11-28");
            System.out.println("Nifty Data: " + niftyData);

            String stocks = api.getNiftyStocks();
            System.out.println("Nifty Stocks: " + stocks);
        } catch (IllegalArgumentException iae) {
            System.err.println("Configuration error: " + iae.getMessage());
            System.err.println("\nOptions to fix:");
            System.err.println("1. Set environment variables:");
            System.err.println("     set NIFTY_API_KEY=YOUR_KEY");
            System.err.println("     set NIFTY_API_BASE_URL=https://your-real-api-host");
            System.err.println("2. Pass as arguments:");
            System.err.println("     java -cp bin ApiBase.NiftyAPI https://your-real-api-host YOUR_KEY");
            System.err.println("3. Run demo mode (no API required):");
            System.err.println("     java -cp bin ApiBase.NiftyAPI demo");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void runDemoMode() {
        System.out.println("=== NiftyAPI Demo Mode ===");
        System.out.println("This demonstrates the API structure without requiring a real endpoint.\n");
        
        System.out.println("Sample Usage:");
        System.out.println("  NiftyAPI api = new NiftyAPI(\"your-api-key\", \"https://api.niftyindices.com\");");
        System.out.println("  String data = api.getNiftyData(\"2025-12-26\");");
        System.out.println("  String stocks = api.getNiftyStocks();\n");
        
        System.out.println("Popular Nifty 50 API Options:");
        System.out.println("1. NSE India Official API:");
        System.out.println("   - Base URL: https://www.nseindia.com/api");
        System.out.println("   - Requires headers: User-Agent, Accept-Language, Accept-Encoding");
        System.out.println("   - Example endpoint: /equity-stockIndices?index=NIFTY%2050");
        System.out.println("\n2. Alpha Vantage (requires API key):");
        System.out.println("   - Base URL: https://www.alphavantage.co/query");
        System.out.println("   - Get free key at: https://www.alphavantage.co/support/#api-key");
        System.out.println("\n3. Yahoo Finance API (via RapidAPI):");
        System.out.println("   - Base URL: https://yh-finance.p.rapidapi.com");
        System.out.println("   - Requires RapidAPI subscription");
        System.out.println("\nTo run with a real API, use:");
        System.out.println("  java -cp bin ApiBase.NiftyAPI https://your-chosen-api.com YOUR_API_KEY");
    }
}