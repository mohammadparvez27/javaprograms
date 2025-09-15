package Module1.Basicjava;

public class AmazonProgramCon 
	{
		AmazonProgramCon()
		{
			System.out.println("Contructor1");
		}

		AmazonProgramCon(int a)
		{
			System.out.println(a);
			System.out.println("Contructor2");
		}
		
		AmazonProgramCon(String name)
		{
			System.out.println("Contructor 3");
		}
		AmazonProgramCon(String name,int age)
		{
			System.out.println("Contructor 4");
		}
	public static void main(String[] args)
		 {
		// TODO Auto-generated method stub
 // AmazonProgramCon a=new AmazonProgramCon(); /////this is the syntax to create an Object  and "new" is a keyword in java 
///  AmazonProgramCon b=new AmazonProgramCon(100); or
  
  new AmazonProgramCon(); /////this is the syntax to create an Object  and "new" is a keyword in java 
  new AmazonProgramCon(100);
  new AmazonProgramCon("mohammad");
  new AmazonProgramCon("mohammad",18);
  
	}

}


//Scanner-class
//Scanner()-Constructor

//AmazonProgram-Class
//AmazonProgram()-Constructor