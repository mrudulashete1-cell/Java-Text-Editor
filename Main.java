import java.util.*;

class TextEditor {

    private StringBuilder text;
    private Stack<String> undoStack;
    private Queue<String> redoQueue;

    public TextEditor() {
        text = new StringBuilder();
        undoStack = new Stack<>();
        redoQueue = new LinkedList<>();
    }

    // Add text
    public void addText(String newText) {
        undoStack.push(text.toString());
        text.append(newText);
        redoQueue.clear();
        System.out.println("Text added successfully.");
    }

    // Remove last characters
    public void removeText(int length) {
        if (length > text.length()) {
            System.out.println("Cannot remove more characters than available.");
            return;
        }

        undoStack.push(text.toString());
        text.delete(text.length() - length, text.length());
        redoQueue.clear();
        System.out.println("Text removed successfully.");
    }

    // Undo operation
    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        redoQueue.offer(text.toString());
        text = new StringBuilder(undoStack.pop());
        System.out.println("Undo successful.");
    }

    // Redo operation
    public void redo() {
        if (redoQueue.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }

        undoStack.push(text.toString());
        text = new StringBuilder(redoQueue.poll());
        System.out.println("Redo successful.");
    }

    // Display text
    public void displayText() {
        System.out.println("\nCurrent Text:");
        System.out.println(text.toString());
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TextEditor editor = new TextEditor();

        while (true) {

            System.out.println("\n===== TEXT EDITOR =====");
            System.out.println("1. Add Text");
            System.out.println("2. Remove Text");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. Display Text");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter text: ");
                    String input = sc.nextLine();
                    editor.addText(input);
                    break;

                case 2:
                    System.out.print("Enter number of characters to remove: ");
                    int len = sc.nextInt();
                    editor.removeText(len);
                    break;

                case 3:
                    editor.undo();
                    break;

                case 4:
                    editor.redo();
                    break;

                case 5:
                    editor.displayText();
                    break;

                case 6:
                    System.out.println("Exiting Text Editor...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}