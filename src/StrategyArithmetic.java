public class StrategyArithmetic extends Strategy{

    @Override
    public double getMean(double[] data){
        double sum = 0.0;
        for(double x : data){
            sum += x;
        }
        return sum / data.length;
    }
}
