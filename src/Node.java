import java.util.ArrayList;
import java.util.List;

public abstract class Node {
    public final int line;

    protected Node(int line) { this.line = line; }

    public interface Visitor<R> {
        R visitImportNode(ImportNode node);
        R visitProgramNode(ProgramNode node);
        R visitFunctionNode(FunctionNode node);
        R visitVarDeclNode(VarDeclNode node);

        R visitLiteralNode(LiteralNode node);
        R visitIdentifierNode(IdentifierNode node);
        R visitUnaryNode(UnaryNode node);
        R visitBinaryNode(BinaryNode node);
        R visitCallNode(CallNode node);
        R visitAssignNode(AssignNode node);
        R visitExprStmtNode(ExprStmtNode node);
    }

    public abstract <R> R accept(Visitor<R> visitor);

    public record Param(String name, String type) {}

    public static class ImportNode extends Node {
        public final String moduleName;

        public ImportNode(int line, String moduleName) {
            super(line);
            this.moduleName = moduleName;
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitImportNode(this);
        }
    }

    public static class ProgramNode extends Node {
        public final String name;
        public final List<Node> nodes = new ArrayList<>();

        public ProgramNode(String name) {
            super(1);
            this.name = name;
        }

        public void addNode(Node node) {
            nodes.add(node);
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitProgramNode(this);
        }
    }

    public static class VarDeclNode extends Node {
        public final IdentifierNode target;
        public final ExprStmtNode expr;
        public final Token type;

        public VarDeclNode(int line, Token type, IdentifierNode target, ExprStmtNode expr) {
            super(line);
            this.type = type;
            this.target = target;
            this.expr = expr;
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitVarDeclNode(this);
        }
    }

    public static class FunctionNode extends Node {
        public final IdentifierNode identifier;
        public final Token returnType;
        public final List<Param> params;
        public final List<Node> body = new ArrayList<>();

        public FunctionNode(int line, Token returnType, visitIdentifierNode identifier, List<Param> params) {
            super(line);
            this.returnType = returnType;
            this.identifier = identifier;
            this.params = params;
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitFunctionNode(this);
        }
    }
    public static class LiteralNode extends Node {
        public final Token token;

        public LiteralNode(Token token) {
            this.token = token;
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitLiteralNode(this);
        }
    }

    public static class IdentifierNode extends Node {
        public final Token name;

        public IdentifierNode(Token name) {
            this.name = name;
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitIdentifierNode(this);
        }
    }

    public static class UnaryNode extends Node {
        public final Token op;         // BANG or MINUS
        public final Node operand;

        public UnaryNode(Token op, Node operand) {
            this.op = op;
            this.operand = operand;
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitUnaryNode(this);
        }
    }

    public static class BinaryNode extends Node {
        public final Token op;
        public final Node left;
        public final Node right;

        public BinaryNode(Token op, Node left, Node right) {
            this.op = op;
            this.left = left;
            this.right = right;
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitBinaryNode(this);
        }
    }

    public static class CallNode extends Node {
        public final IdentifierNode callee;
        public final List<Node> args;

        public CallNode(Node callee, Token paren, List<Node> args) {
            this.callee = callee;
            this.paren = paren;
            this.args = args;
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitCallNode(this);
        }
    }

    public static class AssignNode extends Node {
        public final IdentifierNode arget;
        public final Node value;

        public AssignNode(Node target, Node value) {
            this.target = target;
            this.value = value;
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitAssignNode(this);
        }
    }

    public static class ExprStmtNode extends Node {
        public final Node expr;        // an expression used as a statement, e.g. foo(1);

        public ExprStmtNode(Node expr) {
            this.expr = expr;
        }

        @Override
        public <R> R accept(Visitor<R> v) {
            return v.visitExprStmtNode(this);
        }
    }
}

