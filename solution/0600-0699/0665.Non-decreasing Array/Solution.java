// clang-format off
// ============================================================================
// 665. 非递减数列 - 方法一：贪心调整 + 两次有序性检验
//
// 【算法思路】
// 数组若能通过至多修改 1 个元素变成非递减数列，则从左到右扫描时，最多只能通过修改消除第一处破坏非递减性的相邻逆序对 (a = nums[i], b = nums[i + 1]，其中 a > b)。
// 遇到第一处 a > b 时，为了让局部恢复非递减且仅改动一个数，只有两种候选修复方式：
// 1) 将较大的左值缩小：令 nums[i] = b（当 i == 0 或 nums[i - 1] <= b 时最佳，不抬高后继门槛）；
// 2) 将较小的右值放大：令 nums[i + 1] = a（当左值无法再缩小时必须选择放大右值）。
// 依次尝试这两种修改并调用 is_sorted 检查整个数组是否变为非递减：只要有一种方案成立即返回 true，否则返回 false；若全程未发现下降点，说明数组本身已有序，直接返回 true。
//
// 【图示推演】
// 示例 1：nums = [4, 2, 3]
// i=0 发现 4 > 2：尝试把 nums[0] 改为 2 -> [2, 2, 3]，整段有序 -> 返回 true
// 示例 2：nums = [3, 4, 2, 3]
// i=1 发现 4 > 2：改 nums[1]=2 得 [3,2,2,3]（无序）；改 nums[2]=4 得 [3,4,4,3]（无序）-> 返回 false
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组长度，定位第一处逆序与检验有序性最多各遍历数组常数次。
// - 空间复杂度：O(1)，原地试改数组，仅使用常数个辅助变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean checkPossibility(int[] nums) {
        for (int i = 0; i < nums.length - 1; ++i) {
            int a = nums[i], b = nums[i + 1];
            // 定位第一对不满足非递减的相邻元素 a > b
            if (a > b) {
                // 先尝试把 nums[i] 改小为 b，检验整个数组是否有序
                nums[i] = b;
                if (isSorted(nums)) {
                    return true;
                }
                // 若仍无序则还原并尝试把 nums[i + 1] 改大为 a，再次检验
                nums[i] = a;
                nums[i + 1] = a;
                return isSorted(nums);
            }
        }
        return true;
    }

    private boolean isSorted(int[] nums) {
        for (int i = 0; i < nums.length - 1; ++i) {
            if (nums[i] > nums[i + 1]) {
                return false;
            }
        }
        return true;
    }
}