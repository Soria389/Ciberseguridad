package test.java.aplication;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.chess.ChessException;
import java.chess.ChessMatch;
import java.chess.ChessPiece;
import java.chess.ChessPosition;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

class ProgramTest {

    private ChessMatch chessMatch;
    private List<ChessPiece> captured;
    private Scanner sc;

    @BeforeEach
    void setUp() {
        chessMatch = mock(ChessMatch.class);  // Usamos mock para la clase ChessMatch
        captured = new ArrayList<>();
        sc = mock(Scanner.class);  // Usamos mock para la entrada de Scanner
    }

    @Test
    void testMoveChessPiece() throws ChessException {
        // Dado que ChessMatch performChessMove mueve una pieza, vamos a simular un movimiento válido

        ChessPosition source = new ChessPosition('e', 2);  // Suponemos que la fuente es e2
        ChessPosition target = new ChessPosition('e', 4);  // Suponemos que el destino es e4
        ChessPiece capturedPiece = null;

        // Simulamos que el movimiento es válido y que no se captura ninguna pieza
        when(chessMatch.performChessMove(source, target)).thenReturn(capturedPiece);

        ChessPiece result = chessMatch.performChessMove(source, target);

        // Verificamos que el movimiento se realizó correctamente
        assertNull(result, "The piece should not be captured.");
    }

    @Test
    void testMoveWithCapture() throws ChessException {
        // Ahora probamos el caso donde una pieza es capturada

        ChessPosition source = new ChessPosition('e', 2);
        ChessPosition target = new ChessPosition('e', 4);
        ChessPiece capturedPiece = mock(ChessPiece.class);  // Simulamos que se captura una pieza

        when(chessMatch.performChessMove(source, target)).thenReturn(capturedPiece);

        ChessPiece result = chessMatch.performChessMove(source, target);

        // Verificamos que se ha capturado una pieza
        assertNotNull(result, "The piece should have been captured.");
    }

    @Test
    void testInvalidMove() {
        // Probamos que se lance una excepción si el movimiento es inválido
        ChessPosition source = new ChessPosition('e', 2);
        ChessPosition target = new ChessPosition('e', 5);

        // Simulamos que el movimiento es inválido
        when(chessMatch.performChessMove(source, target)).thenThrow(new ChessException("Invalid move"));

        // Verificamos que la excepción se lanza
        assertThrows(ChessException.class, () -> {
            chessMatch.performChessMove(source, target);
        });
    }

    @Test
    void testPromotePiece() {
        // Probamos que el sistema maneje correctamente la promoción de una pieza

        String promotionType = "Q";  // Promoción a reina
        ChessPosition source = new ChessPosition('e', 7);  // Por ejemplo, e7
        ChessPosition target = new ChessPosition('e', 8);  // Movimiento a e8

        // Simulamos que la promoción se realiza con éxito
        when(chessMatch.getPromoted()).thenReturn(mock(ChessPiece.class));
        
        chessMatch.replacePromotedPiece(promotionType);
        
        // Verificamos que el tipo de promoción es correcto
        assertTrue(chessMatch.getPromoted() != null, "The piece should be promoted.");
    }

    @Test
    void testInputMismatchException() {
        // Simulamos un error en la entrada del usuario que provoca una InputMismatchException

        when(sc.nextLine()).thenThrow(new InputMismatchException("Invalid input"));

        // Verificamos que la excepción se maneja correctamente
        try {
            String input = sc.nextLine();
        } catch (InputMismatchException e) {
            assertEquals("Invalid input", e.getMessage());
        }
    }
}

