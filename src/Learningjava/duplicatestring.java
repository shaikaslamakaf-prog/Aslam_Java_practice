package Learningjava;

public class duplicatestring {
	
	public static void main(String[] args)
	{
		String str="iam hshaikaslam";
		
		//Converts given string into character array  
	//	char[] s= str.toCharArray();
		int count;
		for(int i=0;i<str.length();i++)
		{
			for(int j=i+1;j<str.length();j++)
			{
				if(str.charAt(i) == str.charAt(j))
				{
					System.out.println(str.charAt(i));
					break;
				}
				
			}
			
		}
	}

}
