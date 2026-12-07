// clang-format off
// ============================================================================
// 4063. 至多一次取反能被 K 整除的最长子数组 I - 方法一：枚举取反位置
// 【算法思路】
// n <= 1000，可以枚举不取反以及将每个位置 i 单独取反后的共 n + 1 种情形，分别求「子数组和能被 k 整除的最长长度」并取最大值。
// 在单次扫描中维护前缀和模 k 的非负余数 s，用哈希表（或数组）记录每个余数首次出现的下标（余数 0 初始在 -1），再次遇到相同余数时即得一段和能被 k 整除的子数组长度 i - d[s]。
// 【图示推演】
// 示例: nums = [4, 1, 2], k = 3
// 不取反 [4, 1, 2]: 前缀余数 [0, 1, 2, 1] -> 余数1在下标0与2重复 -> 长度 2
// 取反 i=2 -> [4, 1, -2]: 前缀余数 [0, 1, 2, 0] -> 余数0在-1与2重复 -> 长度 3
// 所有情形取最大 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O(n^2)（哈希表实现），空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int longestSubarray(int[] nums, int k) {
        int ans = f(nums, k);
        // 枚举每个位置 i 原地取反并求最长合法子数组，随后还原
        for (int i = 0; i < nums.length; ++i) {
            nums[i] = -nums[i];
            ans = Math.max(ans, f(nums, k));
            nums[i] = -nums[i];
        }
        return ans;
    }

    private int f(int[] nums, int k) {
        Map<Integer, Integer> d = new HashMap<>();
        d.put(0, -1);
        int s = 0, res = 0;
        for (int i = 0; i < nums.length; ++i) {
            // 计算前缀和模 k 的非负余数 s
            s = ((s + nums[i]) % k + k) % k;
            // 若余数 s 已记录首次出现位置，则更新最长长度
            if (d.containsKey(s)) {
                res = Math.max(res, i - d.get(s));
            } else {
                d.put(s, i);
            }
        }
        return res;
    }
}