package strategy_pattern;

public class HalfDiscountStrategy implements PromotionStrategy {
  @Override
  public double doDiscount(double price) {
    return price * 0.5;
  }
}
