/**
 * Java Program for Portfolio Optimization (Minimum Variance Portfolio)
 * Implements Modern Portfolio Theory (MPT) to find the asset weights
 * that minimize overall portfolio risk (variance) for two assets.
 */
class PortfolioOptimizer {
    
    // The main method is the entry point for the Java application.
    public static void main(String[] args) {
        System.out.println("=== MINIMUM VARIANCE PORTFOLIO OPTIMIZER ===\n");
        
        // --- Test Cases ---
        
        // Test Case 1: Standard Portfolio (Example from MPT)
        System.out.println("TEST CASE 1: Standard Portfolio (8% Return, 12% Return)");
        optimizePortfolio(
            0.08,  // Asset 1 Return (8%)
            0.12,  // Asset 2 Return (12%)
            0.15,  // Asset 1 Std Dev (15%)
            0.20,  // Asset 2 Std Dev (20%)
            0.3,   // Correlation
            "Stock A", 
            "Stock B"
        );
        
        // Test Case 2: Negatively correlated assets (Highest diversification benefit)
        System.out.println("\nTEST CASE 2: Negatively Correlated Assets (Bonds vs Gold)");
        optimizePortfolio(0.06, 0.09, 0.12, 0.25, -0.4, "Bonds", "Gold");
        
        // Test Case 3: Highly correlated assets (Low diversification)
        System.out.println("\nTEST CASE 3: Highly Correlated Assets (Bank A vs Bank B)");
        optimizePortfolio(0.10, 0.11, 0.18, 0.19, 0.8, "Bank A", "Bank B");
        
        // --- Additional Analysis ---
        System.out.println("\n=== CORRELATION IMPACT ANALYSIS ===");
        compareCorrelationImpact();
        
        System.out.println("\n=== PROGRAM COMPLETED ===");
    }
    
    /**
     * Calculates the minimum variance weights and portfolio statistics for two assets.
     */
    public static void optimizePortfolio(double return1, double return2, double std1, double std2, 
                                       double correlation, String asset1Name, String asset2Name) {
        
        // 1. Calculate Covariance: Cov(1, 2) = Corr(1, 2) * StdDev(1) * StdDev(2)
        double covariance = correlation * std1 * std2;
        
        // 2. Calculate Optimal Weight for Minimum Variance (w1)
        // Formula: w1 = (σ₂² - σ₁₂) / (σ₁² + σ₂² - 2σ₁₂)
        double numerator = std2 * std2 - covariance;
        double denominator = std1 * std1 + std2 * std2 - 2 * covariance;
        
        double weight1 = numerator / denominator;
        double weight2 = 1 - weight1;
        
        // Constraint: Ensure weights are between 0 and 1 (no short selling)
        // This clips the weights to [0, 1] if the MVP is outside this range.
        weight1 = Math.max(0, Math.min(1, weight1));
        weight2 = 1 - weight1; 
        
        // 3. Calculate Portfolio Expected Return: E[Rp] = w₁E[R₁] + w₂E[R₂]
        double portfolioReturn = weight1 * return1 + weight2 * return2;
        
        // 4. Calculate Portfolio Risk (Std Dev)
        // Variance: w₁²σ₁² + w₂²σ₂² + 2w₁w₂σ₁₂
        double portfolioVariance = weight1 * weight1 * std1 * std1 +
                                  weight2 * weight2 * std2 * std2 +
                                  2 * weight1 * weight2 * covariance;
        double portfolioStd = Math.sqrt(portfolioVariance);
        
        // 5. Calculate Diversification Benefit
        // Benefit = (Weighted Average Risk) - (Portfolio Risk)
        double weightedAvgStd = weight1 * std1 + weight2 * std2;
        double diversificationBenefit = weightedAvgStd - portfolioStd;
        
        // --- Display Results ---
        System.out.printf("  Correlation (ρ): %.1f\n", correlation);
        System.out.printf("  %s Weight (w1): %.1f%%\n", asset1Name, weight1 * 100);
        System.out.printf("  %s Weight (w2): %.1f%%\n", asset2Name, weight2 * 100);
        System.out.printf("  Expected Return: %.2f%%\n", portfolioReturn * 100);
        System.out.printf("  Portfolio Risk (Std Dev): %.2f%%\n", portfolioStd * 100);
        System.out.printf("  Diversification Benefit: %.2f%%\n", diversificationBenefit * 100);
    }
    
    /**
     * Compares the impact of different correlation levels on portfolio risk (for submission analysis).
     */
    public static void compareCorrelationImpact() {
        System.out.println("Base Assets: R1=8%, R2=12%, SD1=15%, SD2=20%");
        System.out.println("Corr | W1 | W2 | Return | Risk | Benefit");
        System.out.println("-----|----|----|--------|------|--------");
        
        double r1 = 0.08, r2 = 0.12, sd1 = 0.15, sd2 = 0.20;
        double[] correlations = {-0.5, 0.0, 0.5, 1.0}; // Perfect Hedge to Perfect Correlation
        
        for (double corr : correlations) {
            double covariance = corr * sd1 * sd2;
            double numerator = sd2 * sd2 - covariance;
            double denominator = sd1 * sd1 + sd2 * sd2 - 2 * covariance;
            
            double w1 = numerator / denominator;
            w1 = Math.max(0, Math.min(1, w1));
            double w2 = 1 - w1;
            
            double pReturn = w1 * r1 + w2 * r2;
            double pVariance = w1 * w1 * sd1 * sd1 + w2 * w2 * sd2 * sd2 + 2 * w1 * w2 * covariance;
            double pStd = Math.sqrt(pVariance);
            double avgStd = w1 * sd1 + w2 * sd2;
            double benefit = avgStd - pStd;
            
            System.out.printf("%.1f | %.0f | %.0f | %.2f%% | %.2f%% | %.2f%%\n", 
                            corr, w1 * 100, w2 * 100, 
                            pReturn * 100, pStd * 100, benefit * 100);
        }
    }
}