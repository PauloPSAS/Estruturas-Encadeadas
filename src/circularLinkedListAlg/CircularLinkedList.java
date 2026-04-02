package circularLinkedListAlg;

public class CircularLinkedList<T> {
    private Nodo<T> head;
    private int size;

    public CircularLinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Getters e Setters
    public Nodo<T> getHead() { return head; }

    public void setHead(Nodo<T> head) { this.head = head; }

    public int getSize() { return size; }

    public void setSize(int size) { this.size = size; }

    // Adiciona o elemento ao final da Lista.
    public void add(T element) {
        Nodo<T> newNodo = new Nodo<>(element);

        // Se lista estiver vazia:
        if (head == null) {
            setHead(newNodo);
            newNodo.setNext(getHead());  // Único nó aponta para ele mesmo.

        } else {    // Se não, lista contém elementos:
            Nodo<T> current = getHead();

            while (current.getNext() != getHead()) { // Fica no loop até retorna pra o head.
                current = current.getNext();
            }

            // Agora current é o último nó.
            current.setNext(newNodo);   // Último nó → novo nó.
            newNodo.setNext(getHead());      // Novo nó → head, fechando o ciclo.
        }

        setSize(getSize() + 1);
    }

    // Adiciona na lista por índice.
    public void add(int index, T element)   {

        // Se o índice for inválido, aborta.
        if (index < 0 || index > getSize()) { return; }

        Nodo<T> newNodo = new Nodo<>(element);

        // Se o índice for o primeiro:
        if (index == 0) {

            // Se Lista vazia:
            if (getHead() == null) {
                setHead(newNodo);
                newNodo.setNext(getHead());         // Aponta para si.
            } else {    // Se não, Lista com elementos:
                Nodo<T> last = get(getSize() - 1);  // Pega o último nó.
                newNodo.setNext(getHead());
                setHead(newNodo);
                last.setNext(getHead());
            }

        } else {    // Se não, indice não é o primeiro:

            Nodo<T> previous = get(index - 1);      // Acha o nó anterior a posição.

            newNodo.setNext(previous.getNext());    // newNodo(novo nó) → quem estava na posição.
            previous.setNext(newNodo);              // previous(anterior) → newNodo(novo nó).
        }

        setSize(getSize() + 1);
    }

    // método auxiliar que caminha pela lista e retorna o nó de uma posição especifica.
    private Nodo<T> get(int index) {

        // Se o índice for inválido, retorna null.
        if (index < 0 || index >= getSize()) { return null; }

        Nodo<T> current = getHead();

        for (int i = 0; i < index; i++) { current = current.getNext(); }
        return current;
    }

    // Remove um valor pelo índice
    public void remove(int index) {

        // Validação de índice.
        if (index < 0 || index >= getSize()) { return; }

        // Se for o primeiro elemento:
        if (index == 0) {

            // Se for o único elemento:
            if (getSize() == 1) {
                setHead(null);                          // Lista permanece vazia.
            } else {    // Se não, há elementos:
                Nodo<T> last = get(getSize() - 1);      // Pega o último nó.

                setHead(head.getNext());                // Avança o head para o próximo.
                last.setNext(getHead());                // Último nó → novo head, fechando o ciclo.
            }

        } else {    // Se não, não é o primeiro elemento:
            Nodo<T> previous = get(index - 1);          // Encontra o nó anterior.
            Nodo<T> nodoToRemove = previous.getNext();  // Guarda o nó a ser removido.

            // Faz o anterior pular diretamente para o próximo do removido.
            previous.setNext(nodoToRemove.getNext());
        }

        setSize(getSize() - 1);
    }

    // Limpa a lista
    public void clear() {
        setHead(null);
        setSize(0);
    }

    // Exibe a lista
    public void printList() {
        if (getSize() == 0) {
            System.out.println("[]");
            return;
        }

        StringBuilder sb = new StringBuilder();
        Nodo<T> current = head;
        int index = 0;

        while (current != null) {
            sb.append("[").append(index).append("] -> ").append(current.getData());
            if (current.getNext() != null) {
                sb.append("\n");
            }
            current = current.getNext();
            index++;
        }

        System.out.println(sb);
    }
}
