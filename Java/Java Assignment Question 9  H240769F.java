class helloclas {
    public static void main(String[] args) {
        System.out.println("=== ENHANCED PORTFOLIO OPTIMIZER ===\n");
        
        // Test Case 1: Basic example
        System.out.println("TEST CASE 1: Basic Portfolio");
        optimizePortfolio(0.08, 0.12, 0.15, 0.20, 0.3, "Tech Stock", "Energy Stock");
        
        // Test Case 2: Highly correlated assets (similar sectors)
        System.out.println("\nTEST CASE 2: Highly Correlated Assets");
        optimizePortfolio(0.10, 0.11, 0.18, 0.19, 0.8, "Bank A", "Bank B");
        
        // Test Case 3: Negatively correlated assets (hedging)
        System.out.println("\nTEST CASE 3: Negatively Correlated Assets");
        optimizePortfolio(0.06, 0.09, 0.12, 0.25, -0.4, "Bonds", "Gold");
        
        // Test Case 4: High risk vs low risk
        System.out.println("\nTEST CASE 4: High Risk vs Low Risk");
        optimizePortfolio(0.04, 0.15, 0.08, 0.30, 0.1, "Treasury Bills", "Cryptocurrency");
        
        // Test Case 5: Equal risk assets
        System.out.println("\nTEST CASE 5: Equal Risk Assets");
        optimizePortfolio(0.07, 0.13, 0.15, 0.15, 0.2, "Stock A", "Stock B");
        
        // Additional analysis
        System.out.println("\n=== PORTFOLIO ANALYSIS ===");
        comparePortfolios();
        
        System.out.println("\n=== PROGRAM COMPLETED ===");
    }
    
    public static void optimizePortfolio(double return1, double return2, double std1, double std2, 
                                       double correlation, String asset1Name, String asset2Name) {
        System.out.println("Assets: " + asset1Name + " vs " + asset2Name);
        System.out.println("Correlation: " + correlation);
        
        // Calculate covariance
        double covariance = correlation * std1 * std2;
        
        // Calculate optimal weights for minimum variance
        double weight1 = (std2 * std2 - covariance) / (std1 * std1 + std2 * std2 - 2 * covariance);
        double weight2 = 1 - weight1;
        
        // Ensure weights are between 0 and 1 (no short selling)
        weight1 = Math.max(0, Math.min(1, weight1));
        weight2 = Math.max(0, Math.min(1, weight2));
        
        // Calculate portfolio metrics
        double portfolioReturn = weight1 * return1 + weight2 * return2;
        double portfolioVariance = weight1 * weight1 * std1 * std1 +
                                  weight2 * weight2 * std2 * std2 +
                                  2 * weight1 * weight2 * covariance;
        double portfolioStd = Math.sqrt(portfolioVariance);
        
        // Calculate diversification benefit
        double weightedAvgStd = weight1 * std1 + weight2 * std2;
        double diversificationBenefit = weightedAvgStd - portfolioStd;
        
        // Display results
        System.out.printf("%s Weight: %.1f%%\n", asset1Name, weight1 * 100);
        System.out.printf("%s Weight: %.1f%%\n", asset2Name, weight2 * 100);
        System.out.printf("Expected Return: %.2f%%\n", portfolioReturn * 100);
        System.out.printf("Portfolio Risk (Std Dev): %.2f%%\n", portfolioStd * 100);
        System.out.printf("Diversification Benefit: %.2f%%\n", diversificationBenefit * 100);
        
        // Risk assessment
        if (portfolioStd < 0.10) {
            System.out.println("Risk Level: LOW");
        } else if (portfolioStd < 0.20) {
            System.out.println("Risk Level: MEDIUM");
        } else {
            System.out.println("Risk Level: HIGH");
        }
    }
    
    public static void comparePortfolios() {
        System.out.println("Comparing different correlation levels:");
        System.out.println("(Returns: 8% and 12%, Risks: 15% and 20%)");
        System.out.println("Corr | Weights | Return | Risk | Benefit");
        System.out.println("-----|---------|--------|------|--------");
        
        double[] correlations = {-0.5, -0.2, 0.0, 0.3, 0.8, 1.0};
        
        for (double corr : correlations) {
            double covariance = corr * 0.15 * 0.20;
            double weight1 = (0.20 * 0.20 - covariance) / (0.15 * 0.15 + 0.20 * 0.20 - 2 * covariance);
            weight1 = Math.max(0, Math.min(1, weight1));
            double weight2 = 1 - weight1;
            double portfolioReturn = weight1 * 0.08 + weight2 * 0.12;
            double portfolioVariance = weight1 * weight1 * 0.15 * 0.15 +
                                      weight2 * weight2 * 0.20 * 0.20 +
                                      2 * weight1 * weight2 * covariance;
            double portfolioStd = Math.sqrt(portfolioVariance);
            double avgStd = weight1 * 0.15 + weight2 * 0.20;
            double benefit = avgStd - portfolioStd;
            
            System.out.printf("%.1f | %.0f/%.0f | %.2f%% | %.2f%% | %.2f%%\n", 
                            corr, weight1 * 100, weight2 * 100, 
                            portfolioReturn * 100, portfolioStd * 100, benefit * 100);
        }
    }
}