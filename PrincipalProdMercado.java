package Aula_Enum;

public class PrincipalProdMercado {

	public static void main(String[] args) {
		for(ProdutosmercadoEnum recebeProduto : ProdutosmercadoEnum.values()) {
			System.out.println("Os produtos do mercado são: " + recebeProduto);
		}

	}

}
