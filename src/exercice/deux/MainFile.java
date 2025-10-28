package exercice.deux;

import java.util.*;

public class MainFile {
	public static void main(String[] args) {
		
		List<Integer> nums = FileUtil.readNumbers("exercice/deux/numbers.txt");

		
		System.out.println("Nombres lus : " + nums);
	}

}
