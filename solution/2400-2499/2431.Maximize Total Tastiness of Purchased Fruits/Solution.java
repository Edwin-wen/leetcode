// clang-format off
// ============================================================================
// 2431. 最大限度地提高购买水果的口味 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j, k) 表示从第 i 个水果开始考虑，剩余预算 j 元、剩余 k 张优惠券时能获得的最大总口味，答案为 dfs(0, maxAmount, maxCoupons)。
// 对第 i 个水果有三种决策：不购买（转移到 dfs(i+1, j, k)）；预算足够时原价购买（转移到 dfs(i+1, j - price[i], k) + tastiness[i]）；有券且预算足够半价时用券购买（转移到 dfs(i+1, j - floor(price[i]/2), k - 1) + tastiness[i]）。
// 取三者最大值并记忆化存储状态 (i, j, k)，避免重叠子问题重复计算。
//
// 【图示推演】
// 示例：price = [10, 20, 20], tastiness = [5, 8, 8], maxAmount = 20, maxCoupons = 1
// dfs(0, 20, 1):
//   ├─ 不买0 -> dfs(1, 20, 1)
//   ├─ 全价买0(花10, 得5) -> 5 + dfs(1, 10, 1)
//   │    └─ 用券买1(花10, 得8) -> 5 + 8 + dfs(2, 0, 0) = 13
//   └─ 用券买0(花5, 得5)  -> 5 + dfs(1, 15, 0) = 5
// 最大总口味为 13
//
// 【复杂度分析】
// - 时间复杂度：O(n * maxAmount * maxCoupons)，每个状态仅计算一次，转移耗时 O(1)。
// - 空间复杂度：O(n * maxAmount * maxCoupons)，用于记忆化表与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int[][][] f;
    private int[] price;
    private int[] tastiness;
    private int n;

    public int maxTastiness(int[] price, int[] tastiness, int maxAmount, int maxCoupons) {
        n = price.length;
        this.price = price;
        this.tastiness = tastiness;
        f = new int[n][maxAmount + 1][maxCoupons + 1];
        return dfs(0, maxAmount, maxCoupons);
    }

    private int dfs(int i, int j, int k) {
        if (i == n) {
            return 0;
        }
        if (f[i][j][k] != 0) {
            return f[i][j][k];
        }
        // 决策1：不买当前水果，直接考虑下一个
        int ans = dfs(i + 1, j, k);
        if (j >= price[i]) {
            // 决策2：预算足够时全价购买当前水果
            ans = Math.max(ans, dfs(i + 1, j - price[i], k) + tastiness[i]);
        }
        if (j >= price[i] / 2 && k > 0) {
            // 决策3：有剩余优惠券且预算够半价时用券购买
            ans = Math.max(ans, dfs(i + 1, j - price[i] / 2, k - 1) + tastiness[i]);
        }
        f[i][j][k] = ans;
        return ans;
    }
}