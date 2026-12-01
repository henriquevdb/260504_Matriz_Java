package matrizes;

import java.util.Scanner;

public class at3matriz {
	
	public static void main(String[] args) {
	int matriz[][] = new int [3][4];
	Scanner teclado = new Scanner(System.in);
	
	for(int i=0;i<matriz.length;i++) {
		for(int j=0;j<matriz[i].length;j++) {
			System.out.print("valor da matriz["+i+"]["+j+"]: ");
			matriz[i][j] = teclado.nextInt();
			}
		}
	
	System.out.print("\n");
		
	for(int i=0;i<matriz.length;i++) {
		for(int j=0;j<matriz[i].length;j++) {
			System.out.print(matriz[i][j] + "\t");
			}
		System.out.print("\n");
		}
	}
}
