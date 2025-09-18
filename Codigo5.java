import java.util.Scanner; //Se importa el scanner

/*Se pide que se ingrese un número, el código arrojará si es un número afortunado o no*/

public class Codigo5 {

	public static void main(String[] args) { //Se agregó  el método main 
	    Scanner s = new Scanner(System.in); //Se indica que va a escanear
	    System.out.print("Introduzca un número: "); //Se cambia ' por "
	    int ni = s.nextInt(); //Se cambia String por int
	    int c = ni;
	    
	    int afo = 0;
	    int noAfo = 0;
	    
	    while (ni > 0) {
		  int digito = (int)(ni % 10);
	      if ((digito == 3) || (digito == 7) || (digito == 8) || (digito == 9)) {
			afo++;
	      } else {
			noAfo++;
	      }//Se cambia la llave para cerrar
		  ni /= 10;
	    }

	    if (afo > noAfo) {
	      System.out.println("El " + c + " es un número afortunado.");//Se agrega la t a println
	    } else {
	      System.out.println("El " + c + " no es un número afortunado.");
	    }
	    
	  
	  
	    s.close();//se cierra el scanner
	    
	}//main
}//class