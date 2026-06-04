package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class PedidoTest
{
    private Pedido pedido;
    private ProductoMenu hamburguesa;
    private ProductoMenu papas;
    private ProductoMenu gaseosa;

    @BeforeEach
    void setUp( )
    {
        hamburguesa = new ProductoMenu( "Hamburguesa Sencilla", 12000 );
        papas = new ProductoMenu( "Papas Medianas", 5000 );
        gaseosa = new ProductoMenu( "Gaseosa", 3000 );
        pedido = new Pedido( "Juan Perez", "Calle 123" );
    }

    @Test
    void testGetNombreCliente( )
    {
        assertEquals( "Juan Perez", pedido.getNombreCliente( ) );
    }

    @Test
    void testGetIdPedidoEsNonNegativo( )
    {
        assertTrue( pedido.getIdPedido( ) >= 0 );
    }

    @Test
    void testPrecioTotalPedidoVacio( )
    {
        assertEquals( 0, pedido.getPrecioTotalPedido( ) );
    }

    @Test
    void testPrecioTotalConUnProductoMenu( )
    {
        pedido.agregarProducto( hamburguesa );
        assertEquals( 14280, pedido.getPrecioTotalPedido( ) );
    }

    @Test
    void testPrecioTotalConVariosProductosMenu( )
    {
        pedido.agregarProducto( hamburguesa );
        pedido.agregarProducto( papas );
        assertEquals( 20230, pedido.getPrecioTotalPedido( ) );
    }

    @Test
    void testPrecioTotalConProductoAjustadoSinModificaciones( )
    {
        ProductoAjustado aj = new ProductoAjustado( hamburguesa );
        pedido.agregarProducto( aj );
        assertEquals( 14280, pedido.getPrecioTotalPedido( ) );
    }

    @Test
    void testPrecioTotalConCombo( )
    {
        ArrayList<ProductoMenu> items = new ArrayList<>( );
        items.add( hamburguesa );
        items.add( papas );
        Combo combo = new Combo( "Combo", 0.10, items );
        pedido.agregarProducto( combo );
        assertEquals( 18207, pedido.getPrecioTotalPedido( ) );
    }

    @Test
    void testGenerarTextoFacturaContieneNombreCliente( )
    {
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "Juan Perez" ) );
    }

    @Test
    void testGenerarTextoFacturaContieneDireccion( )
    {
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "Calle 123" ) );
    }

    @Test
    void testGenerarTextoFacturaContieneProducto( )
    {
        pedido.agregarProducto( hamburguesa );
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "Hamburguesa Sencilla" ) );
    }

    @Test
    void testGenerarTextoFacturaContienePrecioNeto( )
    {
        pedido.agregarProducto( hamburguesa );
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "Precio Neto" ) );
        assertTrue( factura.contains( "12000" ) );
    }

    @Test
    void testGenerarTextoFacturaContieneIVA( )
    {
        pedido.agregarProducto( hamburguesa );
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "IVA" ) );
        assertTrue( factura.contains( "2280" ) );
    }

    @Test
    void testGenerarTextoFacturaContienePrecioTotal( )
    {
        pedido.agregarProducto( hamburguesa );
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "Precio Total" ) );
        assertTrue( factura.contains( "14280" ) );
    }

    @Test
    void testGuardarFacturaCreaArchivo( ) throws IOException
    {
        pedido.agregarProducto( hamburguesa );
        File archivo = File.createTempFile( "factura_test_", ".txt" );
        archivo.deleteOnExit( );
        pedido.guardarFactura( archivo );
        assertTrue( archivo.exists( ) );
    }

    @Test
    void testGuardarFacturaContenidoCorrecto( ) throws IOException
    {
        pedido.agregarProducto( papas );
        File archivo = File.createTempFile( "factura_test2_", ".txt" );
        archivo.deleteOnExit( );
        pedido.guardarFactura( archivo );
        String contenido = new String( Files.readAllBytes( archivo.toPath( ) ) );
        assertTrue( contenido.contains( "Papas Medianas" ) );
        assertTrue( contenido.contains( "Precio Total" ) );
    }

    @Test
    void testGuardarFacturaContieneNombreCliente( ) throws IOException
    {
        File archivo = File.createTempFile( "factura_test3_", ".txt" );
        archivo.deleteOnExit( );
        pedido.guardarFactura( archivo );
        String contenido = new String( Files.readAllBytes( archivo.toPath( ) ) );
        assertTrue( contenido.contains( "Juan Perez" ) );
    }
}