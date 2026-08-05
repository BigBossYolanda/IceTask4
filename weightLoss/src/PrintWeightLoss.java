public class PrintWeightLoss extends WeightLoss {

    public PrintWeightLoss(WeightLossModel model) {
        super(model);
    }

    public void Print(){
        System.out.println("*************************************");
        System.out.println("CUSTOMER WEIGHT LOSS PRINTOUT");
        System.out.println("*************************************");
        System.out.println("Customer name: " + getCustomerName());
        System.out.println("Weight loss: " + getWeightLoss());
        System.out.println("*************************************");
    }
}
