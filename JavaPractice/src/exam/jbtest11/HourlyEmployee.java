package jbtest11;
// modify the code below to use Employee class as its super class 
// and implement jobDescription() method

public class HourlyEmployee extends Employee{
    HourlyEmployee(String n) {
        super(n);
        super.setLevel("work hourly");
    }
    @Override
    public String jobDescription() {
        return level;
    }
}
