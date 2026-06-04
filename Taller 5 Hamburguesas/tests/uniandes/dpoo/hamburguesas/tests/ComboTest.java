package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest
{
    private ProductoMenu hamburguesa;
    private ProductoMenu papas;
    private ProductoMenu gaseosa;
    private Combo comboSencillo;
    private Combo comboCompleto;

    @BeforeEach
    void setUp( )
    {
        hamburguesa = new ProductoMenu( "Hamburguesa Sencilla", 12000 );
        papas = new ProductoMenu( "Papas Medianas", 5000 );
        gaseosa = new ProductoMenu( "Gaseosa", 3000 );

        ArrayList<ProductoMenu> itemsSencillo = new ArrayList<>( );
        itemsSencillo.add( hamburguesa );
        itemsSencillo.add( papas );
        comboSencillo = new Combo( "Combo Sencillo", 0.10, itemsSencillo );

        ArrayList<ProductoMenu> itemsCompleto = new ArrayList<>( );
        itemsCompleto.add( hamburguesa );
        itemsCompleto.add( papas );
        itemsCompleto.add( gaseosa );
        comboCompleto = new Combo( "Combo Completo", 0.15, itemsCompleto );
    }

    @Test
    void testGetNombre( )
    {
        assertEquals( "Combo Sencillo", comboSencillo.getNombre( ) );
        assertEquals( "Combo Completo", comboCompleto.getNombre( ) );
    }

    @Test
    void testGetPrecioConDescuento( )
    {
        assertEquals( 15300, comboSencillo.getPrecio( ) );
    }

    @Test
    void testGetPrecioComboCompleto( )
    {
        assertEquals( 17000, comboCompleto.getPrecio( ) );
    }

    @Test
    void testGetPrecioSinDescuento( )
    {
        ArrayList<ProductoMenu> items = new ArrayList<>( );
        items.add( hamburguesa );
        Combo sinDescuento = new Combo( "Solo", 0.0, items );
        assertEquals( 12000, sinDescuento.getPrecio( ) );
    }

    @Test
    void testGetPrecioDescuentoTotal( )
    {
        ArrayList<ProductoMenu> items = new ArrayList<>( );
        items.add( papas );
        Combo gratis = new Combo( "Promo", 1.0, items );
        assertEquals( 0, gratis.getPrecio( ) );
    }

    @Test
    void testGenerarTextoFacturaContieneNombre( )
    {
        String factura = comboSencillo.generarTextoFactura( );
        assertTrue( factura.contains( "Combo Sencillo" ) );
    }

    @Test
    void testGenerarTextoFacturaContieneDescuento( )
    {
        String factura = comboSencillo.generarTextoFactura( );
        assertTrue( factura.contains( "0.1" ) );
    }

    @Test
    void testGenerarTextoFacturaContienePrecio( )
    {
        String factura = comboSencillo.generarTextoFactura( );
        assertTrue( factura.contains( "15300" ) );
    }
}