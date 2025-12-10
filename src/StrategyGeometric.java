public class StrategyGeometric extends Strategy{

    @Override
    public double getMean(double[] data){
        double multip = 1.0;
        for(double x : data){
            multip *= x;
        }
        return Math.pow(multip, 1.0/ data.length);
    }
}
