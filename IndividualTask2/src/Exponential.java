import java.math.*;

public class Exponential implements Progression{
    double first, step;
    Exponential(double first, double step)
    {
        this.first=first;
        this.step=step;
    }
    public double getFirst()
    {
        return first;
    }
    public void setFirst(double newFirst)
    {
        first=newFirst;
    }
    public double getStep()
    {
        return step;
    }
    public void setStep(double newStep)
    {
        step=newStep;
    }

    @Override
    public double getJthElem(int j) {
        return first*Math.pow(step,j-1);
    }

    @Override
    public double JthSum(int j) {
        return first*(1-Math.pow(step,j))/(1-step);
    }

    public String toString() {
        return "Геом. прогрессия с первым членом "+first+" и шагом "+step;
    }
}
