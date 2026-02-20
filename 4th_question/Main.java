import java.util.*;

class SegmentTree {

    int[] tree;
    int n;

    SegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 0, 0, n - 1);
    }

    // Build segment tree
    void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);

        tree[node] = Math.max(tree[2 * node + 1], tree[2 * node + 2]);
    }

    // Update index with new value
    void update(int idx, int val) {
        updateUtil(0, 0, n - 1, idx, val);
    }

    void updateUtil(int node, int start, int end, int idx, int val) {
        if (start == end) {
            tree[node] = val;
            return;
        }

        int mid = (start + end) / 2;

        if (idx <= mid)
            updateUtil(2 * node + 1, start, mid, idx, val);
        else
            updateUtil(2 * node + 2, mid + 1, end, idx, val);

        tree[node] = Math.max(tree[2 * node + 1], tree[2 * node + 2]);
    }

    // Query max in range [L, R]
    int queryMax(int L, int R) {
        return queryUtil(0, 0, n - 1, L, R);
    }

    int queryUtil(int node, int start, int end, int L, int R) {
        if (R < start || end < L) return Integer.MIN_VALUE; // no overlap

        if (L <= start && end <= R) return tree[node]; // full overlap

        int mid = (start + end) / 2;

        int leftMax = queryUtil(2 * node + 1, start, mid, L, R);
        int rightMax = queryUtil(2 * node + 2, mid + 1, end, L, R);

        return Math.max(leftMax, rightMax);
    }
}

public class Main {
    public static void main(String[] args) {

        int[] prices = {10, 5, 8, 12, 7, 9};

        SegmentTree st = new SegmentTree(prices);

        System.out.println("Max (1,4): " + st.queryMax(1, 4)); // 12

        st.update(2, 15); // change index 2 → 15

        System.out.println("After update → Max (1,4): " + st.queryMax(1, 4)); // 15
    }
}