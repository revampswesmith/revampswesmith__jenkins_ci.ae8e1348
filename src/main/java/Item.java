public class Item {
    int x;

    public Item(int i) {
        x = i;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (!(o instanceof Item)) return false;
        Item other = (Item) o;
        return x == other.x;
    }


    public boolean REVAMP_equals(Object o) {
        if (o == null) return false;
        if (!(o instanceof Item)) return false;
        Item other = (Item) o;
        return x == other.x;
    }
}