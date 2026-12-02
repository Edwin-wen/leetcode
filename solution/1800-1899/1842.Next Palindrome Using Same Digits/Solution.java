// clang-format off
// ============================================================================
// 1842. 下个由相同数字构成的回文串 - 方法一：前半段求下一个排列 + 镜像对称
//
// 【算法思路】
// 1. 回文串由前一半（长度为 n/2）唯一决定；若长度 n 为奇数，正中间字符无法变动。
// 2. 对前一半子串执行「下一个字典序排列（Next Permutation）」：从右向左找首个递增对 nums[i] < nums[i+1]，再从右向左找首个大于 nums[i] 的 nums[j] 交换，并将 [i+1, n/2-1] 反转。
// 3. 若前一半已为最大排列（无下一个排列），返回空串；否则将更新后的前一半镜像复制到后一半即可。
//
// 【图示推演】
// 以 num = 「45544554」 为例（n = 8，前半段为 「4554」）：
//   前半段 「4554」 求下一个排列：
//     i=0('4') < '5'，从右找首个 > '4' 的位置 j=2('5')
//     交换得 「5544」，反转 [1..3] 得 「5445」
//   镜像到后半段：「5445」 + 「5445」 = 「54455445」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，求下一个排列与镜像赋值各需线性遍历一次。
// - 空间复杂度：O(n)，字符数组或子串占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public String nextPalindrome(String num) {
        char[] nums = num.toCharArray();
        // 求前一半的下一个排列，若不存在则返回空串
        if (!nextPermutation(nums)) {
            return "";
        }
        int n = nums.length;
        for (int i = 0; i < n / 2; ++i) {
            // 将前一半对称镜像到后一半
            nums[n - 1 - i] = nums[i];
        }
        return String.valueOf(nums);
    }

    private boolean nextPermutation(char[] nums) {
        int n = nums.length / 2;
        int i = n - 2;
        // 在前半段中从右向左找首个递增位置 i
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            --i;
        }
        if (i < 0) {
            return false;
        }
        int j = n - 1;
        while (j >= 0 && nums[i] >= nums[j]) {
            --j;
        }
        // 交换 i 与右侧首个更大元素 j，随后反转 [i+1, n-1]
        swap(nums, i++, j);
        for (j = n - 1; i < j; ++i, --j) {
            swap(nums, i, j);
        }
        return true;
    }

    private void swap(char[] nums, int i, int j) {
        char t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }
}