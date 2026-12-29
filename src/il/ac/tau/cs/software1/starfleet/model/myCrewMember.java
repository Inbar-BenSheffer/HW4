package il.ac.tau.cs.software1.starfleet.model;
import java.util.Objects;

public class myCrewMember implements CrewMember {
    protected  String name;
    protected  int age;
    protected int yearsInService;


    public myCrewMember(String name, int age, int yearsInService)
    {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

	public String getName()
    {
        return this.name;
    }


	public int getAge()
    {
        return this.age;
    }


	public int getYearsInService()
    {
        return this.yearsInService;
    }

    @Override
    public boolean equals(Object other)
    {
        if (other == this)
        {
            return true;
        }

        if (!(other instanceof myCrewMember)){
            return false;
        }
        
        myCrewMember otherCewMember = (myCrewMember)other;
        return this.getName() == otherCewMember.getName();

        
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(this.name);
    }

}
