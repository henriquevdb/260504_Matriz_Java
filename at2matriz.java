package matrizes;

public class at2matriz {
	
	public static void main(String[] args) {
	int matriz[][] = new int [4][4];
	
	for(int i=0;i<matriz.length;i++) {
		for(int j=0;j<matriz[i].length;j++) {
			if(i==j) {
				matriz[i][j]=1;
			}
			else if(i+j==2+1) {
				matriz[i][j]=2;
			}
			else {
				matriz[i][j]=0;
			}
			System.out.print(matriz[i][j] + "\t");

			}
		System.out.print("\n");
		}
	}
}
