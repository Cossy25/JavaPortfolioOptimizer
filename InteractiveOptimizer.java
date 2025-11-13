import java.util.Scanner;

/**
 * Interactive Portfolio Optimizer (Minimum Variance Portfolio)
 * Prompts the user for returns, standard deviations, and correlation for two assets,
 * then calculates the Minimum Variance Portfolio (MVP) weights.
 * * NOTE: Save this file as 'InteractiveOptimizer.java'.
 */
class InteractiveOptimizer {
    
    public static void main(String[] args) {
        // Initialize Scanner for user input
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== INTERACTIVE PORTFOLIO OPTIMIZER ===");
        System.out.println("Enter data as DECIMAL (e.g., 0.10 for 10%).");
        System.out.println("----------------------------------------\n");
        
        // --- 1. Get Asset 1 Data ---
        System.out.println("--- Asset 1 Data ---");
        // Use nextLine() directly for String input
        System.out.print("Enter Asset 1 Name: ");
        String asset1Name = scanner.nextLine();
        
        double return1 = getDoubleInput(scanner, "Enter Expected Return for " + asset1Name + ": ");
        double std1 = getDoubleInput(scanner, "Enter Standard Deviation (Risk) for " + asset1Name + ": ");
        
        // --- 2. Get Asset 2 Data ---
        System.out.println("\n--- Asset 2 Data ---");
        System.out.print("Enter Asset 2 Name: ");
        String asset2Name = scanner.nextLine();
        
        double return2 = getDoubleInput(scanner, "Enter Expected Return for " + asset2Name + ": ");
        double std2 = getDoubleInput(scanner, "Enter Standard Deviation (Risk) for " + asset2Name + ": ");
        
        // --- 3. Get Relationship Data ---
        System.out.println("\n--- Relationship Data ---");
        double correlation = getDoubleInput(scanner, "Enter Correlation Coefficient (between -1.0 and 1.0): ");
        
        // Close the scanner
        scanner.close();
        
        System.out.println("\n=== CALCULATING OPTIMAL PORTFOLIO ===");
        
        // Call the optimization method
        optimizePortfolio(return1, return2, std1, std2, correlation, asset1Name, asset2Name);
        
        System.out.println("\n=== OPTIMIZATION COMPLETE ===");
    }
    
    /**
     * Helper method to safely get a double input from the user and clear the buffer.
     */
    private static double getDoubleInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a number.");
            System.out.print(prompt);
            scanner.next(); // clear the invalid token
        }
        double value = scanner.nextDouble();
        // Crucial fix: Consume the leftover newline character to prevent skipping the next input
        scanner.nextLine(); 
        return value;
    }
    
    /**
     * Calculates the minimum variance weights and portfolio statistics.
     */
    public static void optimizePortfolio(double return1, double return2, double std1, double std2, 
                                       double correlation, String asset1Name, String asset2Name) {
        
        // 1. Calculate Covariance: σ₁₂ = ρ * σ₁ * σ₂
        double covariance = correlation * std1 * std2;
        
        // 2. Calculate Optimal Weight for Minimum Variance (w1)
        // Formula: w1 = (σ₂² - σ₁₂) / (σ₁² + σ₂² - 2σ₁₂)
        double numerator = std2 * std2 - covariance;
        double denominator = std1 * std1 + std2 * std2 - 2 * covariance;
        
        // Handle division by zero case, though rare with real-world data
        double weight1 = (denominator != 0) ? (numerator / denominator) : 0.5; 
        
        // Constraint: Ensure weights are between 0 and 1 (no short selling)
        double weight2_unclipped = 1 - weight1;
        
        if (weight1 < 0) {
            weight1 = 0;
        } else if (weight1 > 1) {
            weight1 = 1;
        }
        double weight2 = 1 - weight1; 
        
        // 3. Calculate Portfolio Expected Return
        double portfolioReturn = weight1 * return1 + weight2 * return2;
        
        // 4. Calculate Portfolio Risk (Std Dev)
        double portfolioVariance = weight1 * weight1 * std1 * std1 +
                                  weight2 * weight2 * std2 * std2 +
                                  2 * weight1 * weight2 * covariance;
        double portfolioStd = Math.sqrt(portfolioVariance);
        
        // 5. Calculate Diversification Benefit
        double weightedAvgStd = weight1 * std1 + weight2 * std2;
        double diversificationBenefit = weightedAvgStd - portfolioStd;
        
        // --- Display Results ---
        System.out.println("\n--- RESULTS (Minimum Variance Portfolio) ---");
        System.out.printf("Assets: %s vs %s\n", asset1Name, asset2Name);
        System.out.printf("Correlation (ρ): %.2f\n", correlation);
        System.out.printf("\n%s Weight (w1): %.1f%%\n", asset1Name, weight1 * 100);
        System.out.printf("%s Weight (w2): %.1f%%\n", asset2Name, weight2 * 100);
        System.out.printf("\nExpected Portfolio Return: %.2f%%\n", portfolioReturn * 100);
        System.out.printf("Portfolio Risk (Std Dev): %.2f%%\n", portfolioStd * 100);
        System.out.printf("Diversification Benefit: %.2f%%\n", diversificationBenefit * 100);
    }
}