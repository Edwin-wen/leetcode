// clang-format off
// ============================================================================
// 1649. 通过指令创建有序数组 - 方法一：树状数组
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
// 依次插入 instructions[i] = x 时，需要统计已插入元素中严格小于 x 和严格大于 x 的个数。
// 使用树状数组维护各数值的出现频次：query(x - 1) 即严格小于 x 的元素个数，
// i - query(x) 即严格大于 x 的元素个数，取两者较小值累加至答案，再执行 update(x, 1)。
//
// 【图示推演】
// 示例：instructions = [1, 5, 6, 2]
//   i=0, x=1: query(0)=0, 0-query(1)=0 -> cost=0，插入 1
//   i=1, x=5: query(4)=1, 1-query(5)=0 -> cost=0，插入 5
//   i=2, x=6: query(5)=2, 2-query(6)=0 -> cost=0，插入 6
//   i=3, x=2: query(1)=1, 3-query(2)=2 -> cost=min(1,2)=1，总代价=1
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为指令长度，M 为元素最大值。
// 空间复杂度：O(M)，树状数组存储空间。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    public void update(int x, int v) {
        while (x <= n) {
            c[x] += v;
            // 通过 lowbit 向上更新树状数组节点
            x += x & -x;
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            // 通过 lowbit 向下查询前缀频次和
            x -= x & -x;
        }
        return s;
    }
}

class Solution {
    public int createSortedArray(int[] instructions) {
        int m = 0;
        for (int x : instructions) {
            m = Math.max(m, x);
        }
        BinaryIndexedTree tree = new BinaryIndexedTree(m);
        int ans = 0;
        final int mod = (int) 1e9 + 7;
        for (int i = 0; i < instructions.length; ++i) {
            int x = instructions[i];
            // 计算插入 x 的最小代价：严格小于与严格大于个数取较小值
            int cost = Math.min(tree.query(x - 1), i - tree.query(x));
            ans = (ans + cost) % mod;
            // 将元素 x 的计数加 1
            tree.update(x, 1);
        }
        return ans;
    }
}