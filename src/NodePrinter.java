import java.util.List;

public class NodePrinter implements Node.Visitor<String> {
    private static final String INDENT = "  ";
    private int depth = 0;

    public String print(Node root) {
        depth = 0;
        return root.accept(this);
    }

    private String line(String text) {
        return INDENT.repeat(depth) + text + "\n";
    }

    // visits the given nodes one level deeper than the current node
    private String children(List<? extends Node> nodes) {
        StringBuilder sb = new StringBuilder();
        depth++;
        for (Node n : nodes) sb.append(n.accept(this));
        depth--;
        return sb.toString();
    }

    @Override
    public String visitProgramNode(Node.ProgramNode n) {
        return this.line("Program " + n.name) + this.children(n.nodes);
    }

    @Override
    public String visitImportNode(Node.ImportNode n) {
        return this.line("Import " + n.moduleName);
    }

    @Override
    public String visitVarDeclNode(Node.VarDeclNode n) {
        String out = this.line("VarDecl " + n.type + " " + n.name);
        if (n.init != null) out += this.children(List.of(n.init));
        return out;
    }

    @Override
    public String visitFunctionNode(Node.FunctionNode n) {
        StringBuilder sig = new StringBuilder("Function " + n.returnType + " " + n.name + "(");
        for (int i = 0; i < n.params.size(); i++) {
            if (i > 0) sig.append(", ");
            sig.append(n.params.get(i).type()).append(" ").append(n.params.get(i).name());
        }
        sig.append(")");
        return this.line(sig.toString()) + this.children(n.body);
    }
}
