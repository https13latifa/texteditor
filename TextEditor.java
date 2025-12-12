import java.util.Stack;

public class TextEditor {

    private String teks = "";
    private Stack<String> undo = new Stack<>();
    private Stack<String> redo = new Stack<>();

    // tampilkan isi teks
    public void show() {
        System.out.println("\n[SHOW] Teks sekarang : \"" + teks + "\"");
    }

    // tulis teks baru
    public void write(String tambahan) {
        undo.push(teks);      // simpan sebelum diubah
        teks += tambahan;     // tambahkan teks
        redo.clear();         // redo harus direset
        System.out.println("[WRITE] + \"" + tambahan + "\"");
    }

    // undo
    public void undo() {
        if (undo.isEmpty()) {
            System.out.println("[UNDO] Ga ada yang bisa di-undo");
            return;
        }
        redo.push(teks);
        teks = undo.pop();
        System.out.println("[UNDO] Kembali ke sebelumnya");
    }

    // redo
    public void redo() {
        if (redo.isEmpty()) {
            System.out.println("[REDO] Ga ada yang bisa di-redo");
            return;
        }
        undo.push(teks);
        teks = redo.pop();
        System.out.println("[REDO] Maju ke versi setelah undo");
    }

    // main untuk ngetes
    public static void main(String[] args) {
        TextEditor e = new TextEditor();

        e.write("Halo ");
        e.write("Dunia!");
        e.show();

        e.undo();
        e.show();

        e.redo();
        e.show();

        e.write(" Selamat datang.");
        e.show();
    }
}
