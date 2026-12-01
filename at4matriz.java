package matrizes;

import java.util.Scanner;

public class at4matriz {
	
	public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	System.out.print("tamanho da ordem da matriz: ");
	int tamanho = teclado.nextInt();
	int matriz[][] = new int [tamanho][tamanho];
	
	for(int i=0;i<matriz.length;i++) {
		for(int j=0;j<matriz[i].length;j++) {
			if(j>i) {
				matriz[i][j]=0;
			}
			else {
				matriz[i][j]=i+j;
			}
			System.out.print(matriz[i][j] + "\t");
			}
		System.out.print("\n");
		}
	}
}