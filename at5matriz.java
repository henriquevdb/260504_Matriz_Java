package matrizes;

import java.util.Scanner;

public class at5matriz {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int a[][] = new int [3][3];
		int b[][] = new int [3][3];
		int c[][] = new int [3][3];
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.print("Valor da casa a["+ i +"]["+ j +"]: ");
				a[i][j] = teclado.nextInt();
			}
		}
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.print(a[i][j] + "\t");
			}
			System.out.print("\n");
		}
		
		System.out.println("\n----------------------------------\n");
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.print("Valor da casa b["+ i +"]["+ j +"]: ");
				b[i][j] = teclado.nextInt();
			}
		}
		for(int i=0;i<b.length;i++) {
			for(int j=0;j<b[i].length;j++) {
				System.out.print(b[i][j] + "\t");
			}
			System.out.print("\n");
		}
		
		System.out.println("\n----------------------------------\n");
		
		for(int i=0;i<c.length;i++) {
			for(int j=0;j<c[i].length;j++) {
				System.out.print("Valor da casa c["+ i +"]["+ j +"]: ");
				c[i][j] = a[i][j]+b[i][j];
				System.out.print(c[i][j] + "\n");
			}
		}
		for(int i=0;i<c.length;i++) {
			for(int j=0;j<c[i].length;j++) {
				System.out.print(c[i][j] + "\t");
			}
			System.out.print("\n");
		}
		
		
		
	}
}
