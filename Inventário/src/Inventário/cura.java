package Inventário;

public class cura {

		public static void curaGrupo(int [] vidaGrupo, int cura) {
			for(int u=0;u<vidaGrupo.length;u++){
				cura=20 + vidaGrupo[u];
				System.out.println("o personagen foi curado e ficou com:"+cura);
			}
			
		}
	}


