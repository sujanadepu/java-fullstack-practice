package JavaPrograms;
//WAP to display multiplication tables from 1 to 10
public class Q022_Display_Multiplication_Tables_from_1_to_10 {

	public static void main(String[] args) {
		for (int i = 1; i <= 10; i++) {
            System.out.println("Multiplication Table of " + i);

            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " * " + j + " = " + (i * j));
            }

            System.out.println();
        }
    

	}

}
