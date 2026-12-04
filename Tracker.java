import java.util.ArrayList;

public class Tracker {

    private ArrayList<Item> list;

    public Tracker() {
        list = new ArrayList<>();
    }

    public void    add(Item i)      { list.add(i); }
    public void    remove(int i)    { if (i >= 0 && i < list.size()) list.remove(i); }
    public void    clear()          { list.clear(); }
    public Item    get(int i)       { return list.get(i); }
    public int     count()          { return list.size(); }

    public double total() {
        double t = 0;
        for (Item i : list) t += i.getAmount();
        return t;
    }
}
