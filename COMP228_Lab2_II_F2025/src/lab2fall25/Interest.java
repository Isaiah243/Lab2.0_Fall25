package lab2fall25; 
import java.math.BigDecimal;

public class Interest {
    private BigDecimal principal;
    private BigDecimal rate;
    private int time;

    
    public Interest(BigDecimal principal, BigDecimal rate, int time) {
        if (principal == null || principal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Principal must be a positive decimal number.");
        }

        if (rate == null || rate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Rate must be a positive decimal number.");
        }

        if (time <= 0) {
            throw new IllegalArgumentException("Time must be a positive integer.");
        }

        this.principal = principal;
        this.rate = rate;
        this.time = time;
    }

    
    public BigDecimal calculateSimpleInterest() {
        return principal.multiply(rate).multiply(BigDecimal.valueOf(time)).divide(BigDecimal.valueOf(100));
    }

    public double calculateSimpleInterest(double principal, double rate, int time) {
        if (principal <= 0 || rate <= 0 || time <= 0) {
            throw new IllegalArgumentException("Inputs must be positive.");
        }
        return (principal * rate * time) / 100;
    }

    public BigDecimal calculateCompoundInterest() {
        BigDecimal onePlusRate = rate.divide(BigDecimal.valueOf(100)).add(BigDecimal.ONE);
        BigDecimal amount = principal.multiply(onePlusRate.pow(time));
        return amount.subtract(principal);
    }

    public double calculateCompoundInterest(double principal, double rate, int time) {
        if (principal <= 0 || rate <= 0 || time <= 0) {
            throw new IllegalArgumentException("Inputs must be positive.");
        }
        double amount = principal * Math.pow(1 + rate / 100, time);
        return amount - principal;
    }
}
