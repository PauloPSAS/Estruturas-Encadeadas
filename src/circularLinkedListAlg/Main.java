package circularLinkedListAlg;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> list = new CircularLinkedList<>();

        System.out.println("=== 1. LISTA VAZIA ===");
        list.printList();
        System.out.println("Tamanho: " + list.getSize());

        System.out.println("\n=== 2. ADD NO FINAL (sem índice) ===");
        list.add(10);
        list.add(30);
        list.add(50);
        list.add(70);
        list.printList();

        System.out.println("\n=== 3. ADD NO INÍCIO (índice 0) ===");
        list.add(0, 5);
        list.printList();

        System.out.println("\n=== 4. ADD NO MEIO (índice 2) ===");
        list.add(2, 20);
        list.printList();

        System.out.println("\n=== 5. ADD NO FINAL (índice == size) ===");
        list.add(list.getSize(), 90);
        list.printList();

        System.out.println("\n=== 6. ADD ÍNDICE INVÁLIDO (índice -1 e índice 999) ===");
        list.add(-1, 0);
        list.add(999, 0);
        System.out.println("Tamanho após tentativas inválidas: " + list.getSize());
        list.printList();

        System.out.println("\n=== 7. REMOVE PRIMEIRO (índice 0) ===");
        System.out.println("Antes:");
        list.printList();
        list.remove(0);
        System.out.println("Depois:");
        list.printList();

        System.out.println("\n=== 8. REMOVE ÚLTIMO (índice size-1) ===");
        list.remove(list.getSize() - 1);
        System.out.println("Depois:");
        list.printList();

        System.out.println("\n=== 9. REMOVE DO MEIO (índice 2) ===");
        System.out.println("Antes:");
        list.printList();
        list.remove(2);
        System.out.println("Depois:");
        list.printList();

        System.out.println("\n=== 10. REMOVE ÍNDICE INVÁLIDO ===");
        int tamanhoAntes = list.getSize();
        list.remove(-1);
        list.remove(999);
        System.out.println("Tamanho antes: " + tamanhoAntes + " | depois: " + list.getSize());

        System.out.println("\n=== 11. REMOVENDO TUDO ===");
        list.clear();
        list.printList();
        System.out.println("Tamanho: " + list.getSize());

        System.out.println("\n=== 12. ADD APÓS ESVAZIAR ===");
        list.add(100);
        list.printList();
        System.out.println("Tamanho: " + list.getSize());
    }
}
