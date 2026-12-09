package interview_practise;

import java.util.HashMap;
import java.util.Map;

public class StringOccurance {

	public static void main(String[] args) {
		String s="aslamdghcvdffvbvf";
		char[] c= s.toCharArray();
		Map<Character, Integer> map = new HashMap<>();
		for(char ch : c) {
//		if(map.containsKey(ch))
//			map.put(ch, map.get(ch)+1);
//			else
//				map.put(ch, 1);
			
			//using getOrDefault() method
			map.put(ch, map.getOrDefault(ch, 0)+1);
	
		}
		System.out.println(map);

	}

}
