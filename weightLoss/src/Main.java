void main() {
    WeightLossModel model = new WeightLossModel();
    model.customerName = "Yolanda Maholwana";
    model.weightLoss = 10;

    PrintWeightLoss printWeightLoss = new PrintWeightLoss(model);
    printWeightLoss.Print();

}
