public class Linear implements Progression{
    double first, step;
    Linear(double first, double step)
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
        return first+step*(j-1);
    }

    @Override
    public double JthSum(int j) {
        return ((2*first+step*(j-1))/2)*j;
    }

    public String toString() {
        return "Арифм. прогрессия с первым членом "+first+" и шагом "+step;
    }
}
