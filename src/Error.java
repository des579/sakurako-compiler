
public class Error {
    public int line;       // which line the error belongs to
    public int charStart;  // at which character on the line the error starts
    public int lookAhead;  // how many characters does the error propagates
    public String message; // the message

    public Error(int line, int charStart, int lookAhead, String message) {
        this.line = line;
        this.charStart = charStart;
        this.lookAhead = lookAhead;
        this.message = message;
    }
}

