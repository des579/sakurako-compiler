import java.util.ArrayList;

public class Parser {
    public ArrayList<Error> errors = new ArrayList<Error>();
    public Node.ProgramNode programNode;

    private ArrayList<Token> tokens;
    private int posCurrent = 0;

    public void parse(ArrayList<Token> tokens) {
        this.programNode = new Node.ProgramNode("Program");
        this.reset();
        this.tokens = tokens;

        this.start();
    }

    private void reset() {
        this.posCurrent = 0;
        this.errors.clear();
    }

    private void start() {
        while (!this.isAtEnd()) {
            try {
                this.handleProgram();
            } catch (ParserException pe) {
                System.out.println("ParserException: " + pe.getMessage());
                this.panicMode();
            } catch (Exception e) {
                System.out.println("Exception catched: " + e.getMessage());
                return;
            }
        }
    }

    private void handleProgram() throws ParserException {
        Token t = this.advance();
        switch (t.type) {
            case TokenType.IMPORT:
                this.handleImport();
                break;
            case TokenType.VAR:
                this.handleVariable();
                break;
        }
    }

    // var already consumed
    // var identifier: type [ = a lot more stuff ] ;
    private void handleVariable() throws ParserException {
        if (!this.match(TokenType.IDENTIFIER))
            throw new ParserException("Variable name expected.");
        Token varName = this.previous();
        if (!this.match(TokenType.COLON))
            throw new ParserException("':' expected.");
        if (!this.match(TokenType.IDENTIFIER))
            throw new ParserException("Variable type expected.");
        TokenType varType = this.previous();
        if (this.peek().type == TokenType.EQUAL) {
            this.advance();
            Node right = this.expr();
        }
        if (!this.match(TokenType.SEMICOLON))
            throw new ParserException("';' expected.");
    }

    // import already consumed
    private void handleImport() throws ParserException {
        if (!this.match(TokenType.STRING))
            throw new ParserException("Module name expected.");
        Token moduleName = this.previous();

        if (!this.match(TokenType.SEMICOLON))
            throw new ParserException("';' expected");

        this.addNode(new Node.ImportNode(moduleName.line, moduleName.literal));
    }

    // ------------ functions that return Node -------------

    private Node expr() {
        return this.logicOr();
    }

    private Node logicOr() {
        Node left = this.logicAnd();
    }

    private Node logicAnd() {
    }

    private Node equality() {
    }

    private Node comparison() {
    }

    private Node term() {
    }

    private Node factor() {
    }

    private Node unary() {
    }

    private Node call() {
        Node left = this.primary();
        Token t = this.peek();
        if (t.type == TokenType.LPAR) {
            this.advance();
            List<Node> args = new ArrayList<Node>();
            while (t.type != TokenType.RPAR) {
                args.add(this.primary);
                if (this.peek().type != TokenType.COMMA)
                    break;
                this.advance(); // consume ','
            }
            this.advance(); // consume ')'
        }

        if (!this.match(TokenType.SEMICOLON))
            throw new ParserException("';' expected.")
    }

    private Node primary() throws ParserException {
        if (!this.match(TokenType.NUMBER_INT, TokenType.NUMBER_FLOAT,
                    TokenType.STRING, TokenType.FALSE, TokenType.TRUE,
                    TokenType.IDENTIFIER, TokenType.NIL) {
            throw new ParserException("number, float, string, boolean or identifier expected");
        }
        Token t = this.previous();
        return new Node.LiteralNode(t);
    }

    private void addNode(Node node) {
        this.programNode.addNode(node);
    }

    // tries to stabilize the parsing executiong after an error
    // to finish the rest of the program in case there are more errors
    private void panicMode() {
    }


    // ------------ helpers ---------------

    private boolean match(TokenType... types) {
        for (TokenType type : types) {
            if (this.peek().type == type) {
                this.advance();
                return true;
            }
        }

        return false;
    }

    private Token advance() {
        Token t = this.tokens.get(this.posCurrent);
        this.posCurrent++;
        return t;
    }

    private boolean isAtEnd() {
        return this.posCurrent >= this.tokens.size();
    }

    private Token peek() {
        return this.tokens.get(this.posCurrent);
    }

    private Token previous() {
        return this.tokens.get(this.posCurrent - 1);
    }
}

class ParserException extends Exception {
    public ParserException(String message) {
        super(message);
    }
}

