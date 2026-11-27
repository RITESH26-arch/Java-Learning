public class Node {
    private int data;
    private Node next;
    
    public void setData(int data){
        this.data = data;
    }

    public int getData(){
        return data;
    }

    public void setNext(Node newNode){
        next = newNode;
    }

    public Node getNext(){
        return next;
    }


    Node(int data,Node newNode){
        setData(data);
        setNext(newNode);
    }

    Node(int data){
        this(data,null);
    }

    
}
