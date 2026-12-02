// clang-format off
// ============================================================================
// 638. 大礼包 - 方法一：状态压缩 + 记忆化搜索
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