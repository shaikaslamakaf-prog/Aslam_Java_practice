package Learningjava;

import java.util.Arrays;

public class duplicateWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s= "Aslam loves learning Aslam loves coding Aslam learning coding";
		s.toLowerCase();
		String[] words= s.split(" ");
		System.out.println(Arrays.toString(words));
		int count;
		for(int i=0;i<words.length;i++)
		{
			count=1;
			for(int j=i+1;j<words.length;j++)
			{
				if(words[i].equals(words[j]))
				{
					count++;
					words[j]="0";
				}
			}
			if(count >1 && words[i]!="0")
			{
				System.out.println(words[i]);
			}
		}
		

	}

}
