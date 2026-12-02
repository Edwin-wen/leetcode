// clang-format off
// ============================================================================
// 1259. 不相交的握手 - 方法一：记忆化搜索
//
// 【算法思路】
// 偶数个人围成一圈且握手连线互不相交，这是一个典型的卡特兰数递推问题。定义 dfs(i) 表示 i 个人围成一圈的不相交握手方案数。
// 边界情况：当 i < 2 时（0 人）只有 1 种方案。否则固定第 1 个人，枚举与他握手的对象：该连线将剩余 i - 2 个人分为左右两个独立的偶数子圆，人数分别为 l（0, 2, ..., i - 2）与 r = i - l - 2。
// 左右子圆内部互不干扰，方案数相乘并累加即得 dfs(i) = sum(dfs(l) * dfs(r)) % mod，使用记忆化数组 f 缓存中间结果。
//
// 【图示推演】
// numPeople = 6:
// l=0, r=4 -> dfs(0)*dfs(4) = 1 * 2 = 2
// l=2, r=2 -> dfs(2)*dfs(2) = 1 * 1 = 1
// l=4, r=0 -> dfs(4)*dfs(0) = 2 * 1 = 2 -> 总计 2 + 1 + 2 = 5
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n = numPeople，共有 O(n) 个偶数状态，每个状态枚举 O(n) 次划分。
// 空间复杂度：O(n)，用于记忆化缓存数组与递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private int[] f;
    private final int mod = (int) 1e9 + 7;

    public int numberOfWays(int numPeople) {
        f = new int[numPeople + 1];
        return dfs(numPeople);
    }

    private int dfs(int i) {
        // 递归边界：0 人时返回 1 种方案
        if (i < 2) {
            return 1;
        }
        if (f[i] != 0) {
            return f[i];
        }
        // 枚举连线左侧包含的偶数人数 l，保证两侧均可两两配对
        for (int l = 0; l < i; l += 2) {
            int r = i - l - 2;
            // 累加左右独立子问题的方案数乘积并取模
            f[i] = (int) ((f[i] + (1L * dfs(l) * dfs(r) % mod)) % mod);
        }
        return f[i];
    }
}