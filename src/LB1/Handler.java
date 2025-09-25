package LB1;
import java.util.*;
public class Handler {

	public static void main(String[] args) {
		//Знайти периметр и площу прямокутного трикутника, якщо задані 
		//довжини його катетів.
		//k1 - перший катет, k2 - другий катет, g - гіпотенуза, P - периметр, S - площа
		double k1, k2;
		double g, P, S;
		Scanner cin = new Scanner(System.in);
		System.out.print("Введіть значення першого катету: ");
		k1 = cin.nextDouble();  
		System.out.print("Введіть значення другого катету: ");    //задаємо довжини катетів
		k2 = cin.nextDouble();
		if(k1 <= 0 || k2 <= 0) {
			System.out.println("Катети не можуть бути від'ємними та дорівнювати нулю"); 
			return;
		}
		g = Math.sqrt(k1 * k1 + k2 * k2);    //Рахуємо за теоремою Піфагора гіпотенузу 
		P = k1 + k2 + g;                     //Знаходимо периметр
		S = (k1 * k2) / 2;                   //та площу
		System.out.println("Периметр = " + P);
		System.out.println("Площа = " + S);
	}
	

}
