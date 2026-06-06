public class Document {
    
    private StringBuffer textBuffer;

    public Document() {
        this.textBuffer = new StringBuffer();
    }

    public void addText(String input) {
        if (input != null) {
            textBuffer.append(input);
        }
    }

    public void clearText() {
        textBuffer.setLength(0);
    }

    public void reverseText() {
        textBuffer.reverse();
    }

    public void deleteText(int start, int end) {
        if (start >= 0 && end <= textBuffer.length() && start <= end) {
            textBuffer.delete(start, end);
        } else {
            System.out.println("Error: Invalid delete indices.");
        }
    }

    public void displayText() {
        System.out.println(textBuffer.toString());
    }

    public static void main(String[] args) {
        Document editor = new Document();

        editor.addText("Hello World");
        System.out.print("Text after adding: ");
        editor.displayText();

        editor.reverseText();
        System.out.print("Text after reverse: ");
        editor.displayText();

        editor.reverseText(); 
        editor.deleteText(5, 11); 
        System.out.print("Text after deleting index 5 to 11: ");
        editor.displayText();
        
        editor.addText(" World"); 

        editor.clearText();
        System.out.print("Text after clear: ");
        editor.displayText();
    }
}