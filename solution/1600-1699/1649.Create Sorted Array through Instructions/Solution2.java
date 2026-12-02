// clang-format off
// ============================================================================
// 1649. 通过指令创建有序数组 - 方法二：线段树
//
// 【算法思路】
// 使用线段树维护值域 [1, M] 内各数字的出现次数区间和。
// 插入 num 前，查询 [1, num - 1] 得到严格小于 num 的个数 a，
// 用总个数减去 [1, num] 的个数得到严格大于 num 的个数 b，累加 min(a, b) 后单点加 1。
//
// 【图示推演】
// 示例：instructions = [1, 5, 6, 2]（值域 [1, 6]）
//   插入 1: [1,0]=0, (1,6]=0 -> cost=0 -> 频次 {1:1}
//   插入 5: [1,4]=1, (5,6]=0 -> cost=0 -> 频次 {1:1, 5:1}
//   插入 6: [1,5]=2, (6,6]=0 -> cost=0 -> 频次 {1:1, 5:1, 6:1}
//   插入 2: [1,1]=1, (2,6]=2 -> cost=min(1,2)=1 -> 总代价=1
//
// 【复杂度分析】
// 时间复杂度：O(M + n log M)，建树 O(M)，每次查询与修改 O(log M)。
// 空间复杂度：O(M)，线段树需开 4M 节点空间。
// ============================================================================
// clang-format on

class Solution {
    public int createSortedArray(int[] instructions) {
        int n = 100010;
        int mod = (int) 1e9 + 7;
        SegmentTree tree = new SegmentTree(n);
        int ans = 0;
        for (int num : instructions) {
            // 查询 [1, num-1] 统计严格小于 num 的个数
            int a = tree.query(1, 1, num - 1);
            // 用总数减去 [1, num] 统计严格大于 num 的个数
            int b = tree.query(1, 1, n) - tree.query(1, 1, num);
            ans += Math.min(a, b);
            ans %= mod;
            // 单点更新线段树，num 出现次数加 1
            tree.modify(1, num, 1);
        }
        return ans;
    }
}

class Node {
    int l;
    int r;
    int v;
}

class SegmentTree {
    private Node[] tr;

    public SegmentTree(int n) {
        tr = new Node[4 * n];
        for (int i = 0; i < tr.length; ++i) {
            tr[i] = new Node();
        }
        build(1, 1, n);
    }

    public void build(int u, int l, int r) {
        tr[u].l = l;
        tr[u].r = r;
        if (l == r) {
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
    }

    public void modify(int u, int x, int v) {
        if (tr[u].l == x && tr[u].r == x) {
            tr[u].v += v;
            return;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        if (x <= mid) {
            modify(u << 1, x, v);
        } else {
            modify(u << 1 | 1, x, v);
        }
        // 修改子节点后向上更新当前节点区间和
        pushup(u);
    }

    public void pushup(int u) {
        tr[u].v = tr[u << 1].v + tr[u << 1 | 1].v;
    }

    public int query(int u, int l, int r) {
        // 节点区间完全包含在查询区间内，直接返回区间和
        if (tr[u].l >= l && tr[u].r <= r) {
            return tr[u].v;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        int v = 0;
        if (l <= mid) {
            v += query(u << 1, l, r);
        }
        if (r > mid) {
            v += query(u << 1 | 1, l, r);
        }
        return v;
    }
}