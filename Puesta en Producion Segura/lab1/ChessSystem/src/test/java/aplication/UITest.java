package test.java.aplication;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.chess.ChessMatch;
import java.chess.ChessPiece;
import java.chess.ChessPosition;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.stream.Collectors;

class UITest {

    private ChessMatch chessMatch;
    private List<ChessPiece> captured;
    private Scanner sc;

    @BeforeEach
    void setUp() {
        chessMatch = mock(ChessMatch.class);
        captured = new ArrayList<>();
        sc = mock(Scanner.class);
    }

    @Test
    void testReadChessPositionValid() {
        // Simulamos una entrada válida, por ejemplo "e2"
        when(sc.nextLine()).thenReturn("e2");

        ChessPosition position = UI.readChessPosition(sc);
        assertEquals('e', position.getColumn());
        assertEquals(2, position.getRow());
    }

    @Test
    void testReadChessPositionInvalid() {
        // Simulamos una entrada inválida
        when(sc.nextLine()).thenReturn("z9");

        // Aseguramos que se lance una InputMismatchException
        assertThrows(InputMismatchException.class, () -> UI.readChessPosition(sc));
    }

    @Test
    void testPrintMatch() {
        // Simulamos el estado del ajedrez
        when(chessMatch.getTurn()).thenReturn(1);
        when(chessMatch.getCurrentPlayer()).thenReturn("White");
        when(chessMatch.getCheckMate()).thenReturn(false);
        when(chessMatch.getCheck()).thenReturn(true);
        
        // Redirigimos la salida estándar para capturar lo que se imprime en consola
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        // Llamamos al método que queremos probar
        UI.printMatch(chessMatch, captured);

        // Verificamos que el mensaje esperado se encuentre en la salida
        String output = outputStream.toString();
        assertTrue(output.contains("Turn : 1"));
        assertTrue(output.contains("Waiting player: White"));
        assertTrue(output.contains("CHECK!"));

        // Restauramos la salida estándar
        System.setOut(System.out);
    }

    @Test
    void testPrintBoard() {
        // Creamos un tablero de ajedrez de ejemplo
        ChessPiece[][] board = new ChessPiece[8][8];
        board[0][0] = mock(ChessPiece.class);
        when(board[0][0].toString()).thenReturn("R");

        // Redirigimos la salida estándar
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        // Imprimimos el tablero
        UI.printBoard(board);

        // Verificamos que la salida contiene las coordenadas y las piezas correctas
        String output = outputStream.toString();
        assertTrue(output.contains("8 R"));
        assertTrue(output.contains("a b c d e f g h"));

        // Restauramos la salida estándar
        System.setOut(System.out);
    }

    @Test
    void testPrintCapturedPieces() {
        // Creamos algunas piezas capturadas
        ChessPiece whitePiece = mock(ChessPiece.class);
        ChessPiece blackPiece = mock(ChessPiece.class);
        when(whitePiece.getColor()).thenReturn(Color.WHITE);
        when(blackPiece.getColor()).thenReturn(Color.BLACK);
        when(whitePiece.toString()).thenReturn("WhitePiece");
        when(blackPiece.toString()).thenReturn("BlackPiece");

        captured.add(whitePiece);
        captured.add(blackPiece);

        // Redirigimos la salida estándar
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        // Imprimimos las piezas capturadas
        UI.printCapturedPieces(captured);

        // Verificamos que las piezas capturadas estén en la salida
        String output = outputStream.toString();
        assertTrue(output.contains("White: [WhitePiece]"));
        assertTrue(output.contains("Black: [BlackPiece]"));

        // Restauramos la salida estándar
        System.setOut(System.out);
    }
}

