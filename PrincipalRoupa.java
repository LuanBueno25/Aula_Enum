package Aula_Enum;

public class PrincipalRoupa {

	public static void main(String[] args) {
		for(MarcaRoupaEnum recebeRoupa : MarcaRoupaEnum.values()) {
			System.out.println("As marcas de roupa são: " + recebeRoupa);
		}

	}

}
