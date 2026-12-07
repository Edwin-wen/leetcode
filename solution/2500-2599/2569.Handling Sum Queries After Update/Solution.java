// clang-format off
// ============================================================================
// 2569. 更新数组后处理求和查询 - 方法一：线段树
//
// 【题目描述】
// 给你两个下标从 0 开始的数组 nums1 和 nums2 ，和一个二维数组 queries 表示一些操作。总共有 3 种类型的操作：
//
// - 操作类型 1 为 queries[i] = [1, l, r] 。你需要将 nums1 从下标 l 到下标 r 的所有 0 反转成 1 并且所有 1 反转成 0 。l 和 r 下标都从 0 开始。
//
// - 操作类型 2 为 queries[i] = [2, p, 0] 。对于 0 <= i < n 中的所有下标，令 nums2[i] = nums2[i] + nums1[i] * p 。
//
// - 操作类型 3 为 queries[i] = [3, 0, 0] 。求 nums2 中所有元素的和。
//
// 请你返回一个 数组，包含 所有第三种操作类型 的答案。
//
// 示例 1：
//
// 输入：nums1 = [1,0,1], nums2 = [0,0,0], queries = [[1,1,1],[2,1,0],[3,0,0]]
// 输出：[3]
// 解释：第一个操作后 nums1 变为 [1,1,1] 。第二个操作后，nums2 变成 [1,1,1] ，所以第三个操作的答案为 3 。所以返回 [3] 。
//
// 示例 2：
//
// 输入：nums1 = [1], nums2 = [5], queries = [[2,0,0],[3,0,0]]
// 输出：[5]
// 解释：第一个操作后，nums2 保持不变为 [5] ，所以第二个操作的答案是 5 。所以返回 [5] 。
//
// 提示：
//
// - 1 <= nums1.length,nums2.length <= 10^5
//
// - nums1.length = nums2.length
//
// - 1 <= queries.length <= 10^5
//
// - queries[i].length = 3
//
// - 0 <= l <= r <= nums1.length - 1
//
// - 0 <= p <= 10^6
//
// - 0 <= nums1[i] <= 1
//
// - 0 <= nums2[i] <= 10^9
//
// 【算法思路】
// 操作 3 仅查询 nums2 所有元素的总和，操作 2 使 nums2 总和增加 p * sum(nums1)，
// 因此无需维护 nums2 的每个元素，只需用一个 64 位整数 s 实时记录 sum(nums2)。
// 核心瓶颈在于操作 1 对 nums1 的区间 [l, r] 执行 0/1 翻转：使用带懒标记（lazy）的线段树维护 nums1 的区间和（1 的个数）。
// 整段翻转时，将 lazy 异或 1，区间和更新为 (r - l + 1) - s；操作 2 查询根节点总和并累加 p * sum(nums1) 到 s。
//
// 【图示推演】
// 以 nums1 = [1, 0, 1], nums2 = [0, 0, 0], queries = [[1,1,1],[2,1,0],[3,0,0]] 为例：
//   初始：s = 0，线段树根区间 [1,3] 和为 2
//   [1,1,1]：翻转 1-based [2,2] -> 根区间和变为 3
//   [2,1,0]：s += 1 * query(1,1,3) = 0 + 3 = 3
//   [3,0,0]：记录当前 s = 3，最终返回 [3]。
//
// 【复杂度分析】
// 时间复杂度：O(n + m log n)，其中 n 为数组长度，m 为操作次数，建树 O(n)，每次区间修改/查询 O(log n)。
// 空间复杂度：O(n)，线段树节点数组占用 4n 空间。
// ============================================================================
// clang-format on

class Node {
    int l, r;
    int s, lazy;
}

class SegmentTree {
    private Node[] tr;
    private int[] nums;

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
            tr[u].s = nums[l - 1];
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
        pushup(u);
    }

    public void modify(int u, int l, int r) {
        if (tr[u].l >= l && tr[u].r <= r) {
            // 完全覆盖目标区间时翻转懒标记并更新区间和
            tr[u].lazy ^= 1;
            tr[u].s = tr[u].r - tr[u].l + 1 - tr[u].s;
            return;
        }
        pushdown(u);
        int mid = (tr[u].l + tr[u].r) >> 1;
        if (l <= mid) {
            modify(u << 1, l, r);
        }
        if (r > mid) {
            modify(u << 1 | 1, l, r);
        }
        pushup(u);
    }

    public int query(int u, int l, int r) {
        if (tr[u].l >= l && tr[u].r <= r) {
            return tr[u].s;
        }
        pushdown(u);
        int mid = (tr[u].l + tr[u].r) >> 1;
        int res = 0;
        if (l <= mid) {
            res += query(u << 1, l, r);
        }
        if (r > mid) {
            res += query(u << 1 | 1, l, r);
        }
        return res;
    }

    private void pushup(int u) {
        tr[u].s = tr[u << 1].s + tr[u << 1 | 1].s;
    }

    private void pushdown(int u) {
        // 向下传递翻转懒标记以维护子节点状态
        if (tr[u].lazy == 1) {
            int mid = (tr[u].l + tr[u].r) >> 1;
            tr[u << 1].s = mid - tr[u].l + 1 - tr[u << 1].s;
            tr[u << 1].lazy ^= 1;
            tr[u << 1 | 1].s = tr[u].r - mid - tr[u << 1 | 1].s;
            tr[u << 1 | 1].lazy ^= 1;
            tr[u].lazy ^= 1;
        }
    }
}

class Solution {
    public long[] handleQuery(int[] nums1, int[] nums2, int[][] queries) {
        SegmentTree tree = new SegmentTree(nums1);
        long s = 0;
        for (int x : nums2) {
            s += x;
        }
        int m = 0;
        for (var q : queries) {
            if (q[0] == 3) {
                ++m;
            }
        }
        long[] ans = new long[m];
        int i = 0;
        for (var q : queries) {
            if (q[0] == 1) {
                tree.modify(1, q[1] + 1, q[2] + 1);
            } else if (q[0] == 2) {
                // 操作 2 用 long 防止溢出，累加 p * sum(nums1) 到 s
                s += 1L * q[1] * tree.query(1, 1, nums2.length);
            } else {
                ans[i++] = s;
            }
        }
        return ans;
    }
}