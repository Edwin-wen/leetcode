// clang-format off
// ============================================================================
// 698. 划分为k个相等的子集 - 方法三：状态压缩动态规划
//
// 【算法思路】
// 将方法二的记忆化搜索改写为自底向上的状态压缩 DP，省去递归栈开销。
// 先判断总和是否能被 k 整除并求出每份目标和 s，再将 nums 升序排序。
// 定义 f[i] 表示选取状态掩码为 i 时能否合法填完前面若干个桶且最后一个桶尚未超限；cur[i] 记录状态 i 下最后一个正在填充的桶的当前和。初始化 f[0] = true, cur[0] = 0。
// 从小到大枚举状态 i：若 f[i] 为 true，则尝试将未选元素 nums[j] 加入当前桶；若 cur[i] + nums[j] > s 因升序可直接 break；否则转移到 i | (1 << j)，并更新 cur[i | (1 << j)] = (cur[i] + nums[j]) % s。最终返回 f[(1 << n) - 1]。
//
// 【图示推演】
// 示例：nums = [1, 2, 3], k = 2, s = 3
// 初始：f[000]=true, cur[000]=0
// i=000: +1 -> f[001]=true, cur[001]=1; +2 -> f[010]=true, cur[010]=2; +3 -> f[100]=true, cur[100]=0
// i=001(cur=1): +2 -> (1+2)%3=0 -> f[011]=true, cur[011]=0
// i=011(cur=0): +3 -> (0+3)%3=0 -> f[111]=true, cur[111]=0 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^n)，枚举 2^n 个掩码，每个状态至多检查 n 个元素。
// - 空间复杂度：O(2^n)，布尔数组 f 与当前桶和数组 cur 均占 2^n 空间。
// ============================================================================
// clang-format on

class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int s = 0;
        for (int x : nums) {
            s += x;
        }
        if (s % k != 0) {
            return false;
        }
        s /= k;
        Arrays.sort(nums);
        int n = nums.length;
        boolean[] f = new boolean[1 << n];
        // 初始状态：不选任何元素时合法
        f[0] = true;
        int[] cur = new int[1 << n];
        for (int i = 0; i < 1 << n; ++i) {
            if (!f[i]) {
                continue;
            }
            for (int j = 0; j < n; ++j) {
                // 数组已升序，当前元素超限即可终止本轮内循环
                if (cur[i] + nums[j] > s) {
                    break;
                }
                // 将未选元素 nums[j] 放入当前桶并转移到新掩码状态
                if ((i >> j & 1) == 0) {
                    cur[i | 1 << j] = (cur[i] + nums[j]) % s;
                    f[i | 1 << j] = true;
                }
            }
        }
        // 返回全集掩码对应的合法性标志
        return f[(1 << n) - 1];
    }
}