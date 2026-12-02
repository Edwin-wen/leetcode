// clang-format off
// ============================================================================
// 2407. 最长递增子序列 II - 方法一：值域线段树优化 DP
// 【算法思路】
// 设 f[v] 表示以数值 v 结尾、且相邻差不超过 k 的最长严格递增子序列长度。遍历到元素 v 时，其合法前驱值域为 [v - k, v - 1]，转移方程为 f[v] = max_{x in [v-k, v-1]} f[x] + 1。
// 由于值域最大为 max(nums) <= 10^5，使用值域线段树维护区间最大值：对每个元素 v，先 O(log V) 查询区间 [v - k, v - 1] 的最大值加 1 得到 t，再单点更新位置 v 的值为 t。
// 【图示推演】
// 以 nums = [4, 2, 1, 4, 3, 4, 5, 8, 15], k = 3 为例：
//   v=4: 查 [1,3] 得 0 -> f[4]=1
//   v=2: 查 [-1,1] 得 0 -> f[2]=1; v=1 -> f[1]=1
//   v=3: 查 [0,2] 得 f[2]=1 -> f[3]=2
//   v=4: 查 [1,3] 得 f[3]=2 -> f[4]=3
//   v=5: 查 [2,4] 得 f[4]=3 -> f[5]=4; v=8: 查 [5,7] 得 f[5]=4 -> f[8]=5
//   v=15: 查 [12,14] 得 0 -> f[15]=1  => 最长长度为 5
// 【复杂度分析】
// 时间复杂度：O(n log V)，其中 n 为数组长度，V = max(nums) <= 10^5 为值域上限。
// 空间复杂度：O(V)，线段树数组占用 4V 空间。
// ============================================================================
// clang-format on

class Solution {
    public int lengthOfLIS(int[] nums, int k) {
        int mx = nums[0];
        for (int v : nums) {
            mx = Math.max(mx, v);
        }
        SegmentTree tree = new SegmentTree(mx);
        int ans = 0;
        for (int v : nums) {
            // 查询值域区间 [v-k, v-1] 的最大长度并加 1
            int t = tree.query(1, v - k, v - 1) + 1;
            ans = Math.max(ans, t);
            // 单点更新线段树中位置 v 的值
            tree.modify(1, v, t);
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
            tr[u].v = v;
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

    public void pushup(int u) {
        // pushup 维护父节点为左右子节点的最大值
        tr[u].v = Math.max(tr[u << 1].v, tr[u << 1 | 1].v);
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
}