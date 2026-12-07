// clang-format off
// ============================================================================
// 638. 大礼包 - 方法一：状态压缩 + 记忆化搜索
//
// 【题目描述】
// 在 LeetCode 商店中， 有 n 件在售的物品。每件物品都有对应的价格。然而，也有一些大礼包，每个大礼包以优惠的价格捆绑销售一组物品。
//
// 给你一个整数数组 price 表示物品价格，其中 price[i] 是第 i 件物品的价格。另有一个整数数组 needs 表示购物清单，其中 needs[i] 是需要购买第 i 件物品的数量。
//
// 还有一个数组 special 表示大礼包，special[i] 的长度为 n + 1 ，其中 special[i][j] 表示第 i 个大礼包中内含第 j 件物品的数量，且 special[i][n] （也就是数组中的最后一个整数）为第 i 个大礼包的价格。
//
// 返回 确切 满足购物清单所需花费的最低价格，你可以充分利用大礼包的优惠活动。你不能购买超出购物清单指定数量的物品，即使那样会降低整体价格。任意大礼包可无限次购买。
//
// 示例 1：
//
// 输入：price = [2,5], special = [[3,0,5],[1,2,10]], needs = [3,2]
// 输出：14
// 解释：有 A 和 B 两种物品，价格分别为 ¥2 和 ¥5 。
// 大礼包 1 ，你可以以 ¥5 的价格购买 3A 和 0B 。
// 大礼包 2 ，你可以以 ¥10 的价格购买 1A 和 2B 。
// 需要购买 3 个 A 和 2 个 B ， 所以付 ¥10 购买 1A 和 2B（大礼包 2），以及 ¥4 购买 2A 。
//
// 示例 2：
//
// 输入：price = [2,3,4], special = [[1,1,0,4],[2,2,1,9]], needs = [1,2,1]
// 输出：11
// 解释：A ，B ，C 的价格分别为 ¥2 ，¥3 ，¥4 。
// 可以用 ¥4 购买 1A 和 1B ，也可以用 ¥9 购买 2A ，2B 和 1C 。
// 需要买 1A ，2B 和 1C ，所以付 ¥4 买 1A 和 1B（大礼包 1），以及 ¥3 购买 1B ， ¥4 购买 1C 。
// 不可以购买超出待购清单的物品，尽管购买大礼包 2 更加便宜。
//
// 提示：
//
// - n == price.length == needs.length
//
// - 1 <= n <= 6
//
// - 0 <= price[i], needs[i] <= 10
//
// - 1 <= special.length <= 100
//
// - special[i].length == n + 1
//
// - 0 <= special[i][j] <= 50
//
// - 生成的输入对于 0 <= j <= n - 1 至少有一个 special[i][j] 非零。
//
// 【算法思路】
// 物品种类 n <= 6 且每种需求至多 10 件，因此可用 4 个二进制位编码一种物品的剩余需求量，整个购物清单压缩为一个不超过 24 位的整数 mask。
// 定义 dfs(cur) 返回满足剩余清单 cur 的最低花费：先计算全部按单品原价购买的花费作为基准，再遍历每个大礼包，若该礼包内每种物品均不超过当前剩余需求，则扣除对应位段得到 nxt 并递归转移，同时用哈希表记忆化每个状态。
//
// 【图示推演】
// price = [2, 5], special = [[3,0,5], [1,2,10]], needs = [3, 2]
//   压缩编码 (每项4位): needs=[3,2] -> mask = (2 << 4) | 3 = 0x23
//   dfs(0x23):
//     原价直接买: 3*2 + 2*5 = 16
//     用礼包1 [3,0,5]: 剩 [0,2] -> 5 + dfs(0x20) = 5 + 10 = 15
//     用礼包2 [1,2,10]: 剩 [2,0] -> 10 + dfs(0x02) = 10 + 4 = 14 (最优)
//
// 【复杂度分析】
// 时间复杂度 O(n * k * m^n)，空间复杂度 O(m^n)，其中 n <= 6 为物品种数，k 为大礼包数，m <= 11 为每种需求的状态数。
// ============================================================================
// clang-format on

class Solution {
    private final int bits = 4;
    private int n;
    private List<Integer> price;
    private List<List<Integer>> special;
    private Map<Integer, Integer> f = new HashMap<>();

    public int shoppingOffers(
        List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        n = needs.size();
        this.price = price;
        this.special = special;
        int mask = 0;
        // 把每种商品需求压缩为 4 位位段，拼成状态整数 mask
        for (int i = 0; i < n; ++i) {
            mask |= needs.get(i) << (i * bits);
        }
        return dfs(mask);
    }

    private int dfs(int cur) {
        // 记忆化搜索：若状态已缓存则直接返回结果
        if (f.containsKey(cur)) {
            return f.get(cur);
        }
        int ans = 0;
        // 初始化最优花费为剩余商品全按原价购买的价格
        for (int i = 0; i < n; ++i) {
            ans += price.get(i) * (cur >> (i * bits) & 0xf);
        }
        for (List<Integer> offer : special) {
            int nxt = cur;
            boolean ok = true;
            for (int j = 0; j < n; ++j) {
                // 检查是否满足不超买约束（礼包各分量 <= 当前需求）
                if ((cur >> (j * bits) & 0xf) < offer.get(j)) {
                    ok = false;
                    break;
                }
                nxt -= offer.get(j) << (j * bits);
            }
            if (ok) {
                // 选择可用礼包并递归计算剩余需求的最低花费
                ans = Math.min(ans, offer.get(n) + dfs(nxt));
            }
        }
        f.put(cur, ans);
        return ans;
    }
}