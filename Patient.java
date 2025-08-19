package DiabetesManagement;
class Patient{
    private String name;
    private int age;
    private double sugarLevel;

    public Patient(String name, int age, double sugarLevel) 
{
        this.name = name;
        this.age = age;
        this.sugarLevel = sugarLevel;
    }

    public String getName()
	{
        	return name;
    	}

    public int getAge()
	{
        return age;
    	}

    public double getSugarLevel()
	{
        return sugarLevel;
    }
}