package Aula_Enum;

public class PrincipalNome {

	public static void main(String[] args) {
		for(NomesEnum recebeNome : NomesEnum.values()) {
			System.out.println("Os nomes são: " + recebeNome);
		}

	}

}
