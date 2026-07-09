package Inventário;


public class Inventário {
	public static void main( String[]args) {
	int [] dano = {45,89,32,104,12,77};
	int valor = dano[0];	
	int [] lista = {10,5,20,2,8};
	int [] vidaGrupo = {20,50,60,10,80};
	int pocaodecura = 50;
	
		int somaTotal = 0;
		for (int i=0;i<lista.length;i++){
		
			somaTotal= somaTotal + lista[i];
		
		}
			System.out.println(somaTotal);

		for (int i=0;i<dano.length;i++){
				
				if(dano[i]>valor) {
					
					valor = dano[i];
				}
				}
		System.out.println(valor);
		double recompensaFinal = calcularRecompensa(150.0, 1.5);
        System.out.println("Recompensa calculada: " + recompensaFinal);
        
        cura.curaGrupo(vidaGrupo, pocaodecura);
        
        }
		
	
	public static double calcularRecompensa(double ouroBase, double multiplicador) {
		return ouroBase * multiplicador;
	}
	

}


