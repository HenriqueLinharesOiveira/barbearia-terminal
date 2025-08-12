package barbearia;




public class Main {

	public static void main(String[] args){
		
		try {
			barbearia.view.Menu.exibirMenu();
		}catch(Exception e){
			System.out.println("Erro: " + e.getMessage());
		}
		
	}
}
