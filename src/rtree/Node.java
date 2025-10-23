package rtree;

import java.util.ArrayList;
import java.util.List;

public class Node<T> {
    public boolean leaf;
    public List<Entry<T>> entries;
    public List<Node<T>> children;
    public Rectangle mbr;

    public Node(boolean leaf) {
        this.leaf = leaf;
        this.entries = new ArrayList<>();
        this.children = new ArrayList<>();
    }

    public void updateMBR() {
        if (leaf && entries.isEmpty()) return;
        if (!leaf && children.isEmpty()) return;

        Rectangle r = leaf ? entries.get(0).mbr : children.get(0).mbr;
        for (int i = 1; i < (leaf ? entries.size() : children.size()); i++) {
            Rectangle next = leaf ? entries.get(i).mbr : children.get(i).mbr;
            r = Rectangle.combine(r, next);
        }
        mbr = r;
    }
}
