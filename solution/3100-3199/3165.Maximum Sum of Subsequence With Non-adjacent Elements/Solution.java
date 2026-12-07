// clang-format off
// ============================================================================
// 3165. 不包含相邻元素的子序列的最大和 - 方法一：线段树
//
// 【算法思路】
// 每次单点修改后需要快速求整个数组不包含相邻元素的子序列最大和（类似动态打家劫舍），适合用线段树维护区间 DP 状态。
// 每个线段树节点维护四个状态：s00（不选左端、不选右端）、s01（不选左端、可选右端）、s10（可选左端、不选右端）、s11（可选左端、可选右端）。合并左右子区间时，保证左子区间右端点与右子区间左端点不同时被选即可 O(1) pushup。每次单点修改后取根节点 s11 累加并取模。
//
// 【图示推演】
// 示例：nums = [3, 5, 9], queries = [[1, -2], [0, -3]]
//   叶子初始化：s11 = max(0, v)，其余 s00 = s01 = s10 = 0
//   查询 1：nums[1] = -2 -> 数组 [3, -2, 9]
//     左半 [3, -2]：s10 = 3, s11 = 3；右半 [9]：s11 = 9
//     合并根节点 s11 = max(left.s10 + right.s11, left.s11 + right.s01) = max(3+9, 3+0) = 12
//   查询 2：nums[0] = -3 -> 数组 [-3, -2, 9] -> 根节点 s11 = 9
//   累计答案 = (12 + 9) % (10^9+7) = 21
//
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，建树初始化 O(n log n)，每次单点修改与查询 O(log n)。
// 空间复杂度：O(n)，线段树节点数组大小约为 4n。
// ============================================================================
// clang-format on

class Node {
    int l, r;
    long s00, s01, s10, s11;

    Node(int l, int r) {
        this.l = l;
        this.r = r;
        this.s00 = this.s01 = this.s10 = this.s11 = 0;
    }
}

class SegmentTree {
    Node[] tr;

    SegmentTree(int n) {
        tr = new Node[n * 4];
        build(1, 1, n);
    }

    void build(int u, int l, int r) {
        tr[u] = new Node(l, r);
        if (l == r) {
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
    }

    long query(int u, int l, int r) {
        if (tr[u].l >= l && tr[u].r <= r) {
            return tr[u].s11;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        long ans = 0;
        if (r <= mid) {
            ans = query(u << 1, l, r);
        }
        if (l > mid) {
            ans = Math.max(ans, query(u << 1 | 1, l, r));
        }
        return ans;
    }

    void pushup(int u) {
        Node left = tr[u << 1];
        Node right = tr[u << 1 | 1];
        // 根据左右子区间的端点选取状态合并出父节点的四个状态
        tr[u].s00 = Math.max(left.s00 + right.s10, left.s01 + right.s00);
        tr[u].s01 = Math.max(left.s00 + right.s11, left.s01 + right.s01);
        tr[u].s10 = Math.max(left.s10 + right.s10, left.s11 + right.s00);
        tr[u].s11 = Math.max(left.s10 + right.s11, left.s11 + right.s01);
    }

    void modify(int u, int x, int v) {
        if (tr[u].l == tr[u].r) {
            // 叶子节点若值为负则不选，s11 置为 max(0, v)
            tr[u].s11 = Math.max(0, v);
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
}

class Solution {
    public int maximumSumSubsequence(int[] nums, int[][] queries) {
        int n = nums.length;
        SegmentTree tree = new SegmentTree(n);
        for (int i = 0; i < n; ++i) {
            tree.modify(1, i + 1, nums[i]);
        }
        long ans = 0;
        final int mod = (int) 1e9 + 7;
        for (int[] q : queries) {
            // 单点修改后累加全区间最优解并对 10^9+7 取模
            tree.modify(1, q[0] + 1, q[1]);
            ans = (ans + tree.query(1, 1, n)) % mod;
        }
        return (int) ans;
    }
}
