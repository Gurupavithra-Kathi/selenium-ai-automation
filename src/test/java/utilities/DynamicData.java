package utilities;
import org.testng.annotations.DataProvider;

import com.github.javafaker.Faker;
public class DynamicData {
	static Faker fake=new Faker();
public void randomName() {
	fake.name().fullName();
}
public static String email() {
	String email=fake.internet().emailAddress();
	return email;
}
public static String phoneNumber() {
	String phoneno=fake.phoneNumber().cellPhone();
	return phoneno;
}
public static String password() {
	String pwd=fake.internet().password(8, 12, true, true, true);
	return pwd;
}
@DataProvider(name="loginWithFaker")
public static Object[][] loginWithFaker() {
	return new Object[][] {
		{email(),password()},{email(),password()},{email(),password()}
	};
}
}