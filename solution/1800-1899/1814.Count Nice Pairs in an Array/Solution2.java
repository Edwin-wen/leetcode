// clang-format off
// ============================================================================
// 1814. 统计一个数组中好对子的数目 - 方法二：式子变换 + 一次遍历计数
//
// 【算法思路】
// 由移项结论 nums[i] - rev(nums[i]) == nums[j] - rev(nums[j])，
// 在从左到右单次遍历数组时，计算当前差值 y = x - rev(x)：
// 先将哈希表中已出现的 cnt[y] 累加到答案（即当前元素与左侧所有同差值元素配对），再将 cnt[y] 加 1。
//
// 【图示推演】
// 示例: nums = [42, 11, 1, 97]
//   x=42 (y=18): ans += 0, cnt[18]=1
//   x=11 (y=0):  ans += 0, cnt[0]=1
//   x=1  (y=0):  ans += 1, cnt[0]=2
//   x=97 (y=18): ans += 1, cnt[18]=2
// 最终返回 ans = 2。
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，一次遍历完成反转与计数。
// 空间复杂度：O(n)，哈希表存储各差值的频次。
// ============================================================================
// clang-format on

class Solution {
    public int countNicePairs(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        final int mod = (int) 1e9 + 7;
        int ans = 0;
        for (int x : nums) {
            int y = x - rev(x);
            // 累加左侧同差值元素的出现次数并取模
            ans = (ans + cnt.getOrDefault(y, 0)) % mod;
            // 更新当前差值的频次
            cnt.merge(y, 1, Integer::sum);
        }
        return ans;
    }

    private int rev(int x) {
        int y = 0;
        // 逐位反转非负整数 x
        for (; x > 0; x /= 10) {
            y = y * 10 + x % 10;
        }
        return y;
    }
}