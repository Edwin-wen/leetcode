// clang-format off
// ============================================================================
// 2431. 最大限度地提高购买水果的口味 - 方法一：记忆化搜索
//
// 【题目描述】
// 你有两个非负整数数组 price 和 tastiness，两个数组的长度都是 n。同时给你两个非负整数 maxAmount 和 maxCoupons。
//
// 对于范围 [0, n - 1] 中的每一个整数 i:
//
// -
//
// price[i] 描述了第 i 个水果的价格。
//
// - tastiness[i] 描述了第 i 个水果的味道。
//
// 你想购买一些水果，这样总的味道是最大的，总价不超过 maxAmount。
//
// 此外，你还可以用优惠券以 半价 购买水果 (向下取整到最接近的整数)。您最多可以使用 maxCoupons 次该优惠券。
//
// 返回可购买的最大总口味。
//
// 注意:
//
// - 每个水果最多只能购买一次。
//
// - 一个水果你最多只能用一次折价券。
//
// 示例 1:
//
// 输入: price = [10,20,20], tastiness = [5,8,8], maxAmount = 20, maxCoupons = 1
// 输出: 13
// 解释: 可以用以下方法来达到总口味:
// - 无优惠券买第一个水果，总价= 0 + 10，总口味= 0 + 5。
// - 用优惠券买第二个水果，总价= 10 + 10，总口味= 5 + 8。
// - 不购买第三个水果，总价= 20，总口味= 13。
// 可以证明 13 是所能得到的最大总口味。
//
// 示例 2:
//
// 输入: price = [10,15,7], tastiness = [5,8,20], maxAmount = 10, maxCoupons = 2
// 输出: 28
// 解释: 可以用以下方法使总口味达到 20:
// - 不买第一个水果，这样总价= 0，总口味= 0。
// - 用优惠券买第二个水果，总价= 0 + 7，总口味= 0 + 8。
// - 用优惠券买第三个水果，总价= 7 + 3，总口味= 8 + 20。
// 可以证明，28 是所能得到的最大总口味。
//
// 提示:
//
// - n == price.length == tastiness.length
//
// - 1 <= n <= 100
//
// - 0 <= price[i], tastiness[i], maxAmount <= 1000
//
// - 0 <= maxCoupons <= 5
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