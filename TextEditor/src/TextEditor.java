import java.util.Stack;
import java.util.Scanner;

public class TextEditor {
    private String text;
    private Stack<String> undoStack;
    private Stack<String> redoStack;

    public TextEditor() {
        text = "";
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }


    public void write(String newText) {
        undoStack.push(text);
        text += newText;
        redoStack.clear();
    }


    public void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
        } else {
            System.out.println("Tidak ada yang bisa di-undo!");
        }
    }


    public void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
        } else {
            System.out.println("Tidak ada yang bisa di-redo!");
        }
    }


    public void show() {
        System.out.println("Isi Text Editor:");
        System.out.println(text);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TextEditor editor = new TextEditor();
        String command;

        System.out.println("=== Simulasi Text Editor ===");
        System.out.println("Perintah: write <text>, undo, redo, show, exit");

        while (true) {
            System.out.print("\n>> ");
            command = sc.nextLine();

            if (command.startsWith("write ")) {
                String content = command.substring(6);
                editor.write(content);
            } else if (command.equals("undo")) {
                editor.undo();
            } else if (command.equals("redo")) {
                editor.redo();
            } else if (command.equals("show")) {
                editor.show();
            } else if (command.equals("exit")) {
                break;
            } else {
                System.out.println("Perintah tidak dikenal!");
            }
        }

        sc.close();
    }
}
