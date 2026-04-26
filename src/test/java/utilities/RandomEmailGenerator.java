package utilities;

public class RandomEmailGenerator {

	public static String generateRandomEmail() {
		// TODO Auto-generated method stub
		
		
		// Generate a random email address
		String characters = "abcdefghijklmnopqrstuvwxyz0123456789";
		StringBuilder email = new StringBuilder();
		for (int i = 0; i < 10; i++) {
			int index = (int) (Math.random() * characters.length());
			email.append(characters.charAt(index));
		}
		email.append("@gmail.com");
		return email.toString();
	}

}
