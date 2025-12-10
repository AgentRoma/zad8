public class StrategyHarmonic extends Strategy{

    @Override
    public double getMean(double[] data){
        double denom = 0.0;
        for(double x : data){
            denom += 1.0 / x;
        }
        return data.length / denom;
    }
}
