package rtree;

import java.util.ArrayList;
import java.util.List;

public class Node<T> {
    public boolean leaf;
    public List<Entry<T>> entries = new ArrayList<>();        // заполнено, если leaf == true
    public List<Node<T>> children = new ArrayList<>();       // заполнено, если leaf == false
    public Node<T> parent = null;
    public Rectangle mbr = null;

    public Node(boolean leaf) {
        this.leaf = leaf;
    }

    public void recalcMBR() {
        if (leaf) {
            if (entries.isEmpty()) { mbr = null; return; }
            Rectangle r = entries.get(0).mbr;
            for (int i = 1; i < entries.size(); i++) r = Rectangle.combine(r, entries.get(i).mbr);
            mbr = r;
        } else {
            if (children.isEmpty()) { mbr = null; return; }
            Rectangle r = children.get(0).mbr;
            for (int i = 1; i < children.size(); i++) r = Rectangle.combine(r, children.get(i).mbr);
            mbr = r;
        }
    }
}