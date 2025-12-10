public class Mean{

    private Strategy strategy;
    private double[] data;

    public Mean(double[] data){
        this.data = data;
    }

    public void setStrategy(Strategy strategy){
        this.strategy = strategy;
    }
    public double getMean(){
        return strategy.getMean(data);
    }
}
