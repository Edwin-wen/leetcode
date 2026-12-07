// clang-format off
// ============================================================================
// 3109. 查找排列的下标 - 方法一：树状数组（康托展开）
// 【题目描述】
// 给定一个长度为 n 的数组 perm，它是 [1, 2, ..., n] 的一个排列，将 [1, 2, ..., n] 所有的排列放在数组中，并以 字典序 排序，返回这个数组中 perm 的下标。
//
// 由于答案可能非常大，返回值对 10^9 + 7 取模。
//
// 示例 1：
//
// 输入：perm = [1,2]
//
// 输出：0
//
// 解释：
//
// 按以下顺序只有 2 种排列：
//
// [1,2], [2,1]
//
// 并且 [1,2] 在下标 0。
//
// 示例 2：
//
// 输入：perm = [3,1,2]
//
// 输出：4
//
// 解释：
//
// 按以下顺序只有 6 种排列：
//
// [1,2,3], [1,3,2], [2,1,3], [2,3,1], [3,1,2], [3,2,1]
//
// 并且 [3,1,2] 在下标 4。
//
// 提示：
//
// - 1 <= n == perm.length <= 10^5
//
// - perm 是 [1, 2, ..., n] 的一个排列。
//
// 【算法思路】
// 排列的字典序下标等价于严格小于当前排列的排列总数。按位从左到右统计贡献：第 i 位若选择比 perm[i] 更小且尚未出现过的数字，后续 n - i - 1 位可任意排列，共有 (n - i - 1)! 种方案。
// 预处理阶乘数组 f[k] = k! mod (10^9 + 7)，并用树状数组维护已遍历过的数字集合。
// 遍历到 perm[i] 时，小于 perm[i] 且未使用的数字个数为 cnt = perm[i] - 1 - query(perm[i])，将 cnt * f[n - i - 1] 累加至答案，并将 perm[i] 加入树状数组。
// 【图示推演】
// 示例：perm = [3, 1, 2]，n = 3，阶乘 f = [1, 1, 2]
// i = 0, x = 3：已用集合 {}，cnt = 3 - 1 - 0 = 2 -> ans += 2 * f[2] = 4，标记 3
// i = 1, x = 1：已用集合 {3}，cnt = 1 - 1 - 0 = 0 -> ans += 0 * f[1] = 0，标记 1
// i = 2, x = 2：已用集合 {1,3}，cnt = 2 - 1 - 1 = 0 -> ans += 0 * f[0] = 0，标记 2
// 最终返回 ans = 4（对应 [1,2,3],[1,3,2],[2,1,3],[2,3,1] 共 4 个更小排列）
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为排列长度，每个元素执行一次树状数组查询与单点更新。
// 空间复杂度：O(n)，用于存储阶乘数组与树状数组。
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
        for (; x <= n; x += x & -x) {
            c[x] += delta;
        }
    }

    public int query(int x) {
        int s = 0;
        for (; x > 0; x -= x & -x) {
            s += c[x];
        }
        return s;
    }
}

class Solution {
    public int getPermutationIndex(int[] perm) {
        final int mod = (int) 1e9 + 7;
        long ans = 0;
        int n = perm.length;
        BinaryIndexedTree tree = new BinaryIndexedTree(n + 1);
        long[] f = new long[n];
        f[0] = 1;
        for (int i = 1; i < n; ++i) {
            // 预处理阶乘数组 f[i] = i! mod (10^9 + 7)
            f[i] = f[i - 1] * i % mod;
        }
        for (int i = 0; i < n; ++i) {
            // 统计比 perm[i] 小且尚未出现的数字个数
            int cnt = perm[i] - 1 - tree.query(perm[i]);
            // 累加该位选更小数时后续全排列的贡献并取模
            ans = (ans + cnt * f[n - i - 1] % mod) % mod;
            // 在树状数组中标记 perm[i] 已使用
            tree.update(perm[i], 1);
        }
        return (int) ans;
    }
}