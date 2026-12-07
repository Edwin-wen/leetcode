// clang-format off
// ============================================================================
// 370. 区间加法 - 方法二：树状数组 + 差分思想
//
// 【题目描述】
// 假设你有一个长度为 n 的数组，初始情况下所有的数字均为 0，你将会被给出 k 个更新的操作。
//
// 其中，每个操作会被表示为一个三元组：[startIndex, endIndex, inc]，你需要将子数组 A[startIndex ... endIndex]（包括 startIndex 和 endIndex）增加 inc。
//
// 请你返回 k 次操作后的数组。
//
// 示例:
//
// 输入: length = 5, updates = [[1,3,2],[2,4,3],[0,2,-2]]
// 输出: [-2,0,3,5,3]
//
// 解释:
//
// 初始状态:
// [0,0,0,0,0]
//
// 进行了操作 [1,3,2] 后的状态:
// [0,2,2,2,0]
//
// 进行了操作 [2,4,3] 后的状态:
// [0,2,5,5,3]
//
// 进行了操作 [0,2,-2] 后的状态:
// [-2,0,3,5,3]
//
// 提示：
//
// - 1 <= length <= 10^5
//
// - 0 <= updates.length <= 10^4
//
// - 0 <= startIdx_i <= endIdx_i < length
//
// - -1000 <= inc_i <= 1000
//
// 【算法思路】
// 将差分思想与树状数组（Fenwick Tree）结合：维护原数组差分序列的树状数组（下标从 1 开始）。
// 对区间 [l, r] 加上 c，等价于在树状数组中执行单点更新 update(l + 1, c) 和 update(r + 2, -c)（r + 2 越界时循环条件 x <= n 自动忽略）。
// 全部更新完成后，位置 i 对应的原数组值即为差分数组的前缀和 query(i + 1)。
// 此写法便于在后续扩展为「边修改、边单点查询」的在线问题。
//
// 【图示推演】
// 示例 length = 5, updates = [[1, 3, 2], [2, 4, 3]]：
//   [1,3,2] -> bit.update(2, +2), bit.update(5, -2)
//   [2,4,3] -> bit.update(3, +3), bit.update(6, -3)（6 > 5 自动忽略）
//   逐位查询 query(1..5)：[0, 2, 5, 5, 3]。
//
// 【复杂度分析】
// 时间复杂度：O((k + n) log n)，每次更新和查询均为 O(log n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    public void update(int x, int delta) {
        // 沿树状数组父节点路径累加 delta
        for (; x <= n; x += x & -x) {
            c[x] += delta;
        }
    }

    public int query(int x) {
        int s = 0;
        // 沿 lowbit 回溯汇总 [1..x] 差分前缀和
        for (; x > 0; x -= x & -x) {
            s += c[x];
        }
        return s;
    }
}

class Solution {
    public int[] getModifiedArray(int length, int[][] updates) {
        var tree = new BinaryIndexedTree(length);
        for (var e : updates) {
            int l = e[0], r = e[1], c = e[2];
            // 区间 [l, r] 加 c 转换为 1-based 下标 l+1 加 c 与 r+2 减 c
            tree.update(l + 1, c);
            tree.update(r + 2, -c);
        }
        int[] ans = new int[length];
        for (int i = 0; i < length; ++i) {
            ans[i] = tree.query(i + 1);
        }
        return ans;
    }
}
