public class PortfolioOptimizer {
    public static void main(String[] args) {
        // Input data for two assets
        double return1 = 0.08;    // Expected return of asset 1 (8%)
        double return2 = 0.12;    // Expected return of asset 2 (12%)
        double std1 = 0.15;       // Standard deviation of asset 1 (15%)
        double std2 = 0.20;       // Standard deviation of asset 2 (20%)
        double correlation = 0.3; // Correlation between assets
        
        // Calculate covariance
        double covariance = correlation * std1 * std2;
        
        // Calculate optimal weights using minimum variance formula
        double weight1 = (std2 * std2 - covariance) / 
                        (std1 * std1 + std2 * std2 - 2 * covariance);
        double weight2 = 1 - weight1;
        
        // Calculate portfolio expected return
        double portfolioReturn = weight1 * return1 + weight2 * return2;
        
        // Calculate portfolio variance
        double portfolioVariance = weight1 * weight1 * std1 * std1 +
                                  weight2 * weight2 * std2 * std2 +
                                  2 * weight1 * weight2 * covariance;
        
        // Display results
        System.out.println("=== Portfolio Optimization Results ===");
        System.out.printf("Optimal weight for Asset 1: %.2f%%\n", weight1 * 100);
        System.out.printf("Optimal weight for Asset 2: %.2f%%\n", weight2 * 100);
        System.out.printf("Expected Portfolio Return: %.2f%%\n", portfolioReturn * 100);
        System.out.printf("Portfolio Variance: %.4f\n", portfolioVariance);
        System.out.printf("Portfolio Standard Deviation: %.2f%%\n", 
                         Math.sqrt(portfolioVariance) * 100);
    }
}