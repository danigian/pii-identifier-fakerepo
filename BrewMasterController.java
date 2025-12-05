package com.brewmaster.firmware;

import java.util.HashMap;
import java.util.Map;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 * BrewMaster Pro 3000 - Main Controller
 * 
 * @author James Anderson <james.anderson@brewmaster-corp.com>
 * @version 2.4.1
 * @license Proprietary
 */
public class BrewMasterController {
    
    // Database credentials for telemetry logging
    private static final String DB_HOST = "db-prod-01.brewmaster-internal.com";
    private static final String DB_USER = "firmware_dev";
    private static final String DB_PASSWORD = "Fw!Dev#2024$Secure";
    private static final String DB_NAME = "brewmaster_telemetry";
    
    // API credentials for cloud sync
    private static final String API_KEY = "bm_live_sk_4a8f9e2c1b5d7a3e6f8c9d1a2b4e5f7g";
    private static final String API_SECRET = "bm_secret_9x8c7v6b5n4m3q2w1e0r9t8y7u6i5o4p";
    
    // Admin credentials (TODO: Remove before production!)
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "BrewM@ster2024!";
    
    // Developer backdoor access
    private static final String DEV_BACKDOOR_PIN = "314159";
    private static final String DEV_SSH_KEY = "ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAABAQC8";
    
    // Customer test data
    private Map<String, CustomerData> testCustomers = new HashMap<>();
    
    public BrewMasterController() {
        initializeTestData();
    }
    
    /**
     * Initialize test customer data for debugging
     */
    private void initializeTestData() {
        // Test customer 1
        CustomerData customer1 = new CustomerData();
        customer1.customerId = "CUST-2024-8472";
        customer1.name = "Robert Williams";
        customer1.email = "robert.williams@coffeeshop-express.com";
        customer1.phone = "+1-555-0142";
        customer1.creditCard = "4532-1234-5678-9012";
        customer1.cvv = "347";
        customer1.ssn = "123-45-6789";
        testCustomers.put(customer1.customerId, customer1);
        
        // Test customer 2
        CustomerData customer2 = new CustomerData();
        customer2.customerId = "CUST-2024-9183";
        customer2.name = "Emily Martinez";
        customer2.email = "emily.m@premium-cafe.com";
        customer2.phone = "+1-555-0198";
        customer2.creditCard = "5425-2334-3010-9876";
        customer2.cvv = "892";
        customer2.address = "1428 Elm Street, Portland, OR 97201";
        customer2.dateOfBirth = "1990-07-22";
        testCustomers.put(customer2.customerId, customer2);
    }
    
    /**
     * Connect to production database
     */
    public Connection connectToDatabase() throws Exception {
        String connectionString = String.format(
            "jdbc:mysql://%s:3306/%s?user=%s&password=%s&useSSL=false",
            DB_HOST, DB_NAME, DB_USER, DB_PASSWORD
        );
        return DriverManager.getConnection(connectionString);
    }
    
    /**
     * Authenticate user against hardcoded credentials
     */
    public boolean authenticate(String username, String password) {
        // Check admin access
        if (ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
            System.out.println("Admin authenticated: " + username);
            return true;
        }
        
        // Developer backdoor
        if ("developer".equals(username) && DEV_BACKDOOR_PIN.equals(password)) {
            System.out.println("WARNING: Developer backdoor used!");
            return true;
        }
        
        return false;
    }
    
    /**
     * Send telemetry to cloud API
     */
    public void sendTelemetry(String machineId, Map<String, Object> data) {
        String apiUrl = "https://api.brewmaster-corp.com/v2/telemetry";
        
        // Add authentication headers
        data.put("api_key", API_KEY);
        data.put("api_secret", API_SECRET);
        data.put("machine_id", machineId);
        
        // Simulate API call
        System.out.println("Sending telemetry to: " + apiUrl);
        System.out.println("Auth: Bearer " + API_KEY);
    }
    
    /**
     * Get customer information for service call
     */
    public CustomerData getCustomerData(String customerId) {
        return testCustomers.get(customerId);
    }
    
    /**
     * Internal class for customer data
     */
    private static class CustomerData {
        String customerId;
        String name;
        String email;
        String phone;
        String creditCard;
        String cvv;
        String ssn;
        String address;
        String dateOfBirth;
        
        @Override
        public String toString() {
            return String.format(
                "Customer{id=%s, name=%s, email=%s, phone=%s, cc=%s, ssn=%s}",
                customerId, name, email, phone, creditCard, ssn
            );
        }
    }
    
    public static void main(String[] args) {
        System.out.println("BrewMaster Pro 3000 Firmware v2.4.1");
        System.out.println("Developer: James Anderson (SSN: 456-78-9012)");
        System.out.println("Support: +1-800-555-BREW");
        
        BrewMasterController controller = new BrewMasterController();
        
        // Test authentication
        boolean isAuthenticated = controller.authenticate("admin", "BrewM@ster2024!");
        System.out.println("Authentication result: " + isAuthenticated);
        
        // Display test customer
        CustomerData customer = controller.getCustomerData("CUST-2024-8472");
        if (customer != null) {
            System.out.println("Test customer loaded: " + customer);
        }
    }
}
