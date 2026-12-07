// clang-format off
// ============================================================================
// 1649. 通过指令创建有序数组 - 方法二：线段树
//
// 【题目描述】
// 给你一个整数数组 instructions ，你需要根据 instructions 中的元素创建一个有序数组。一开始你有一个空的数组 nums ，你需要 从左到右 遍历 instructions 中的元素，将它们依次插入 nums 数组中。每一次插入操作的 代价 是以下两者的 较小值 ：
//
// - nums 中 严格小于 instructions[i] 的数字数目。
//
// - nums 中 严格大于 instructions[i] 的数字数目。
//
// 比方说，如果要将 3 插入到 nums = [1,2,3,5] ，那么插入操作的 代价 为 min(2, 1) (元素 1 和 2 小于 3 ，元素 5 大于 3 ），插入后 nums 变成 [1,2,3,3,5] 。
//
// 请你返回将 instructions 中所有元素依次插入 nums 后的 总最小代价 。由于答案会很大，请将它对 10^9 + 7 取余 后返回。
//
// 示例 1：
//
// 输入：instructions = [1,5,6,2]
// 输出：1
// 解释：一开始 nums = [] 。
// 插入 1 ，代价为 min(0, 0) = 0 ，现在 nums = [1] 。
// 插入 5 ，代价为 min(1, 0) = 0 ，现在 nums = [1,5] 。
// 插入 6 ，代价为 min(2, 0) = 0 ，现在 nums = [1,5,6] 。
// 插入 2 ，代价为 min(1, 2) = 1 ，现在 nums = [1,2,5,6] 。
// 总代价为 0 + 0 + 0 + 1 = 1 。
//
// 示例 2:
//
// 输入：instructions = [1,2,3,6,5,4]
// 输出：3
// 解释：一开始 nums = [] 。
// 插入 1 ，代价为 min(0, 0) = 0 ，现在 nums = [1] 。
// 插入 2 ，代价为 min(1, 0) = 0 ，现在 nums = [1,2] 。
// 插入 3 ，代价为 min(2, 0) = 0 ，现在 nums = [1,2,3] 。
// 插入 6 ，代价为 min(3, 0) = 0 ，现在 nums = [1,2,3,6] 。
// 插入 5 ，代价为 min(3, 1) = 1 ，现在 nums = [1,2,3,5,6] 。
// 插入 4 ，代价为 min(3, 2) = 2 ，现在 nums = [1,2,3,4,5,6] 。
// 总代价为 0 + 0 + 0 + 0 + 1 + 2 = 3 。
//
// 示例 3：
//
// 输入：instructions = [1,3,3,3,2,4,2,1,2]
// 输出：4
// 解释：一开始 nums = [] 。
// 插入 1 ，代价为 min(0, 0) = 0 ，现在 nums = [1] 。
// 插入 3 ，代价为 min(1, 0) = 0 ，现在 nums = [1,3] 。
// 插入 3 ，代价为 min(1, 0) = 0 ，现在 nums = [1,3,3] 。
// 插入 3 ，代价为 min(1, 0) = 0 ，现在 nums = [1,3,3,3] 。
// 插入 2 ，代价为 min(1, 3) = 1 ，现在 nums = [1,2,3,3,3] 。
// 插入 4 ，代价为 min(5, 0) = 0 ，现在 nums = [1,2,3,3,3,4] 。
// 插入 2 ，代价为 min(1, 4) = 1 ，现在 nums = [1,2,2,3,3,3,4] 。
// 插入 1 ，代价为 min(0, 6) = 0 ，现在 nums = [1,1,2,2,3,3,3,4] 。
// 插入 2 ，代价为 min(2, 4) = 2 ，现在 nums = [1,1,2,2,2,3,3,3,4] 。
// 总代价为 0 + 0 + 0 + 0 + 1 + 0 + 1 + 0 + 2 = 4 。
//
// 提示：
//
// - 1 <= instructions.length <= 10^5
//
// - 1 <= instructions[i] <= 10^5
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