// clang-format off
// ============================================================================
// 3165. 不包含相邻元素的子序列的最大和 - 方法一：线段树
//
// 【题目描述】
// 给你一个整数数组 nums 和一个二维数组 queries，其中 queries[i] = [pos_i, x_i]。
//
// 对于每个查询 i，首先将 nums[pos_i] 设置为 x_i，然后计算查询 i 的答案，该答案为 nums 中 不包含相邻元素 的 子序列 的 最大 和。
//
// 返回所有查询的答案之和。
//
// 由于最终答案可能非常大，返回其对 10^9 + 7 取余 的结果。
//
// 子序列 是指从另一个数组中删除一些或不删除元素而不改变剩余元素顺序得到的数组。
//
// 示例 1：
//
// 输入：nums = [3,5,9], queries = [[1,-2],[0,-3]]
//
// 输出：21
//
// 解释：
//
// 执行第 1 个查询后，nums = [3,-2,9]，不包含相邻元素的子序列的最大和为 3 + 9 = 12。
//
// 执行第 2 个查询后，nums = [-3,-2,9]，不包含相邻元素的子序列的最大和为 9 。
//
// 示例 2：
//
// 输入：nums = [0,-1], queries = [[0,-5]]
//
// 输出：0
//
// 解释：
//
// 执行第 1 个查询后，nums = [-5,-1]，不包含相邻元素的子序列的最大和为 0（选择空子序列）。
//
// 提示：
//
// - 1 <= nums.length <= 5 * 10^4
//
// - -10^5 <= nums[i] <= 10^5
//
// - 1 <= queries.length <= 5 * 10^4
//
// - queries[i] == [pos_i, x_i]
//
// - 0 <= pos_i <= nums.length - 1
//
// - -10^5 <= x_i <= 10^5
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
public:
    int l, r;
    long long s00, s01, s10, s11;

    Node(int l, int r)
        : l(l)
        , r(r)
        , s00(0)
        , s01(0)
        , s10(0)
        , s11(0) {}
};

class SegmentTree {
public:
    vector<Node*> tr;

    SegmentTree(int n)
        : tr(n << 2) {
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

    long long query(int u, int l, int r) {
        if (tr[u]->l >= l && tr[u]->r <= r) {
            return tr[u]->s11;
        }
        int mid = (tr[u]->l + tr[u]->r) >> 1;
        long long ans = 0;
        if (r <= mid) {
            ans = query(u << 1, l, r);
        }
        if (l > mid) {
            ans = max(ans, query(u << 1 | 1, l, r));
        }
        return ans;
    }

    void pushup(int u) {
        Node* left = tr[u << 1];
        Node* right = tr[u << 1 | 1];
        // 合并左右子区间四个端点约束状态，确保相邻交界处不同时选取
        tr[u]->s00 = max(left->s00 + right->s10, left->s01 + right->s00);
        tr[u]->s01 = max(left->s00 + right->s11, left->s01 + right->s01);
        tr[u]->s10 = max(left->s10 + right->s10, left->s11 + right->s00);
        tr[u]->s11 = max(left->s10 + right->s11, left->s11 + right->s01);
    }

    void modify(int u, int x, int v) {
        if (tr[u]->l == tr[u]->r) {
            // 叶子节点可选可不选，故 s11 取 max(0, v)，其余状态为 0
            tr[u]->s11 = max(0LL, (long long) v);
            return;
        }
        int mid = (tr[u]->l + tr[u]->r) >> 1;
        if (x <= mid) {
            modify(u << 1, x, v);
        } else {
            modify(u << 1 | 1, x, v);
        }
        pushup(u);
    }

    ~SegmentTree() {
        for (auto node : tr) {
            delete node;
        }
    }
};

class Solution {
public:
    int maximumSumSubsequence(vector<int>& nums, vector<vector<int>>& queries) {
        int n = nums.size();
        SegmentTree tree(n);
        for (int i = 0; i < n; ++i) {
            tree.modify(1, i + 1, nums[i]);
        }
        long long ans = 0;
        const int mod = 1e9 + 7;
        for (const auto& q : queries) {
            // 单点更新后查询整个区间 [1, n] 的最大不相邻子序列和并取模
            tree.modify(1, q[0] + 1, q[1]);
            ans = (ans + tree.query(1, 1, n)) % mod;
        }
        return (int) ans;
    }
};
