package es.studium.TallerFacturas;

import java.awt.Button;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;

public class VistaLogin
{
	// Atributos
	Frame ventana = new Frame("Login");

	Label lblUsuario = new Label("Usuario:");
	Label lblClave = new Label("Clave:");
	TextField txtUsuario = new TextField(20);
	TextField txtClave = new TextField(20);
	Button btnAceptar = new Button("Aceptar");
	Button btnLimpiar = new Button("Limpiar");

	Dialog dlgDialogo = new Dialog(ventana, "Error", true);
	Label lblMensaje = new Label("Credenciales Incorrectas");
	
	public VistaLogin()
	{
		ventana.setLayout(new FlowLayout());
		
		ventana.setSize(350,130);
		ventana.add(lblUsuario);
		ventana.add(txtUsuario);
		ventana.add(lblClave);
		txtClave.setEchoChar('*');
		ventana.add(txtClave);
		ventana.add(btnAceptar);
		ventana.add(btnLimpiar);
		ventana.setBackground(Color.pink);
		ventana.setLocationRelativeTo(null);
		ventana.setResizable(false);
		ventana.setVisible(true);
		
		dlgDialogo.setLayout(new FlowLayout());
		dlgDialogo.setSize(200,80);
		dlgDialogo.add(lblMensaje);
		dlgDialogo.setResizable(false);
		dlgDialogo.setLocationRelativeTo(null);
	}
}
