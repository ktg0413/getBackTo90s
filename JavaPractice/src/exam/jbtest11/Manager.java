package jbtest11;
// modify the code below to use Employee class as its super class 
// and implement jobDescription() method

public class Manager extends Employee{
    Manager(String n) {
        super(n);
        super.setLevel("managing people");
    }
    @Override
    public String jobDescription() {
        return level;
    }
}
