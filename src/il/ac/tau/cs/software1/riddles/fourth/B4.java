package il.ac.tau.cs.software1.riddles.fourth;
import java.util.Iterator;

public class B4 implements Iterator<String>{
	private String[] strings;
    private int k;
    private int index;
    public B4(String[] strings, int k)
    {
        this.strings = strings;
        this.k = k;
        this.index = 0;
    }

    public String next()
    {
        int lst_index = index%this.strings.length;
        index++;
        return this.strings[lst_index];
    }

    public boolean hasNext()
    {
        return index <= this.strings.length-1 + this.strings.length*(this.k-1);
    }

}
