package rtree;

import java.util.ArrayList;
import java.util.List;

public class RTree<T> {
    private Node<T> root;
    private final int maxEntries;

    public RTree(int maxEntries) {
        this.maxEntries = maxEntries;
        this.root = new Node<>(true);
    }

    public void insert(Rectangle rect, T value) {
        insert(root, new Entry<>(rect, value));
        if (root.entries.size() > maxEntries) {
            Node<T> newRoot = new Node<>(false);
            Node<T> sibling = splitNode(root);
            newRoot.children.add(root);
            newRoot.children.add(sibling);
            newRoot.updateMBR();
            root = newRoot;
        }
    }

    private void insert(Node<T> node, Entry<T> entry) {
        if (node.leaf) {
            node.entries.add(entry);
            node.updateMBR();
        } else {
            Node<T> bestChild = node.children.get(0);
            double minAreaIncrease = Double.MAX_VALUE;
            for (Node<T> child : node.children) {
                double areaBefore = child.mbr.area();
                Rectangle combined = Rectangle.combine(child.mbr, entry.mbr);
                double areaAfter = combined.area();
                double increase = areaAfter - areaBefore;
                if (increase < minAreaIncrease) {
                    minAreaIncrease = increase;
                    bestChild = child;
                }
            }
            insert(bestChild, entry);
            node.updateMBR();

            if (bestChild.entries.size() > maxEntries && bestChild.leaf) {
                node.children.add(splitNode(bestChild));
                node.updateMBR();
            }
        }
    }

    private Node<T> splitNode(Node<T> node) {
        Node<T> sibling = new Node<>(node.leaf);
        int half = node.leaf ? node.entries.size() / 2 : node.children.size() / 2;

        if (node.leaf) {
            sibling.entries.addAll(node.entries.subList(half, node.entries.size()));
            node.entries = new ArrayList<>(node.entries.subList(0, half));
        } else {
            sibling.children.addAll(node.children.subList(half, node.children.size()));
            node.children = new ArrayList<>(node.children.subList(0, half));
        }

        node.updateMBR();
        sibling.updateMBR();
        return sibling;
    }

    public List<T> search(Rectangle range) {
        return search(root, range);
    }

    private List<T> search(Node<T> node, Rectangle range) {
        List<T> result = new ArrayList<>();
        if (node.leaf) {
            for (Entry<T> e : node.entries) {
                if (range.intersects(e.mbr)) {
                    result.add(e.value);
                }
            }
        } else {
            for (Node<T> child : node.children) {
                if (child.mbr.intersects(range)) {
                    result.addAll(search(child, range));
                }
            }
        }
        return result;
    }
}
