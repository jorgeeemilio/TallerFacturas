package es.studium.TallerFacturas;

public class Principal
{
	public static void main(String[] args)
	{
		Modelo modelo = new Modelo();
		VistaLogin login = new VistaLogin(); // Vista
		new Controlador(modelo, login);
	}
}