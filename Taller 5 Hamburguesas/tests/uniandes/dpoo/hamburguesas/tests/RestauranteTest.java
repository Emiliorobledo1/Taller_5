package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.PrintWriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.excepciones.IngredienteRepetidoException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.ProductoFaltanteException;
import uniandes.dpoo.hamburguesas.excepciones.ProductoRepetidoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;

public class RestauranteTest
{
    private Restaurante restaurante;
    private File archivoIngredientes;
    private File archivoMenu;
    private File archivoCombos;

    @BeforeEach
    void setUp( ) throws Exception
    {
        restaurante = new Restaurante( );


        archivoIngredientes = File.createTempFile( "ingredientes_", ".txt" );
        archivoIngredientes.deleteOnExit( );
        PrintWriter pw = new PrintWriter( archivoIngredientes );
        pw.println( "Queso;1500" );
        pw.println( "Tomate;500" );
        pw.println( "Cebolla;300" );
        pw.close( );


        archivoMenu = File.createTempFile( "menu_", ".txt" );
        archivoMenu.deleteOnExit( );
        pw = new PrintWriter( archivoMenu );
        pw.println( "Hamburguesa Sencilla;12000" );
        pw.println( "Papas Medianas;5000" );
        pw.println( "Gaseosa;3000" );
        pw.close( );


        archivoCombos = File.createTempFile( "combos_", ".txt" );
        archivoCombos.deleteOnExit( );
        pw = new PrintWriter( archivoCombos );
        pw.println( "Combo Sencillo;10%;Hamburguesa Sencilla;Papas Medianas" );
        pw.close( );
    }

    @Test
    void testRestauranteIniciaVacio( )
    {
        assertEquals( 0, restaurante.getIngredientes( ).size( ) );
        assertEquals( 0, restaurante.getMenuBase( ).size( ) );
        assertEquals( 0, restaurante.getMenuCombos( ).size( ) );
        assertEquals( 0, restaurante.getPedidos( ).size( ) );
        assertNull( restaurante.getPedidoEnCurso( ) );
    }

    @Test
    void testCargarInformacionCargaIngredientes( ) throws Exception
    {
        restaurante.cargarInformacionRestaurante( archivoIngredientes, archivoMenu, archivoCombos );
        assertEquals( 3, restaurante.getIngredientes( ).size( ) );
    }

    @Test
    void testCargarInformacionCargaMenu( ) throws Exception
    {
        restaurante.cargarInformacionRestaurante( archivoIngredientes, archivoMenu, archivoCombos );
        assertEquals( 3, restaurante.getMenuBase( ).size( ) );
    }

    @Test
    void testCargarInformacionCargaCombos( ) throws Exception
    {
        restaurante.cargarInformacionRestaurante( archivoIngredientes, archivoMenu, archivoCombos );
        assertEquals( 1, restaurante.getMenuCombos( ).size( ) );
    }

    @Test
    void testCargarIngredienteRepetidoLanzaExcepcion( ) throws Exception
    {
        File archivoRepetido = File.createTempFile( "ing_rep_", ".txt" );
        archivoRepetido.deleteOnExit( );
        PrintWriter pw = new PrintWriter( archivoRepetido );
        pw.println( "Queso;1500" );
        pw.println( "Queso;2000" );
        pw.close( );

        assertThrows( IngredienteRepetidoException.class, ( ) ->
            restaurante.cargarInformacionRestaurante( archivoRepetido, archivoMenu, archivoCombos ) );
    }

    @Test
    void testCargarProductoRepetidoLanzaExcepcion( ) throws Exception
    {
        File archivoRepetido = File.createTempFile( "menu_rep_", ".txt" );
        archivoRepetido.deleteOnExit( );
        PrintWriter pw = new PrintWriter( archivoRepetido );
        pw.println( "Hamburguesa Sencilla;12000" );
        pw.println( "Hamburguesa Sencilla;15000" );
        pw.close( );

        assertThrows( ProductoRepetidoException.class, ( ) ->
            restaurante.cargarInformacionRestaurante( archivoIngredientes, archivoRepetido, archivoCombos ) );
    }

    @Test
    void testCargarComboConProductoFaltanteLanzaExcepcion( ) throws Exception
    {
        File archivoComboMalo = File.createTempFile( "combo_malo_", ".txt" );
        archivoComboMalo.deleteOnExit( );
        PrintWriter pw = new PrintWriter( archivoComboMalo );
        pw.println( "Combo X;10%;ProductoQueNoExiste" );
        pw.close( );

        assertThrows( ProductoFaltanteException.class, ( ) ->
            restaurante.cargarInformacionRestaurante( archivoIngredientes, archivoMenu, archivoComboMalo ) );
    }

    @Test
    void testIniciarPedido( ) throws Exception
    {
        restaurante.iniciarPedido( "Ana Lopez", "Carrera 45" );
        assertNotNull( restaurante.getPedidoEnCurso( ) );
        assertEquals( "Ana Lopez", restaurante.getPedidoEnCurso( ).getNombreCliente( ) );
    }

    @Test
    void testIniciarPedidoCuandoYaHayUnoLanzaExcepcion( ) throws Exception
    {
        restaurante.iniciarPedido( "Ana Lopez", "Carrera 45" );
        assertThrows( YaHayUnPedidoEnCursoException.class, ( ) ->
            restaurante.iniciarPedido( "Carlos Ruiz", "Calle 10" ) );
    }

    @Test
    void testCerrarPedidoSinPedidoEnCursoLanzaExcepcion( )
    {
        assertThrows( NoHayPedidoEnCursoException.class, ( ) ->
            restaurante.cerrarYGuardarPedido( ) );
    }

    @Test
    void testCerrarPedidoExitosoDejaEnCursoEnNull( ) throws Exception
    {
        new File( "./facturas" ).mkdirs( );
        restaurante.iniciarPedido( "Pedro Gil", "Calle 99" );
        restaurante.cerrarYGuardarPedido( );
        assertNull( restaurante.getPedidoEnCurso( ) );
    }

    @Test
    void testGetPedidosIniciaVacio( )
    {
        assertTrue( restaurante.getPedidos( ).isEmpty( ) );
    }
}