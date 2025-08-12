public class Main {

    public static void main(String[] args) {

        //LINKED LIST EXAMPLE
        LinkedList myLinkedList = new LinkedList(4);

        myLinkedList.append(5);
        myLinkedList.append(9);
        myLinkedList.remove(3);
        myLinkedList.reverse();
        myLinkedList.printList();

        System.out.println("--------- END OF LINKED LIST -----------");

        //RECURSION
        Recursion recursion = new Recursion();
        recursion.exponential(4, 2);
        recursion.digitCounter(250, 0);
        recursion.fibonacci(5);

        System.out.println("----------- END OF RECURSION ----------");


    }

}