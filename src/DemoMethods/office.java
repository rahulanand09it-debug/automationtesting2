package DemoMethods;

public class office {

	
	
		public void hr()
		{
			System.out.println("Hr deprt");
		}
		
	    void engineering()
		{
			System.out.println("Engineering deprt");
		}
	    
	    private void it()
	    {
	    	System.out.println("IT deprt");
	    }
	    protected void admin()
	    {
	    	System.out.println("Admin deprt");
	    }
	    
		public static void main(String[] args) 
		{
			office of=new office();
			of.hr();
			of.engineering();
			of.it();
			of.admin();
		}
			

	}
