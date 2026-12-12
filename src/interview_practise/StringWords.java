package interview_practise;

public class StringWords {

	public static void main(String[] args) {
		String[] words = {"Hello, heLLo, hELlo"};
		//convert all into caps
		for(String str: words) {
			System.out.println(str.toUpperCase());
		}
			//to modify array
			for(int i=0; i<words.length;i++) {
				words[i]=words[i].toUpperCase();
			}
			for(String s: words)
			System.out.println(s);
		}

	}

