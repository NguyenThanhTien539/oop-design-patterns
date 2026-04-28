package strategy_pattern;

public class QuarterDiscountStrategy implements PromotionStrategy {
  @Override
  public double doDiscount(double price) {
    return price * 0.75;
  }

}
