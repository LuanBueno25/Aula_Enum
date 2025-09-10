package Aula_Enum;

public class PrincipalDisciplinas {

	public static void main(String[] args) {
		for(DisciplinasEnum recebeDisciplinas : DisciplinasEnum.values()) {
			System.out.println("As disciplinas do SESI são: " + recebeDisciplinas);
		}

	}

}
