// clang-format off
// ============================================================================
// 1641. 统计字典序元音字符串的数目 - 方法一：记忆化搜索
// 【算法思路】
// 按字典序排列意味着后续选择的元音编号不能小于前一个元音编号。设计 dfs(i, j) 表示已选 i 个字符且当前可选最小元音编号为 j（0..4 对应 a..u）时的方案数。
// 边界条件：当 i >= n 时说明已构造出长度为 n 的合法字符串，返回 1。
// 转移：枚举下一个元音 k ∈ [j, 4]，累加 dfs(i + 1, k)，并用记忆化数组 f[i][j] 缓存结果避免重复计算。
// 【图示推演】
// n = 2, 元音编号 0(a), 1(e), 2(i), 3(o), 4(u)
// dfs(0, 0) = dfs(1, 0) + dfs(1, 1) + dfs(1, 2) + dfs(1, 3) + dfs(1, 4)
//   dfs(1, 0) = 5 (aa,ae,ai,ao,au)
//   dfs(1, 1) = 4 (ee,ei,eo,eu), dfs(1, 2) = 3, dfs(1, 3) = 2, dfs(1, 4) = 1
// 总计: 5 + 4 + 3 + 2 + 1 = 15
// 【复杂度分析】
// 时间复杂度：O(n * C^2)，其中 C = 5 为元音个数。
// 空间复杂度：O(n * C)，用于记忆化缓存与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][] f;
    private int n;

    public int countVowelStrings(int n) {
        this.n = n;
        f = new Integer[n][5];
        return dfs(0, 0);
    }

    private int dfs(int i, int j) {
        // 已选满 n 个元音，构成 1 个合法字符串
        if (i >= n) {
            return 1;
        }
        // 命中记忆化缓存直接返回
        if (f[i][j] != null) {
            return f[i][j];
        }
        int ans = 0;
        // 枚举不小于当前元音编号 j 的下一个元音 k
        for (int k = j; k < 5; ++k) {
            ans += dfs(i + 1, k);
        }
        return f[i][j] = ans;
    }
}