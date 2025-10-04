package day1;

public class Stock {

	String name;
    int value;

		    public Stock(String StockName, int StockValue)
		    {
		        name = StockName;
		        value = StockValue;
		    }

		    public void displayInfo() 
		    {
		        System.out.println("StockName: " + name);
		        System.out.println("StockValue: " + value);
		    }
		    
		    public static void main(String[] args) 
		    {
		        Stock p1 = new Stock("Reliance", 1500);
		        p1.displayInfo();
		    }
		


	}


