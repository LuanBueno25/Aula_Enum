package Aula_Enum;

public class PrincipalCarro {

	public static void main(String[] args) {
		for(CarroEnum recebeCarro : CarroEnum.values()) {
			System.out.println("As marcas de carros são: " + recebeCarro);
		}

	}

}
