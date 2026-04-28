package strategy_pattern;

class Ticket {
  private PromotionStrategy promotionStrategy;
  private double price;
  private String name;

  public Ticket(double price, String name) {
    this.price = price;
    this.name = name;
  }

  public Ticket() {
    this.price = 0;
    this.name = "";
  }

  public void setPromoteStrategy(PromotionStrategy promotionStrategy) {
    this.promotionStrategy = promotionStrategy;
  }

  public PromotionStrategy getPromoteStrategy() {
    return promotionStrategy;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  double getPromotedPrice() {
    return promotionStrategy.doDiscount(this.price);
  }

}