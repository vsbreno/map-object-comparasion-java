package application;

import java.util.Map;
import java.util.TreeMap;

public class Program {

	public static void main(String[] args) {

		Map<String, String> cookies = new TreeMap<>();
		
		cookies.put("username", "Maria");
		cookies.put("phone", "99886655");
		cookies.put("email", "maria@gmail.com");

		cookies.remove("email");
		cookies.put("phone", "99778866");
		
		System.out.println("Contains 'phone' key: " + cookies.containsKey("phone"));
		System.out.println("Phone number: " + cookies.get("phone"));
		System.out.println("Email (doesnt exist): " + cookies.get("email"));
		System.out.println("Size: " + cookies.size());
		
		System.out.println("\nALL COOKIES:");
		for (String key : cookies.keySet()) {
			
			System.out.println(key + ": " + cookies.get(key));
		}
		
	}

}
