package uniandes.dpoo.swing.interfaz.mapa;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.HashMap;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelMapaVisualizar extends JPanel
{
    /**
     * La etiqueta donde se dibuja el mapa y se hacen las señales de los restaurantes
     */
    private JLabel labMapa;

    /**
     * La lista de restaurantes que se están dibujando en el mapa
     */
    private List<Restaurante> restaurantes;

    public PanelMapaVisualizar( )
    {
        this.labMapa = new JLabel( new ImageIcon( "./imagenes/mapa.png" ) );
        labMapa.setBorder( new LineBorder( Color.DARK_GRAY ) );
        add( labMapa, BorderLayout.CENTER );
    }

    public HashMap<String, int[]> getPos() {
    	HashMap<String, int[]> pos = new HashMap<>();
    	for(Restaurante rest : restaurantes) {
    		pos.put(rest.getNombre(), new int[] {rest.getX(), rest.getY()});
    	}
    	return pos;
    }
    
    @Override
    public void paint( Graphics g )
    {
        super.paint( g );
        Graphics2D g2d = ( Graphics2D )g;

     // TODO completar y hacer que se vean los nombres de todos los restaurantes en el mapa
        if(restaurantes != null ) {
        	HashMap<String, int[]> pos = getPos();
        	for(Restaurante rest : restaurantes) {
        		int[] posiciones = pos.get(rest.getNombre());
        		g2d.fillOval(posiciones[0] - 3, posiciones[1] - 3, 7, 7);
        		g2d.setColor(Color.red);
        	}
        	for(Restaurante rest : restaurantes) {
        		int[] posiciones = pos.get(rest.getNombre());
        		g2d.drawString(rest.getNombre(), posiciones[0], posiciones[1]);
        		g2d.setColor(Color.black);
        	}
        }
    }

    /**
     * Actualiza la lista de restaurantes y llama al método repaint() para que se actualice el mapa
     * @param nuevosRestaurantes
     */
    public void actualizarMapa( List<Restaurante> nuevosRestaurantes )
    {
        if( restaurantes != null )
        {
            this.restaurantes.clear( );
            this.restaurantes.addAll( nuevosRestaurantes );
        }
        else
        {
            this.restaurantes = nuevosRestaurantes;
        }
        repaint( );
    }
}
