package data;

public class TestData {
    public static final String BASE_URL = "https://nimbus-weightwise-v3.vercel.app/";
    
    // Stripe test card
    public static final String STRIPE_VALID_CARD = "4242 4242 4242 4242";
    public static final String STRIPE_EXPIRY = "12/26";
    public static final String STRIPE_CVC = "123";

    // Valid details flow
    public static final String VALID_DOB_MM = "05";
    public static final String VALID_DOB_DD = "12";
    public static final String VALID_DOB_YYYY = "1990";
    public static final String VALID_HEIGHT_FT = "5";
    public static final String VALID_HEIGHT_IN = "9";
    public static final String VALID_WEIGHT = "180";

    // Invalid datasets
    public static final String INVALID_EMAIL = "test@";
    public static final String UNDERAGE_DOB_YYYY = "2020";
    public static final String INVALID_WEIGHT = "0";
    public static final String INVALID_PHONE = "123";
    public static final String INVALID_ZIP = ""; // empty
}
