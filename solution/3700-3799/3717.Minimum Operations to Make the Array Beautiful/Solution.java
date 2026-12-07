// clang-format off
// ============================================================================
// 3717. 使数组变美的最小操作次数 - 方法一：动态规划 + 枚举
//
// 【题目描述】
// 给定一个整数数组 nums。
//
// 如果对于每个索引 i > 0，nums[i] 的值能被 nums[i - 1] 整除，则该数组称为 美丽 数组。
//
// 在一次操作中，你可以给任何元素 nums[i] （其中 i > 0）增加 1。
//
// 返回使数组变美的 最小操作数。
//
// 示例 1：
//
// 输入：nums = [3,7,9]
//
// 输出：2
//
// 解释：
//
// 在 nums[1] 上进行两次操作使数组变美：[3,9,9]
//
// 示例 2：
//
// 输入：nums = [1,1,1]
//
// 输出：0
//
// 解释：
//
// 给定数组已经是美丽的。
//
// 示例 3：
//
// 输入：nums = [4]
//
// 输出：0
//
// 解释：
//
// 这个数组只有一个元素，所以它已经是美丽的。
//
// 提示：
//
// - 1 <= nums.length <= 100
//
// - 1 <= nums[i] <= 50
//
// 【算法思路】
// 1. 每个元素只能增加且必须能被前一个元素整除；由于 nums[i] <= 50，任意元素最终取值都不会超过 100（若前一项 <= 50，大于等于 x 的最小倍数至多不超过 99；若超过 50 则只需取其本身即可）。
// 2. 定义滚动哈希表 f[pre] 表示处理到当前位置、且前一个元素最终变为 pre 时的最小操作次数，初始 f[nums[0]] = 0。
// 3. 遍历后续元素 x = nums[i]，对 f 中每个状态 (pre, s)，从 >= x 的最小 pre 倍数 cur = ceil(x / pre) * pre 开始，每次加 pre 枚举到 100，用 s + (cur - x) 更新新状态 g[cur]；最后返回 f 中的最小值。
//
// 【图示推演】
// 示例: nums = [3, 7, 9]
//   初始: f = {3: 0}
//   i=1 (x=7): pre=3 -> 倍数 cur=9(代价2), 12(代价5), ... -> g={9:2, 12:5, ...}
//   i=2 (x=9): pre=9 -> cur=9(代价 2+0=2); pre=12 -> cur=12(代价 5+3=8)
//   最小值 = 2 (最终数组 [3, 9, 9])
//
// 【复杂度分析】
// 时间复杂度：O(n * M log M)，其中 M = 100 为值域上界，调和级数求和每步枚举约 M log M 次。
// 空间复杂度：O(M)，滚动哈希表最多存储 M 个状态。
// ============================================================================
// clang-format on

class Solution {
    public int minOperations(int[] nums) {
        // f 记录前一个元素最终取值到最小操作次数的映射
        Map<Integer, Integer> f = new HashMap<>();
        f.put(nums[0], 0);

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            Map<Integer, Integer> g = new HashMap<>();

            for (var entry : f.entrySet()) {
                int pre = entry.getKey();
                int s = entry.getValue();

                // 计算大于等于 x 的最小 pre 倍数
                int cur = (x + pre - 1) / pre * pre;
                // 枚举不超过上界 100 的所有 pre 的倍数并更新最小代价
                while (cur <= 100) {
                    int val = s + (cur - x);
                    if (!g.containsKey(cur) || g.get(cur) > val) {
                        g.put(cur, val);
                    }
                    cur += pre;
                }
            }
            f = g;
        }

        int ans = Integer.MAX_VALUE;
        for (int v : f.values()) {
            ans = Math.min(ans, v);
        }
        return ans;
    }
}
