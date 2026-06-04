package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoAjustadoTest
{
    private ProductoMenu base;
    private ProductoMenu baseBarata;
    private ProductoAjustado ajustado;
    private ProductoAjustado ajustadoBarato;

    @BeforeEach
    void setUp( )
    {
        base = new ProductoMenu( "Hamburguesa Sencilla", 12000 );
        baseBarata = new ProductoMenu( "Agua", 0 );
        ajustado = new ProductoAjustado( base );
        ajustadoBarato = new ProductoAjustado( baseBarata );
    }

    @Test
    void testGetNombreEsIgualAlProductoBase( )
    {
        assertEquals( "Hamburguesa Sencilla", ajustado.getNombre( ) );
    }

    @Test
    void testGetNombreProductoBarato( )
    {
        assertEquals( "Agua", ajustadoBarato.getNombre( ) );
    }

    @Test
    void testGetPrecioSinModificacionesDebeSerIgualAlBase( )
    {

        assertEquals( 12000, ajustado.getPrecio( ) );
    }

    @Test
    void testGetPrecioProductoPrecioBase0( )
    {

        assertEquals( 0, ajustadoBarato.getPrecio( ) );
    }

    @Test
    void testGenerarTextoFacturaContieneNombreBase( )
    {
        String factura = ajustado.generarTextoFactura( );
        assertTrue( factura.contains( "Hamburguesa Sencilla" ) );
    }

    @Test
    void testGenerarTextoFacturaTieneSaltoDeLinea( )
    {
        String factura = ajustado.generarTextoFactura( );
        assertTrue( factura.contains( "\n" ) );
    }

    @Test
    void testGenerarTextoFacturaContienePrecio( )
    {
        String factura = ajustado.generarTextoFactura( );
        assertTrue( factura.contains( "12000" ) );
    }
}