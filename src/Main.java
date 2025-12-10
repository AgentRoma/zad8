
void main() {
    double[] data = {2, 3, 4, 5, 6, 7, 8, 9};
    Mean mean = new Mean(data);

    mean.setStrategy(new StrategyArithmetic());
    System.out.println("Strategy arithmetic: mean = " + mean.getMean());

    mean.setStrategy(new StrategyGeometric());
    System.out.println("Strategy geometric: mean = " + mean.getMean());

    mean.setStrategy(new StrategyHarmonic());
    System.out.println("Strategy harmonic: mean = " + mean.getMean());


}
