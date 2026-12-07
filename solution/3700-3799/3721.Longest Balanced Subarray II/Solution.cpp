// clang-format off
// ============================================================================
// 3721. 最长平衡子数组 II - 方法一：线段树 + 前缀和 + 哈希表
//
// 【题目描述】
// 给你一个整数数组 nums。
//
// 如果子数组中 不同偶数 的数量等于 不同奇数 的数量，则称该 子数组 是 平衡的 。
//
// 返回 最长 平衡子数组的长度。
//
// 子数组 是数组中连续且 非空 的一段元素序列。
//
// 示例 1:
//
// 输入: nums = [2,5,4,3]
//
// 输出: 4
//
// 解释:
//
// - 最长平衡子数组是 [2, 5, 4, 3]。
//
// - 它有 2 个不同的偶数 [2, 4] 和 2 个不同的奇数 [5, 3]。因此，答案是 4 。
//
// 示例 2:
//
// 输入: nums = [3,2,2,5,4]
//
// 输出: 5
//
// 解释:
//
// - 最长平衡子数组是 [3, 2, 2, 5, 4] 。
//
// - 它有 2 个不同的偶数 [2, 4] 和 2 个不同的奇数 [3, 5]。因此，答案是 5。
//
// 示例 3:
//
// 输入: nums = [1,2,3,2]
//
// 输出: 3
//
// 解释:
//
// - 最长平衡子数组是 [2, 3, 2]。
//
// - 它有 1 个不同的偶数 [2] 和 1 个不同的奇数 [3]。因此，答案是 3。
//
// 提示:
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// 【算法思路】
// 1. 将每个不同奇数贡献记为 +1、不同偶数贡献记为 -1，子数组 [pos+1..i] 平衡等价于其区间贡献和为 0，即前缀和 pre[pos] == pre[i]（记为 now）。
// 2. 从左到右枚举右端点 i，用哈希表 last 记录每个数上一次出现的位置：若 nums[i-1] 之前在 last[x] 出现过，则先在线段树上对后缀区间 [last[x], n] 撤销旧贡献（-det），再对 [i, n] 加上新贡献（+det），并同步更新 now。
// 3. 线段树维护区间前缀和的最小值 mn、最大值 mx 及区间加懒标记 lazy；由于相邻前缀和之差至多为 1（连续介值性），只要目标值 now 落在左子树的 [mn, mx] 内就一定存在等于 now 的位置，从而可在 O(log n) 时间内线段树上二分找到最小下标 pos，更新答案 max(ans, i - pos)。
//
// 【图示推演】
// 示例: nums = [1, 2, 3, 2]
//   i=1(x=1,det=+1): [1..4]+1, now=1 -> 最早 pre=1 在 pos=1 -> 1-1=0
//   i=2(x=2,det=-1): [2..4]-1, now=0 -> 最早 pre=0 在 pos=0 -> 2-0=2
//   i=3(x=3,det=+1): [3..4]+1, now=1 -> 最早 pre=1 在 pos=1 -> 3-1=2
//   i=4(x=2,det=-1): 撤销 last[2]=2([2..4]+1), 再 [4..4]-1, now=1 -> 最早 pre=1 在 pos=1 -> 4-1=3
//   返回 ans = 3
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个右端点执行常数次线段树区间加与线段树上二分查询，单次 O(log n)。
// 空间复杂度：O(n)，线段树与哈希表均占用 O(n) 空间。
// ============================================================================
// clang-format on

/*
 * Segment tree node.
 * It maintains:
 *  - [l, r] : the covered index range
 *  - mn     : minimum prefix sum in this range
 *  - mx     : maximum prefix sum in this range
 *  - lazy   : lazy propagation value (range add)
 */
class Node {
public:
    int l = 0, r = 0;
    int mn = 0, mx = 0;
    int lazy = 0;
};

/*
 * Segment Tree that supports:
 *  1. Range add
 *  2. Query the smallest index whose prefix sum equals a given value
 */
