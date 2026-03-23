package tareaAcumuladores;

public class Acumuladores {

	public boolean todosMultiplosEnAlgunaFila(int[][] mat, int num) {
		if (num <= 0) {
			return false;
		}
		boolean hayFila = false;
		for (int f = 0; f < mat.length; f++) {
			boolean todosMultiplos = true;
			for (int c = 0; c < mat[f].length; c++) {
				todosMultiplos &= (mat[f][c] % num == 0);
			}
			hayFila |= todosMultiplos;
		}
		return hayFila;
	}

	public boolean hayInterseccionPorFila(int[][] mat1, int[][] mat2) {

		if (mat1.length != mat2.length || mat1.length == 0 || mat2.length == 0) {
			return false;
		}

		boolean hayInterseccion = true;

		for (int f = 0; f < mat1.length; f++) {
			boolean interceptan = false;
			for (int c1 = 0; c1 < mat1[f].length; c1++) {
				for (int c2 = 0; c2 < mat2[f].length; c2++) {
					interceptan |= (mat1[f][c1] == mat2[f][c2]);
				}
			}
			hayInterseccion &= interceptan;
		}
		return hayInterseccion;
	}

	public boolean algunaFilaSumaMasQueLaColumna(int[][] mat, int nColum) {

		if (mat.length == 0 || nColum < 0 || nColum >= mat[0].length) {
			return false;
		}

		boolean haySumaMayor = false;

		int sumaColumna = 0;
		for (int f = 0; f < mat.length; f++) {
			sumaColumna += mat[f][nColum];
		}

		for (int f = 0; f < mat.length; f++) {
			int sumaFila = 0;
			for (int c = 0; c < mat[f].length; c++) {
				sumaFila += mat[f][c];
			}

			haySumaMayor |= (sumaFila > sumaColumna);

		}

		return haySumaMayor;

	}

	public boolean hayInterseccionPorColumna(int[][] mat1, int[][] mat2) {

		if ((mat1.length == 0 || mat2.length == 0) || (mat1[0].length != mat2[0].length)) {
			return false;
		}

		boolean todasLasColInterseccion = true;

		for (int c = 0; c < mat1[0].length; c++) {

			boolean hayInterseccion = false;

			for (int f1 = 0; f1 < mat1.length; f1++) {

				for (int f2 = 0; f2 < mat2.length; f2++) {

					hayInterseccion |= (mat2[f2][c] == mat1[f1][c]);

				}
			}
			todasLasColInterseccion &= hayInterseccion;
		}
		return todasLasColInterseccion;
	}
}
