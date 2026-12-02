// clang-format off
// ============================================================================
// 731. 我的日程安排表 II - 方法二：动态开点线段树
//
// 【算法思路】
// 时间坐标可达 10^9，采用动态开点线段树在值域 [1, 10^9 + 1] 上维护区间最大重叠次数 v 与懒标记 add。
// 为避免坐标 0 的边界问题，将半开区间 [startTime, endTime) 整体右移 1 映射为闭区间 [startTime + 1, endTime]。
// 预订前先 query 该区间最大值，若 >= 2 则再加 1 会三重重叠，直接返回 false；否则执行区间加 1。
//
// 【图示推演】
// 根节点 [1, 1e9+1] (v=0, add=0)
// book(10, 20) -> 查 [11, 20] 最大值 0 < 2 -> 修改 [11, 20] += 1
// book(10, 40) -> 查 [11, 40] 最大值 1 < 2 -> 修改 [11, 40] += 1 ([11,20] 变为 2)
// book(5, 15)  -> 查 [6, 15] 与 [11, 15] 重叠得最大值 2 >= 2 -> 拒绝返回 false
//
// 【复杂度分析】
// 时间复杂度 O(n log U)，空间复杂度 O(n log U)，其中 n 为预订次数，U = 10^9。
// ============================================================================
// clang-format on

class Node {
    Node left;
    Node right;
    int l;
    int r;
    int mid;
    int v;
    int add;
    public Node(int l, int r) {
        this.l = l;
        this.r = r;
        this.mid = (l + r) >> 1;
    }
}

class SegmentTree {
    private Node root = new Node(1, (int) 1e9 + 1);

    public SegmentTree() {
    }

    public void modify(int l, int r, int v) {
        modify(l, r, v, root);
    }

    public void modify(int l, int r, int v, Node node) {
        if (l > r) {
            return;
        }
        // 完全覆盖当前节点区间时，同步更新节点最大值与懒加标记
        if (node.l >= l && node.r <= r) {
            node.v += v;
            node.add += v;
            return;
        }
        pushdown(node);
        if (l <= node.mid) {
            modify(l, r, v, node.left);
        }
        if (r > node.mid) {
            modify(l, r, v, node.right);
        }
        pushup(node);
    }

    public int query(int l, int r) {
        return query(l, r, root);
    }

    public int query(int l, int r, Node node) {
        if (l > r) {
            return 0;
        }
        if (node.l >= l && node.r <= r) {
            return node.v;
        }
        pushdown(node);
        int v = 0;
        if (l <= node.mid) {
            v = Math.max(v, query(l, r, node.left));
        }
        if (r > node.mid) {
            v = Math.max(v, query(l, r, node.right));
        }
        return v;
    }

    public void pushup(Node node) {
        node.v = Math.max(node.left.v, node.right.v);
    }

    // 按需动态开点，并将父节点累积的懒标记下放到左右子节点
    public void pushdown(Node node) {
        if (node.left == null) {
            node.left = new Node(node.l, node.mid);
        }
        if (node.right == null) {
            node.right = new Node(node.mid + 1, node.r);
        }
        if (node.add != 0) {
            Node left = node.left, right = node.right;
            left.add += node.add;
            right.add += node.add;
            left.v += node.add;
            right.v += node.add;
            node.add = 0;
        }
    }
}

class MyCalendarTwo {
    private SegmentTree tree = new SegmentTree();

    public MyCalendarTwo() {
    }

    public boolean book(int startTime, int endTime) {
        // 映射半开区间为 [startTime + 1, endTime]，先判最大重叠数再决定是否加 1
        if (tree.query(startTime + 1, endTime) >= 2) {
            return false;
        }
        tree.modify(startTime + 1, endTime, 1);
        return true;
    }
}

/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * MyCalendarTwo obj = new MyCalendarTwo();
 * boolean param_1 = obj.book(startTime,endTime);
 */
