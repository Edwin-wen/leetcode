// clang-format off
// ============================================================================
// 2286. 以组为单位订音乐会的门票 - 方法一：线段树
//
// 【算法思路】
// 用线段树维护所有排（1-based 编号 1..n）的剩余座位数，每个节点记录区间剩余座位总和 s 与单排最大剩余座位数 mx。
// gather(k, maxRow)：通过 queryIdx 在 [1, maxRow+1] 上二分查找最左侧满足 mx >= k 的排号 i；若找到，则该排起始座位为 m - s，并将该排剩余座位数更新为 s - k。
// scatter(k, maxRow)：先用 querySum 检查 [1, maxRow+1] 总剩余座位是否不少于 k；若足够，则用 queryIdx 找到首个还有空座的排 i，从第 i 排起依次扣减空座直至凑满 k 个。
//
// 【图示推演】
// 以 n = 2, m = 5 为例（初始每排剩余 [5, 5]）：
//   gather(4, 0) -> 第 1 排剩余 5>=4 -> 分配 [0, 0]，剩余变为 [1, 5]
//   gather(2, 0) -> 第 1 排剩余 1<2  -> 无解，返回 []
//   scatter(5, 1)-> 总剩余 6>=5 -> 第 1 排扣 1 变 0，第 2 排扣 4 变 1 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：建树 O(n)；gather 单次 O(log n)；scatter 均摊 O(log n)（每排最多被清空一次）。
// 空间复杂度：O(n)，线段树数组占用 4n 空间。
// ============================================================================
// clang-format on

class Node {
    int l, r;
    long mx, s;
}

class SegmentTree {
    private Node[] tr;
    private int m;

    public SegmentTree(int n, int m) {
        this.m = m;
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
            tr[u].s = m;
            tr[u].mx = m;
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
        pushup(u);
    }

    public void modify(int u, int x, long v) {
        if (tr[u].l == x && tr[u].r == x) {
            tr[u].s = v;
            tr[u].mx = v;
            return;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        if (x <= mid) {
            modify(u << 1, x, v);
        } else {
            modify(u << 1 | 1, x, v);
        }
        pushup(u);
    }

    public long querySum(int u, int l, int r) {
        if (tr[u].l >= l && tr[u].r <= r) {
            return tr[u].s;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        long v = 0;
        if (l <= mid) {
            v += querySum(u << 1, l, r);
        }
        if (r > mid) {
            v += querySum(u << 1 | 1, l, r);
        }
        return v;
    }

    public int queryIdx(int u, int l, int r, int k) {
        if (tr[u].mx < k) {
            return 0;
        }
        if (tr[u].l == tr[u].r) {
            return tr[u].l;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        // 优先在左子树查找满足剩余座位 >= k 的最小排号
        if (tr[u << 1].mx >= k) {
            return queryIdx(u << 1, l, r, k);
        }
        if (r > mid) {
            return queryIdx(u << 1 | 1, l, r, k);
        }
        return 0;
    }

    private void pushup(int u) {
        tr[u].s = tr[u << 1].s + tr[u << 1 | 1].s;
        tr[u].mx = Math.max(tr[u << 1].mx, tr[u << 1 | 1].mx);
    }
}

class BookMyShow {
    private int n;
    private int m;
    private SegmentTree tree;

    public BookMyShow(int n, int m) {
        this.n = n;
        this.m = m;
        tree = new SegmentTree(n, m);
    }

    public int[] gather(int k, int maxRow) {
        ++maxRow;
        // 在线段树上查找 [1, maxRow] 中首个剩余座位 >= k 的排
        int i = tree.queryIdx(1, 1, maxRow, k);
        if (i == 0) {
            return new int[] {};
        }
        long s = tree.querySum(1, i, i);
        tree.modify(1, i, s - k);
        return new int[] {i - 1, (int) (m - s)};
    }

    public boolean scatter(int k, int maxRow) {
        ++maxRow;
        // 先判断前 maxRow 排的总剩余座位数是否足够分配 k 人
        if (tree.querySum(1, 1, maxRow) < k) {
            return false;
        }
        int i = tree.queryIdx(1, 1, maxRow, 1);
        for (int j = i; j <= n; ++j) {
            long s = tree.querySum(1, j, j);
            if (s >= k) {
                tree.modify(1, j, s - k);
                return true;
            }
            k -= s;
            tree.modify(1, j, 0);
        }
        return true;
    }
}

/**
 * Your BookMyShow object will be instantiated and called as such:
 * BookMyShow obj = new BookMyShow(n, m);
 * int[] param_1 = obj.gather(k,maxRow);
 * boolean param_2 = obj.scatter(k,maxRow);
 */