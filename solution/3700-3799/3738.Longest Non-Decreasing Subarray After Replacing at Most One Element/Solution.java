// clang-format off
// ============================================================================
// 3738. 替换至多一个元素后最长非递减子数组 - 方法一：前后缀分解 + 枚举
//
// 【算法思路】
// 预处理两个数组：left[i] 表示以 i 结尾的最长非递减子数组长度，right[i] 表示以 i 开头的最长非递减子数组长度。
// 枚举被替换的位置 i，记其左侧非递减长度为 a = left[i-1]，右侧非递减长度为 b = right[i+1]：
// 1. 若 i 处于边界，或 nums[i-1] <= nums[i+1]，可将 nums[i] 改为 [nums[i-1], nums[i+1]] 内的值，连接左右两段，长度为 a + b + 1；
// 2. 否则左右无法同时衔接，只能将 nums[i] 接到较长的一侧，长度为 max(a, b) + 1。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 1, 2] 为例：
// left  = [1, 2, 3, 1, 2]
// right = [3, 2, 1, 2, 1]
// 枚举 i = 3 (nums[3]=1)：nums[2]=3 > nums[4]=2 无法同时连接，
// 取 max(left[2]+1, right[4]+1) = max(4, 2) = 4 -> 最终返回 4。
//
// 【复杂度分析】
// 时间复杂度：O(n)，三次线性遍历分别计算 left、right 与枚举替换位置。
// 空间复杂度：O(n)，用于存储前后缀长度数组 left 和 right。
// ============================================================================
// clang-format on

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        int ans = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                // 正向计算以 i 结尾的最长非递减长度并更新不替换时的答案
                left[i] = left[i - 1] + 1;
                ans = Math.max(ans, left[i]);
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                // 反向计算以 i 开头的最长非递减长度
                right[i] = right[i + 1] + 1;
            }
        }

        for (int i = 0; i < n; i++) {
            int a = (i - 1 < 0) ? 0 : left[i - 1];
            int b = (i + 1 >= n) ? 0 : right[i + 1];
            // 判断替换 nums[i] 后能否连接左右两段并更新最大值
            if (i - 1 >= 0 && i + 1 < n && nums[i - 1] > nums[i + 1]) {
                ans = Math.max(ans, Math.max(a + 1, b + 1));
            } else {
                ans = Math.max(ans, a + b + 1);
            }
        }

        return ans;
    }
}
