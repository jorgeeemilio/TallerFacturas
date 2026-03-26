package es.studium.TallerFacturas;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;

public class Controlador extends WindowAdapter implements ActionListener
{
	private Modelo modelo;
	private VistaLogin login;

	// Constructor
	public Controlador(Modelo m, VistaLogin vl)
	{
		this.modelo = m;
		this.login = vl;
		login.ventana.addWindowListener(this);
		login.dlgDialogo.addWindowListener(this);
		login.btnAceptar.addActionListener(this);
		login.btnLimpiar.addActionListener(this);
	}

	public Modelo getModelo()
	{
		return this.modelo;
	}

	public void setModelo(Modelo modelo)
	{
		this.modelo = modelo;
	}

	public VistaLogin getLogin()
	{
		return this.login;
	}

	public void setLogin(VistaLogin login)
	{
		this.login = login;
	}
	@Override
	public void windowClosing(WindowEvent e)
	{
		if(login.dlgDialogo.isActive())
		{
			login.dlgDialogo.setVisible(false);
		}
		else
		{
			System.exit(0);
		}
	}
	@Override
	public void actionPerformed(ActionEvent evento)
	{
		if(evento.getSource().equals(login.btnAceptar))
		{
			String usuarioDado = login.txtUsuario.getText();
			String claveDada = login.txtClave.getText();
			// Conectar a la BD gestion
			Connection conexion = modelo.conectar();
			// Hacer consulta
			int respuesta = modelo.comprobarCredenciales(usuarioDado, claveDada);
			modelo.desconectar(conexion);
			if(respuesta == 0)
			{
				System.out.println("Tipo 0: Administrador");
				login.ventana.dispose();
				new MenuPrincipal(respuesta);
			}
			else if(respuesta == 1)
			{
				System.out.println("Tipo 1: Básico");
				login.ventana.dispose();
				new MenuPrincipal(respuesta);
			}
			else
			{
				login.dlgDialogo.setVisible(true);
			}
		}
		else if(evento.getSource().equals(login.btnLimpiar))
		{
			login.txtUsuario.setText("");
			login.txtClave.setText("");
			login.txtUsuario.requestFocus();
		}
	}
}
