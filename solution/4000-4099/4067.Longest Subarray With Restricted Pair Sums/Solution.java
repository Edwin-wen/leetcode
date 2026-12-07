// clang-format off
// ============================================================================
// 4067. 数对和受限的最长子数组 - 方法一：双指针
// 【算法思路】
// 若某子数组已存在三元组满足 a + b = c，则包含它的更长区间必然不合法，具有单调性，可用滑动窗口双指针维护最长合法区间。
// 用 cntS[s] 与 cntD[d] 分别维护当前窗口内所有数对的和与绝对差的出现次数。右端点新元素 x 破坏合法性当且仅当 cntS[x] > 0（x 作为和）或 cntD[x] > 0（x 作为加数），此时不断右移左端点 l 并撤销 nums[l] 参与的所有数对，再加入 x 参与的所有数对。
// 【图示推演】
// 示例: nums = [2, 3, 5, 3, 2, 1]
// r=0(2): 窗口[2], len=1 | r=1(3): 窗口[2,3], cntS[5]=1, cntD[1]=1, len=2
// r=2(5): cntS[5]>0 冲突! 移除 l=0(2) -> cntS[5]=0, cntD[1]=0 -> 加入5, 窗口[3,5], len=2
// r=3(3): 无冲突, 窗口[3,5,3], cntS[8]=2, cntS[6]=1, cntD[2]=2, cntD[0]=1 -> len=3
// r=4(2): cntD[2]>0 冲突, 收缩左端... 最终最大长度为 3
// 【复杂度分析】
// 时间复杂度：O(n^2)，空间复杂度：O(m)，其中 n 为数组长度，m = max(nums)。
// ============================================================================
// clang-format on

class Solution {
    public int maxSubarray(int[] nums) {
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, x);
        }

        // cntS 与 cntD 分别统计窗口内所有数对之和与绝对差的频次
        int[] cntS = new int[(mx << 1) | 1];
        int[] cntD = new int[mx + 1];
        int ans = 0;
        int l = 0;

        for (int r = 0; r < nums.length; r++) {
            int x = nums[r];
            // 新元素 x 与窗口内某两数构成 a+b=c 时循环右移左端点
            while (cntS[x] > 0 || cntD[x] > 0) {
                int y = nums[l++];
                for (int i = l; i < r; i++) {
                    int z = nums[i];
                    // 撤回左端元素 y 与窗口内其余元素组成的数对和与差
                    cntS[y + z]--;
                    cntD[Math.abs(y - z)]--;
                }
            }

            for (int i = l; i < r; i++) {
                int y = nums[i];
                // 加入新元素 x 与窗口内其余元素组成的数对和与差
                cntS[x + y]++;
                cntD[Math.abs(x - y)]++;
            }

            ans = Math.max(ans, r - l + 1);
        }
        return ans;
    }
}