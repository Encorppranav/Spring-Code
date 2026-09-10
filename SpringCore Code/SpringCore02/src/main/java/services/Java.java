package services;


public class Java implements ICourse  {


    public Java()
    {
        super();
        System.out.println("Java bean created");
    }

    @Override
    public Boolean getTheCourse(Double amount)
    {
        System.out.println("Java Course purchased and the price paid is "+ amount);
        return true;
    }

}