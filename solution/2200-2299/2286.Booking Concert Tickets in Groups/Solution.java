// clang-format off
// ============================================================================
// 2286. 以组为单位订音乐会的门票 - 方法一：线段树
//
// 【题目描述】
// 一个音乐会总共有 n 排座位，编号从 0 到 n - 1 ，每一排有 m 个座椅，编号为 0 到 m - 1 。你需要设计一个买票系统，针对以下情况进行座位安排：
//
// - 同一组的 k 位观众坐在 同一排座位，且座位连续 。
//
// - k 位观众中 每一位 都有座位坐，但他们 不一定 坐在一起。
//
// 由于观众非常挑剔，所以：
//
// - 只有当一个组里所有成员座位的排数都 小于等于 maxRow ，这个组才能订座位。每一组的 maxRow 可能 不同 。
//
// - 如果有多排座位可以选择，优先选择 最小 的排数。如果同一排中有多个座位可以坐，优先选择号码 最小 的。
//
// 请你实现 BookMyShow 类：
//
// - BookMyShow(int n, int m) ，初始化对象，n 是排数，m 是每一排的座位数。
//
// - int[] gather(int k, int maxRow) 返回长度为 2 的数组，表示 k 个成员中 第一个座位 的排数和座位编号，这 k 位成员必须坐在 同一排座位，且座位连续 。换言之，返回最小可能的 r 和 c 满足第 r 排中 [c, c + k - 1] 的座位都是空的，且 r <= maxRow 。如果 无法 安排座位，返回 [] 。
//
// - boolean scatter(int k, int maxRow) 如果组里所有 k 个成员 不一定 要坐在一起的前提下，都能在第 0 排到第 maxRow 排之间找到座位，那么请返回 true 。这种情况下，每个成员都优先找排数 最小 ，然后是座位编号最小的座位。如果不能安排所有 k 个成员的座位，请返回 false 。
//
// 示例 1：
//
// 输入：
// ["BookMyShow", "gather", "gather", "scatter", "scatter"]
// [[2, 5], [4, 0], [2, 0], [5, 1], [5, 1]]
// 输出：
// [null, [0, 0], [], true, false]
//
// 解释：
// BookMyShow bms = new BookMyShow(2, 5); // 总共有 2 排，每排 5 个座位。
// bms.gather(4, 0); // 返回 [0, 0]
//  // 这一组安排第 0 排 [0, 3] 的座位。
// bms.gather(2, 0); // 返回 []
//  // 第 0 排只剩下 1 个座位。
//  // 所以无法安排 2 个连续座位。
// bms.scatter(5, 1); // 返回 True
//  // 这一组安排第 0 排第 4 个座位和第 1 排 [0, 3] 的座位。
// bms.scatter(5, 1); // 返回 False
//  // 总共只剩下 1 个座位。
//
// 提示：
//
// - 1 <= n <= 5 * 10^4
//
// - 1 <= m, k <= 10^9
//
// - 0 <= maxRow <= n - 1
//
// - gather 和 scatter 总 调用次数不超过 5 * 10^4 次。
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