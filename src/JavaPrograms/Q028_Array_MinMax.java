/*Assignment - Arrays
 -------------------
 WAP to find biggest, second biggest, smallest and second smallest from the given array
 
 int[] n = {5,8,6,4,7};
 
 output
 ------
 Big = 8
 Second Big = 7
 Small = 4
 Second Small = 5*/


package JavaPrograms;

public class Q028_Array_MinMax {

	public static void main(String[] args) {
		int[] n = {5, 8, 6, 4, 7};

        int big = Integer.MIN_VALUE;
        int secondBig = Integer.MIN_VALUE;

        int small = Integer.MAX_VALUE;
        int secondSmall = Integer.MAX_VALUE;

        for (int i = 0; i < n.length; i++) {

            // Biggest & Second Biggest
            if (n[i] > big) {
                secondBig = big;
                big = n[i];
            } else if (n[i] > secondBig && n[i] != big) {
                secondBig = n[i];
            }

            // Smallest & Second Smallest
            if (n[i] < small) {
                secondSmall = small;
                small = n[i];
            } else if (n[i] < secondSmall && n[i] != small) {
                secondSmall = n[i];
            }
        }

        System.out.println("Big = " + big);
        System.out.println("Second Big = " + secondBig);
        System.out.println("Small = " + small);
        System.out.println("Second Small = " + secondSmall);

	}

}
