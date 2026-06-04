package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest
{
    private ProductoMenu hamburguesa;
    private ProductoMenu papas;

    @BeforeEach
    void setUp( )
    {
        hamburguesa = new ProductoMenu( "Hamburguesa Sencilla", 12000 );
        papas = new ProductoMenu( "Papas Medianas", 5000 );
    }

    @Test
    void testGetNombre( )
    {
        assertEquals( "Hamburguesa Sencilla", hamburguesa.getNombre( ) );
        assertEquals( "Papas Medianas", papas.getNombre( ) );
    }

    @Test
    void testGetPrecio( )
    {
        assertEquals( 12000, hamburguesa.getPrecio( ) );
        assertEquals( 5000, papas.getPrecio( ) );
    }

    @Test
    void testGetPrecioProductoGratis( )
    {

        ProductoMenu gratis = new ProductoMenu( "Agua", 0 );
        assertEquals( 0, gratis.getPrecio( ) );
    }

    @Test
    void testGenerarTextoFacturaContieneNombre( )
    {
        String factura = hamburguesa.generarTextoFactura( );
        assertTrue( factura.contains( "Hamburguesa Sencilla" ) );
    }

    @Test
    void testGenerarTextoFacturaContienePrecio( )
    {
        String factura = hamburguesa.generarTextoFactura( );
        assertTrue( factura.contains( "12000" ) );
    }

    @Test
    void testGenerarTextoFacturaFormatoConSaltoDeLinea( )
    {
        String factura = papas.generarTextoFactura( );
        assertTrue( factura.contains( "\n" ) );
    }
}