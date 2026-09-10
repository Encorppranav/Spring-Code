package services;

public class SpringBoot implements ICourse
{
    public SpringBoot()
    {
        super();
        System.out.println("Springboot bean created");
    }

    @Override
    public Boolean getTheCourse(Double amount)
    {
        System.out.println("SpringBoot Course purchased and the price paid is "+ amount);
        return true;
    }

}