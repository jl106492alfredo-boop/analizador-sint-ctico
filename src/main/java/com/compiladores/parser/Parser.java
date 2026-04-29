package com.compiladores.parser;

public class Parser {
package com.compiladores.parser;
import com.compiladores.lexer.Token;
import com.compiladores.lexer.TokenType;
import java.util.List;
    private final List<Token> tokens;
    private int posicion = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    // Mira el token actual
    private Token peek() {
        return tokens.get(posicion);
    }

    // Avanza al siguiente token
    private Token avanzar() {
        if (peek().tipo != TokenType.EOF) posicion++;
        return tokens.get(posicion - 1);
    }

    // REGLA 1: La expresión (Suma y Resta)
    public void expresion() {
        termino();
        while (peek().tipo == TokenType.SUMA || peek().tipo == TokenType.RESTA) {
            avanzar(); // Consume el + o -
            termino();
        }
    }

    // REGLA 2: El término (Multiplicación y División)
    private void termino() {
        factor();
        while (peek().tipo == TokenType.MULTIPLICACION || peek().tipo == TokenType.DIVISION) {
            avanzar(); // Consume el * o /
            factor();
        }
    }

    // REGLA 3: El factor (Números o paréntesis)
    private void factor() {
        if (peek().tipo == TokenType.NUMERO) {
            avanzar(); // Consume el número
        } else if (peek().tipo == TokenType.PAREN_IZQ) {
            avanzar(); // Consume '('
            expresion();
            if (peek().tipo == TokenType.PAREN_DER) {
                avanzar(); // Consume ')'
            } else {
                throw new RuntimeException("Error: Se esperaba ')'");
            }
        } else {
            throw new RuntimeException("Error: Se esperaba un número o '(' en la posición " + posicion);
        }
    }
}


