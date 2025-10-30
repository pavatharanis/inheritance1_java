package inheritance1;

class Dad{
	int money = 2000;
}
class son extends Dad{
	
}

public class Mainclass {

	public static void main(String[] args) {
		son obj = new son();
		System.out.println(obj.money);

	}

}
