package matrizes;

public class teste {
	
	public static void main(String[] args) {
	int matriz[][] = new int [4][5];
	
	for(int i=0;i<matriz.length;i++) {
		for(int j=0;j<matriz[i].length;j++) {
			matriz[i][j]=1;
			System.out.print(matriz[i][j] + "\t");

			}
		System.out.print("\n");
		}
	}
}
