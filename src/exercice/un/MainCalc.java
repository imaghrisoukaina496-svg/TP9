package exercice.un;

public class MainCalc {

	public static void main(String[] args) {
		Calculator calc = new Calculator();

		try {

			System.out.println("20 / 2 = " + calc.div(20, 2));

			System.out.println("15 / 0 = " + calc.div(15, 0));

		} catch (ArithmeticException ex) {
			System.err.println("Erreur de calcul : " + ex.getMessage());

		} finally {

			System.out.println("Fin du calcul.");
		}

	}

}
