package strategy_pattern;

public class EightyDiscountStrategy implements PromotionStrategy {
  @Override
  public double doDiscount(double price) {
    return price * 0.8;
  }
}
