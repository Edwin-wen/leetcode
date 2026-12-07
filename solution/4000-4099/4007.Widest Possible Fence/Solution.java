// clang-format off
// ============================================================================
// 4007. 栅栏的最宽宽度 - 方法一：计数 + 枚举
// 【算法思路】
// 先用哈希表 cnt 统计每种高度木板的数量。对于固定目标高度 h，能凑出的木板来自三类互不重叠的来源：原高度 h 的木板 cnt[h] 块、两块高度 h/2 的木板组合 floor(cnt[h/2]/2) 块、以及满足 x+y=h (x<y) 的配对 min(cnt[x], cnt[y]) 块。
// 枚举每种高度 x 及其与更大高度 y 的配对，将贡献累加到目标高度表 t 中，最终取 t 中的最大值即可。
// 【图示推演】
// planks = [1,3,2,5,7,5,4,2,1] -> cnt = {1:2, 2:2, 3:1, 4:1, 5:2, 7:1}
// 高度 5 的来源累加:
//   直接使用 5: +cnt[5] = 2
//   配对 (1, 4): +min(cnt[1], cnt[4]) = min(2, 1) = 1
//   配对 (2, 3): +min(cnt[2], cnt[3]) = min(2, 1) = 1
// 总计 t[5] = 4，为所有高度中的最大值
// 【复杂度分析】
// 时间复杂度 O(n + m^2)，空间复杂度 O(m)，n 为木板数，m 为不同高度数。
// ============================================================================
// clang-format on

class Solution {
    public int maximumWidth(int[] planks) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : planks) {
            cnt.merge(x, 1, Integer::sum);
        }

        Map<Integer, Integer> t = new HashMap<>();
        int ans = 0;

        for (var e1 : cnt.entrySet()) {
            int x = e1.getKey();
            int v1 = e1.getValue();

            // 直接使用高度为 x 的木板
            t.merge(x, v1, Integer::sum);
            ans = Math.max(ans, t.get(x));

            // 两块同高度 x 的木板两两组合为高度 2x
            t.merge(x * 2, v1 / 2, Integer::sum);
            ans = Math.max(ans, t.get(x * 2));

            for (var e2 : cnt.entrySet()) {
                int y = e2.getKey();
                int v2 = e2.getValue();
                if (y > x) {
                    int key = x + y;
                    // 高度 x 与 y (y>x) 组合，避免重复计数
                    t.merge(key, Math.min(v1, v2), Integer::sum);
                    ans = Math.max(ans, t.get(key));
                }
            }
        }

        return ans;
    }
}