class SegmentTree {
public:
    SegmentTree(int n) {
        tr.resize(n << 2);
        for (int i = 0; i < (int) tr.size(); ++i) {
            tr[i] = new Node();
        }
        // Build the tree on range [0, n]
        build(1, 0, n);
    }

    /*
     * Add value v to all prefix sums in range [l, r]
     */
    void modify(int u, int l, int r, int v) {
        if (tr[u]->l >= l && tr[u]->r <= r) {
            apply(u, v);
            return;
        }
        pushdown(u);
        int mid = (tr[u]->l + tr[u]->r) >> 1;
        if (l <= mid) modify(u << 1, l, r, v);
        if (r > mid) modify(u << 1 | 1, l, r, v);
        pushup(u);
    }

    /*
     * Binary search on the segment tree.
     * Find the smallest index pos such that prefix_sum[pos] == target.
     *
     * The key observation:
     * If target is within [mn, mx] of a segment, then such a position
     * must exist inside this segment.
     */
    // 线段树上二分：利用前缀和连续介值性，优先在左子树寻找最早等于 target 的下标
    int query(int u, int target) {
        if (tr[u]->l == tr[u]->r) {
            return tr[u]->l;
        }
        pushdown(u);
        int lc = u << 1, rc = u << 1 | 1;
        if (tr[lc]->mn <= target && target <= tr[lc]->mx) {
            return query(lc, target);
        }
        return query(rc, target);
    }

private:
    vector<Node*> tr;

    /*
     * Build an empty segment tree.
     * Initial prefix sums are all zero.
     */
    void build(int u, int l, int r) {
        tr[u]->l = l;
        tr[u]->r = r;
        tr[u]->mn = tr[u]->mx = 0;
        tr[u]->lazy = 0;
        if (l == r) return;
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
    }

    /*
     * Apply a range add to node u.
     */
    void apply(int u, int v) {
        tr[u]->mn += v;
        tr[u]->mx += v;
        tr[u]->lazy += v;
    }

    /*
     * Push information from children to parent.
     */
    void pushup(int u) {
        tr[u]->mn = min(tr[u << 1]->mn, tr[u << 1 | 1]->mn);
        tr[u]->mx = max(tr[u << 1]->mx, tr[u << 1 | 1]->mx);
    }

    /*
     * Push lazy tag down to children.
     */
    void pushdown(int u) {
        if (tr[u]->lazy != 0) {
            apply(u << 1, tr[u]->lazy);
            apply(u << 1 | 1, tr[u]->lazy);
            tr[u]->lazy = 0;
        }
    }
};

class Solution {
public:
    int longestBalanced(vector<int>& nums) {
        int n = nums.size();
        SegmentTree st(n);

        /*
         * last[x] = the most recent position where value x appeared
         */
        unordered_map<int, int> last;

        int now = 0; // current prefix sum
        int ans = 0; // answer

        /*
         * Enumerate the right endpoint of the subarray
         */
        for (int i = 1; i <= n; ++i) {
            int x = nums[i - 1];

            /*
             * Contribution of x:
             *  +1 if x is odd
             *  -1 if x is even
             */
            int det = (x & 1) ? 1 : -1;

            /*
             * If x appeared before, remove its previous contribution
             */
            // 若 x 之前出现过，先在后缀区间 [last[x], n] 撤销其旧贡献
            if (last.count(x)) {
                st.modify(1, last[x], n, -det);
                now -= det;
            }

            /*
             * Add current contribution of x
             */
            last[x] = i;
            st.modify(1, i, n, det);
            now += det;

            /*
             * Find the smallest position pos such that
             * prefix_sum[pos] == now
             */
            // 查询最早出现当前前缀和 now 的下标 pos，更新最长平衡子数组长度
            int pos = st.query(1, now);

            /*
             * Update the maximum balanced subarray length
             */
            ans = max(ans, i - pos);
        }

        return ans;
    }
};
