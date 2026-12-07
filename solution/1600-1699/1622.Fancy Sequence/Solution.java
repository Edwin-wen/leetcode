// clang-format off
// ============================================================================
// 1622. 奇妙序列 - 方法一：动态开点线段树
// 【题目描述】
// 请你实现三个 API append，addAll 和 multAll 来实现奇妙序列。
//
// 请实现 Fancy 类 ：
//
// - Fancy() 初始化一个空序列对象。
//
// - void append(val) 将整数 val 添加在序列末尾。
//
// - void addAll(inc) 将所有序列中的现有数值都增加 inc 。
//
// - void multAll(m) 将序列中的所有现有数值都乘以整数 m 。
//
// - int getIndex(idx) 得到下标为 idx 处的数值（下标从 0 开始），并将结果对 10^9 + 7 取余。如果下标大于等于序列的长度，请返回 -1 。
//
// 示例：
//
// 输入：
// ["Fancy", "append", "addAll", "append", "multAll", "getIndex", "addAll", "append", "multAll", "getIndex", "getIndex", "getIndex"]
// [[], [2], [3], [7], [2], [0], [3], [10], [2], [0], [1], [2]]
// 输出：
// [null, null, null, null, null, 10, null, null, null, 26, 34, 20]
//
// 解释：
// Fancy fancy = new Fancy();
// fancy.append(2); // 奇妙序列：[2]
// fancy.addAll(3); // 奇妙序列：[2+3] -> [5]
// fancy.append(7); // 奇妙序列：[5, 7]
// fancy.multAll(2); // 奇妙序列：[5*2, 7*2] -> [10, 14]
// fancy.getIndex(0); // 返回 10
// fancy.addAll(3); // 奇妙序列：[10+3, 14+3] -> [13, 17]
// fancy.append(10); // 奇妙序列：[13, 17, 10]
// fancy.multAll(2); // 奇妙序列：[13*2, 17*2, 10*2] -> [26, 34, 20]
// fancy.getIndex(0); // 返回 26
// fancy.getIndex(1); // 返回 34
// fancy.getIndex(2); // 返回 20
//
// 提示：
//
// - 1
//
// - 0
//
// - 总共最多会有 10^5 次对 append，addAll，multAll 和 getIndex 的调用。
//
// 【算法思路】
// append 在末尾插入新值，addAll 与 multAll 对当前前缀 [1, n] 统一做区间加和区间乘，getIndex 做单点查询，可用动态开点线段树在 [1, 10^5] 上维护。
// 每个节点维护区间和 v 以及乘法懒标记 mul、加法懒标记 add（语义为先乘 mul 再加 add）；合并新标记 (m2, a2) 时更新为 mul' = mul * m2，add' = add * m2 + a2，下传时按相同规则作用到左右子节点。
// 【图示推演】
// 以 append(2) -> addAll(3) -> append(7) -> multAll(2) 为例：
// append(2): n=1, modify(1,1, mul=1, add=2) -> [2]
// addAll(3): modify(1,1, mul=1, add=3) -> 节点 [1,1] 变为 5
// append(7): n=2, modify(2,2, mul=1, add=7) -> [5, 7]
// multAll(2): modify(1,2, mul=2, add=0) -> 标记下传后 getIndex(0)=10, getIndex(1)=14
// 【复杂度分析】
// 时间复杂度：单次操作 O(log N)，总复杂度 O(m log N)，其中 N = 10^5，m 为操作次数。
// 空间复杂度：O(m log N)，动态开点仅创建访问到的树节点。
// ============================================================================
// clang-format on

class Node {
    Node left;
    Node right;
    int l, r, mid;
    long v, add, mul = 1;

    Node(int l, int r) {
        this.l = l;
        this.r = r;
        this.mid = (l + r) >> 1;
    }
}

class SegmentTree {
    private static final int MOD = (int) 1e9 + 7;
    private Node root = new Node(1, (int) 1e5 + 1);

    void modify(int l, int r, int mul, int add) {
        modify(l, r, mul, add, root);
    }

    void modify(int l, int r, int mul, int add, Node node) {
        if (l > r) {
            return;
        }
        if (node.l >= l && node.r <= r) {
            apply(node, mul, add);
            return;
        }
        pushdown(node);
        if (l <= node.mid) {
            modify(l, r, mul, add, node.left);
        }
        if (r > node.mid) {
            modify(l, r, mul, add, node.right);
        }
        pushup(node);
    }

    int query(int l, int r) {
        return query(l, r, root);
    }

    int query(int l, int r, Node node) {
        if (l > r) {
            return 0;
        }
        if (node.l >= l && node.r <= r) {
            return (int) node.v;
        }
        pushdown(node);
        int v = 0;
        if (l <= node.mid) {
            v = (v + query(l, r, node.left)) % MOD;
        }
        if (r > node.mid) {
            v = (v + query(l, r, node.right)) % MOD;
        }
        return v;
    }

    void apply(Node node, long mul, long add) {
        // 合并先乘后加懒标记并同步更新区间和
        node.v = (node.v * mul + (node.r - node.l + 1) * add) % MOD;
        node.add = (node.add * mul + add) % MOD;
        node.mul = node.mul * mul % MOD;
    }

    void pushup(Node node) {
        node.v = (node.left.v + node.right.v) % MOD;
    }

    void pushdown(Node node) {
        if (node.left == null) {
            node.left = new Node(node.l, node.mid);
        }
        if (node.right == null) {
            node.right = new Node(node.mid + 1, node.r);
        }
        if (node.add != 0 || node.mul != 1) {
            // 将父节点未下传的乘加标记推送到左右子节点
            apply(node.left, node.mul, node.add);
            apply(node.right, node.mul, node.add);
            node.add = 0;
            node.mul = 1;
        }
    }
}

class Fancy {
    private int n;
    private SegmentTree tree = new SegmentTree();

    public void append(int val) {
        ++n;
        tree.modify(n, n, 1, val);
    }

    public void addAll(int inc) {
        tree.modify(1, n, 1, inc);
    }

    public void multAll(int m) {
        tree.modify(1, n, m, 0);
    }

    public int getIndex(int idx) {
        // 单点查询下标 idx+1 处的真实值
        return idx >= n ? -1 : tree.query(idx + 1, idx + 1);
    }
}
