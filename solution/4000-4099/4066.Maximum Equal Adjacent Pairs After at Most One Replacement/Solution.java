// clang-format off
// ============================================================================
// 4066. 至多一次替换后的最大相邻相等元素对数 - 方法一：哈希表
// 【算法思路】
// 原本已经相邻且相等的元素对在任意全局替换后依然相等，直接计入基础答案 ans。
// 一次将所有 x 替换为 y 的操作，恰好使所有原本为无序对 {x, y} 的相邻位置变为相等。遍历所有相邻不等对，规范化为 (min, max) 并编码为 64 位整数 key 统计频次，取最大频次 mx 加到 ans 上即可。
// 【图示推演】
// 示例: nums = [1, 2, 3, 2]
// 相邻对遍历: (1,2) -> 不等, cnt[{1,2}]=1
//            (2,3) -> 不等, cnt[{2,3}]=1
//            (3,2) -> 规范化为 {2,3}, cnt[{2,3}]=2 (mx=2)
// 基础相等对 ans=0, 最大新增 mx=2 -> 返回 0 + 2 = 2
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int maxEqualAdjacentPairs(int[] nums) {
        Map<Long, Integer> cnt = new HashMap<>();
        int ans = 0, mx = 0;

        for (int i = 0; i + 1 < nums.length; i++) {
            int x = nums[i], y = nums[i + 1];
            // 原本相邻相等的对不受替换影响，直接计入 ans
            if (x == y) {
                ans++;
            } else {
                if (x > y) {
                    int t = x;
                    x = y;
                    y = t;
                }
                // 将规范化后的无序对 (min, max) 编码为 long 键
                long key = ((long) x << 30) | y;
                int v = cnt.merge(key, 1, Integer::sum);
                // 更新单次替换能新增的最大相等相邻对数 mx
                mx = Math.max(mx, v);
            }
        }
        ans += mx;
        return ans;
    }
}