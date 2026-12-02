// clang-format off
// ============================================================================
// 654. 最大二叉树 - 方法五：线段树 + 显式栈
//
// 【算法思路】
// 结合方法二的线段树与方法四的显式栈：既用线段树把区间最大值查询加速到 O(log n)，又用显式栈取代函数递归，彻底避免深度退化链引起的栈溢出。
// 预处理数值到 1-based 下标的映射 d[val] 与线段树；显式栈初始放入 Frame(1, n, 0, nullptr)。每次弹出合法区间 [cur.l, cur.r]，调用 tree->query(1, cur.l, cur.r) 得到最大值 val 并建节点挂载到父节点，随后查出下标 i = d[val]，将右区间 [i+1, cur.r] 和左区间 [cur.l, i-1] 依次压栈。
//
// 【图示推演】
// 示例：nums = [3, 2, 1, 6, 0, 5]
// 栈初值：[Frame(1, 6, root)]
// 弹出 [1,6]: query -> val=6, i=d[6]=4 -> root=6，压入 [5,6] 与 [1,3]
// 弹出 [1,3]: query -> val=3, i=d[3]=1 -> 6.left=3，压入 [2,3] 与 [1,0](跳过)
// 持续出栈建树直至栈空
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，建树 O(n) 加 n 次 O(log n) 的线段树查询。
// - 空间复杂度：O(n)，线段树、位置映射数组与显式栈共占 O(n) 空间。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private SegmentTree tree;
    private int[] nums;
    private static int[] d = new int[1010];

    public TreeNode constructMaximumBinaryTree(int[] nums) {
        int n = nums.length;
        this.nums = nums;
        tree = new SegmentTree(nums);
        for (int i = 0; i < n; ++i) {
            d[nums[i]] = i + 1;
        }
        TreeNode root = null;
        Deque<Frame> stk = new ArrayDeque<>();
        stk.push(new Frame(1, n, null, 0));
        // 显式栈驱动区间建树，避免递归栈溢出
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            if (cur.l > cur.r) {
                continue;
            }
            // 线段树 O(log n) 查询 [cur.l, cur.r] 最大值
            int val = tree.query(1, cur.l, cur.r);
            TreeNode node = new TreeNode(val);
            if (cur.parent == null) {
                root = node;
            } else if (cur.side == 0) {
                cur.parent.left = node;
            } else {
                cur.parent.right = node;
            }
            int i = d[val];
            // 查表获得下标 i 后按先右后左压入子区间帧
            stk.push(new Frame(i + 1, cur.r, node, 1));
            stk.push(new Frame(cur.l, i - 1, node, 0));
        }
        return root;
    }

    private static class Frame {
        int l, r, side;
        TreeNode parent;

        Frame(int l, int r, TreeNode parent, int side) {
            this.l = l;
            this.r = r;
            this.parent = parent;
            this.side = side;
        }
    }
}

class Node {
    int l;
    int r;
    int v;
}

class SegmentTree {
    Node[] tr;
    int[] nums;

    public SegmentTree(int[] nums) {
        int n = nums.length;
        this.nums = nums;
        tr = new Node[n << 2];
        for (int i = 0; i < tr.length; ++i) {
            tr[i] = new Node();
        }
        build(1, 1, n);
    }

    private void build(int u, int l, int r) {
        tr[u].l = l;
        tr[u].r = r;
        if (l == r) {
            tr[u].v = nums[l - 1];
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
        pushup(u);
    }

    public int query(int u, int l, int r) {
        if (tr[u].l >= l && tr[u].r <= r) {
            return tr[u].v;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        int v = 0;
        if (l <= mid) {
            v = query(u << 1, l, r);
        }
        if (r > mid) {
            v = Math.max(v, query(u << 1 | 1, l, r));
        }
        return v;
    }

    private void pushup(int u) {
        tr[u].v = Math.max(tr[u << 1].v, tr[u << 1 | 1].v);
    }
}
