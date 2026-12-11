import java.util.Map;
import java.util.HashMap;

public enum TokenType {
    IDENTIFIER,

    // literals
    STRING,         // "this is string"
    TRUE("true"),           // true
    FALSE("false"),          // false 
    NUMBER_INT,     // 68
    NUMBER_FLOAT,   // 6.8
    NIL("nil"),     // e.g. the c NULL
    
    // math operators
    PLUS,           // +
    MINUS,          // -
    STAR,           // *
    SLASH,          // /
    PERCENT,        // %

    // logical
    EQUAL_EQUAL,    // ==
    LESS, GREATER,  // < >
    LESS_EQUAL,     // <=
    GREATER_EQUAL,  // >=
    BANG,           // !
    BANG_EQUAL,     // !=

    // colons
    COLON,          // :
    SEMICOLON,      // ;

    // other operators 
    EQUAL,          // =

    // parentesis
    LP, RP,     // ( )
    LB, RB,     // [ ]
    LCB, RCB,   // { }

    // keywords
    PUB("pub"),
    PRIV("priv"),
    FUN("fun"),
    CLASS("class"),
    NEW("new"),
    THIS("this"),
    IMPORT("import"),
    VAR("var"),

    // other
    EOF,        // the end of file
    COMMA,      // , just a comma
    DOT;        // . just a dot

    // other context of the TokenType
    // name is used for keywords only
    private String keyword;

    TokenType() {
        this.keyword = null;
    }

    TokenType(String keyword) {
        this.keyword = keyword;
    }

    public boolean isKeyword() {
        return this.keyword != null;
    }

    // static context
    private static final Map<String, TokenType> KEYWORDS = new HashMap<>();
    static {
        for (TokenType type : values()) {
            if (type.isKeyword()) {
                KEYWORDS.put(type.keyword, type);
            }
        }
    }

    public static TokenType getTypeFromKeyword(String keyword) {
        return KEYWORDS.get(keyword);
    }
}

