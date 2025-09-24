package LB1;

public class Handler {

	public static void main(String[] args) {
		//Знайти периметр и площу прямокутного трикутника, якщо задані 
		//довжини його катетів.
		
		double k1, k2, g, P, S;  //k1 - перший катет, k2 - другий катет, g - гіпотенуза, P - периметр, S - площа
		k1 = 16.5; k2 = 6;       //задаємо довжини катетів
		if(k1 < 0 || k2 < 0) {
			System.out.println("Катети не можуть бути від'ємними"); 
			return;
		}
		g = Math.sqrt(k1 * k1 + k2 * k2);    //Рахуємо за теоремою Піфагора гіпотенузу 
		P = k1 + k2 + g;                     //Знаходимо периметр
		S = (k1 * k2) / 2;                   //та площу
		System.out.println("Периметр = " + P);
		System.out.println("Площа = " + S);
	}
	

}
