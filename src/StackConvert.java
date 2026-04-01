import java.util.EmptyStackException;
import java.util.LinkedList;

public class StackConvert<T> {
    private LinkedList<T> binaryStack;
    public static final int EMPTY = 0;

    public StackConvert(){
        binaryStack = new LinkedList<>();
    }

    public void push(T element){
        binaryStack.addFirst(element);
    }

    public T pop(){
        if (isEmpty()){
            throw new EmptyStackException();
        }
        return binaryStack.removeFirst();
    }

    public boolean isEmpty(){
        if (binaryStack.size() == EMPTY)
            return true;
        return false;
    }

    public int size(){return binaryStack.size();}

    public void binaryDisplay(){
        for (T element : binaryStack){
            System.out.print(element);
        }
    }
}
