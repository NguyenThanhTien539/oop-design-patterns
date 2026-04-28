package strategy_pattern;

public class NoDiscountStrategy implements PromotionStrategy {
  @Override
  public double doDiscount(double price) {
    return price;
  }
}
