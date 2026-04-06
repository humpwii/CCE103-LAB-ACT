
package pogi;
import java.util.*;
public class pogitalaga {

	public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

int numbers[][]= {{100,200,300,400},{10,20,30,40},{1,2,3,4},{5,15,30,90}};
//print the current 2d array
for(int i=0; i<numbers.length; i++) {
	for (int j=0; j<numbers[i].length; j++) {
	System.out.print(numbers [i][j]+" ");
	}
	System.out.println(" ");
		}
System.out.println();

//find index of number 15
//update 15 -> 99
for(int i=0; i<numbers.length; i++) {
	for (int j=0; j<numbers[i].length; j++) {
		if (numbers[i][j] == 15) {
			System.out.println("number 15 found at indices "+i+" & "+j);
			numbers[i][j]= 99;
		}
	}
}
System.out.println();
	
//updated array
	
	for(int i11=0; i11<numbers.length; i11++) {
		for (int j1=0; j1<numbers[i11].length; j1++) {
		System.out.print(numbers [i11][j1]+" ");
		}
		System.out.println(" ");
			}
}

	}





