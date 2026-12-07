// ============================================================================
// 3660. 跳跃游戏 IX - 方法一：动态规划
// 【算法思路】
// 向左只能跳到更大的数，因此从位置 i 向左最多能抬升到前缀最大值 preMax[i]；向右只能跳到更小的数，因此能否跨越 i 到达右侧取决于 preMax[i] 是否严格大于右侧后缀最小值 sufMin。
// 先预处理前缀最大值数组 preMax，再从右到左扫描维护 sufMin：若 preMax[i] > sufMin，说明 i 可先跳到 preMax[i] 再跳到右侧 sufMin 从而与 i + 1 连通，故 ans[i] = ans[i + 1]；否则无法跨越，ans[i] = preMax[i]。
// 【图示推演】
// 示例 nums = [2, 3, 1]：
//   preMax = [2, 3, 3]
//   倒序扫描：i=2: preMax[2]=3 <= inf -> ans[2]=3, sufMin=1
//            i=1: preMax[1]=3 > 1 -> ans[1]=ans[2]=3, sufMin=1
//            i=0: preMax[0]=2 > 1 -> ans[0]=ans[1]=3 -> 返回 [3, 3, 3]
// 【复杂度分析】
// 时间复杂度：O(n)，正反各扫描一次；空间复杂度：O(n)，用于存储前缀最大值数组。
// ============================================================================

impl Solution {
    pub fn max_value(nums: Vec<i32>) -> Vec<i32> {
        let n = nums.len();
        let mut ans = vec![0; n];
        let mut pre_max = vec![nums[0]; n];

        for i in 1..n {
            // 预处理前缀最大值 pre_max[i]
            pre_max[i] = pre_max[i - 1].max(nums[i]);
        }

        let mut suf_min = i32::MAX;

        for i in (0..n).rev() {
            // 若无法跨越到右侧则停在 pre_max[i]，否则继承 ans[i+1]
            ans[i] = if i == n - 1 || pre_max[i] <= suf_min {
                pre_max[i]
            } else {
                ans[i + 1]
            };
            // 更新后缀最小值 suf_min 供左侧位置判断
            suf_min = suf_min.min(nums[i]);
        }

        ans
    }
}
