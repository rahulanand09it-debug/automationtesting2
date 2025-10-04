package ExceptionHandlingDemo2;

public class trycatch2 {

	public static void main(String[] args) {

      String st=null;
      try
      {
      System.out.println(st.length());
      }
      catch(Exception e)
      {
    	  //e.printStackTrace();
      }
      System.out.println("compilation continues...");
	}

}
