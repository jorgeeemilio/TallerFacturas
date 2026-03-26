package es.studium.TallerFacturas;

import java.awt.Button;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;

public class MenuPrincipal 
{
	Frame ventana = new Frame("Principal");
	Button btnSalir = new Button("Salir");
	
	int tipo;
	
	public MenuPrincipal(int t)
	{
		tipo = t;
		ventana.setLayout(new FlowLayout());
		ventana.setSize(500,200);
		if(tipo == 0)
		{
			ventana.add(btnSalir);
		}
		ventana.setBackground(Color.cyan);
		ventana.setLocationRelativeTo(null);
		ventana.setResizable(false);
		ventana.setVisible(true);
	}
}
