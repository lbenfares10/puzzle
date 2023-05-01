package demoPackage;

import vue.vueConsole.ConsoleVue;
import model.*;

public class Demo
{
public static void main(String[] args)
	{
		
		Taquin tq=new Taquin(3,3);
		tq.afficherEtat();
		//System.out.println(""+tq.estRanger());
		/*tq.gauche();
		tq.gauche();
		//tq.gauche();
		//tq.droite(); 
		tq.afficherEtat();
		tq.haut();
		tq.droite(); 
		tq.haut();
		tq.bas();
		tq.bas();
		tq.gauche();
		tq.bas();
		tq.afficherEtat();*/

		
		/*tq.haut();
		tq.haut();
		tq.afficherEtat();
		tq.haut();
		tq.afficherEtat();
		
		tq.droite();
		tq.afficherEtat();

		tq.droite();
		tq.afficherEtat();
		
		tq.bas();tq.afficherEtat();
		
		tq.melanger(7);
		System.out.println("");
		tq.afficherEtat();
		System.out.println(""+tq.estRanger());*/
		
		
		ConsoleVue v = new ConsoleVue(3,3);
		v.Jeu();
	
		
		
	
		
		
		
		
		
	}
}

