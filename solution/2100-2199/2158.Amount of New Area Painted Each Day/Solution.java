// clang-format off
// ============================================================================
// 2158. 每天绘制新区域的数量 - 方法一：线段树
//
// 【算法思路】
// 将每天绘制的半开区间 [start, end) 平移映射为闭区间 [start + 1, end]，使用动态开点线段树维护每个区间内已绘制的单位长度总数 v，以及区间全覆盖懒标记 add。
// 对每一天的区间 [l, r]，先查询当前已绘制的长度 v = query(l, r)，当天新绘制区域即为 (r - l + 1) - v，再调用 modify(l, r, 1) 将整段标记为已绘制。
//
// 【图示推演】
// 以 paint = [[1,4], [4,7], [5,8]] 为例（平移为闭区间 [2,4], [5,7], [6,8]）：
//   第0天 [2,4]：query(2,4)=0 -> 新增 3-0=3 -> modify(2,4,1)
//   第1天 [5,7]：query(5,7)=0 -> 新增 3-0=3 -> modify(5,7,1)
//   第2天 [6,8]：query(6,8)=2 ([6,7]已涂) -> 新增 3-2=1 -> modify(6,8,1)
//   返回 worklog = [3, 3, 1]
//
// 【复杂度分析】
// - 时间复杂度：O(n log M)，其中 n 为绘制天数，M <= 10^5 为坐标值域上限，每次查询与修改均为 O(log M)。
// - 空间复杂度：O(n log M)，动态开点线段树按需创建节点。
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
    private Node root = new Node(1, 100010);

    public SegmentTree() {
    }

    public void modify(int l, int r, int v) {
        modify(l, r, v, root);
    }

    public void modify(int l, int r, int v, Node node) {
        if (l > r) {
            return;
        }
        if (node.l >= l && node.r <= r) {
            // 目标区间完全覆盖当前节点，直接更新已涂数量并记录懒标记
            node.v = node.r - node.l + 1;
            node.add = v;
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
            v += query(l, r, node.left);
        }
        if (r > node.mid) {
            v += query(l, r, node.right);
        }
        return v;
    }

    public void pushup(Node node) {
        node.v = node.left.v + node.right.v;
    }

    public void pushdown(Node node) {
        if (node.left == null) {
            node.left = new Node(node.l, node.mid);
        }
        if (node.right == null) {
            node.right = new Node(node.mid + 1, node.r);
        }
        if (node.add != 0) {
            Node left = node.left, right = node.right;
            // 下推懒标记至左右子节点并更新其已涂长度
            left.add = node.add;
            right.add = node.add;
            left.v = left.r - left.l + 1;
            right.v = right.r - right.l + 1;
            node.add = 0;
        }
    }
}

class Solution {
    public int[] amountPainted(int[][] paint) {
        SegmentTree tree = new SegmentTree();
        int n = paint.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            int l = paint[i][0] + 1;
            int r = paint[i][1];
            int v = tree.query(l, r);
            // 用区间总长减去已涂长度得到当天新绘制区域数量
            ans[i] = r - l + 1 - v;
            tree.modify(l, r, 1);
        }
        return ans;
    }
}