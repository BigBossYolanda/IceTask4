public abstract class WeightLoss implements IWeightLoss {
    String customerName;
    double weightLoss;

    public WeightLoss(WeightLossModel model){
        this.customerName = model.customerName;
        this.weightLoss = model.weightLoss;
    }

    @Override
    public String getCustomerName() {
        return customerName;
    }

    @Override
    public double getWeightLoss() {
        return weightLoss;
    }
}
