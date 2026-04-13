
public class Main {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mamifero cachorro = new Mamifero ();
		cachorro.nome = "Sheik";
		cachorro.idade = 8;
		cachorro.peso = 11.300;
		cachorro.sexo = "Macho";
		cachorro.cor = "Branquinho dourado";
		
		System.out.println(cachorro.nome);
		System.out.println(cachorro.idade);
		System.out.println(cachorro.peso);
		System.out.println(cachorro.sexo);
		System.out.println(cachorro.cor);
		
		
		Mamifero morcego = new Mamifero ();
		morcego.nome = "Bruce";
		morcego.idade = 2;
		morcego.peso = 0.95;
		morcego.sexo = "Macho";
		morcego.cor = "Cinza";
		
		System.out.println(morcego.nome);
		System.out.println(morcego.idade);
		System.out.println(morcego.peso);
		System.out.println(morcego.sexo);
		System.out.println(morcego.cor);
		
		
		Bovino vaca = new Bovino ();
		vaca.nome = "Lurdes";
		vaca.idade = 5;
		vaca.peso = 450;
		vaca.sexo = "Fêmea";
		vaca.cor = "Branca";
		vaca.raca = "Nelore";
		vaca.finalidade = "Extração de leite";
		vaca.origem = "Índia";
		
		System.out.println(vaca.nome);
		System.out.println(vaca.idade);
		System.out.println(vaca.peso);
		System.out.println(vaca.sexo);
		System.out.println(vaca.cor);
		System.out.println(vaca.raca);
		System.out.println(vaca.finalidade);
		System.out.println(vaca.origem);
			
			
	}

	/* (non-Java-doc)
	 * @see java.lang.Object#Object()
	 */
	public Main() {
		super();
	}

}