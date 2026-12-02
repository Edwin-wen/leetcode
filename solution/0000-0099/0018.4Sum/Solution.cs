// ============================================================================
// 18. 四数之和 - 方法一：排序 + 双指针
//
// 【算法思路】
// 先对数组升序排序，使相等元素相邻以便去重，并为内层双指针提供单调性；若数组长度不足 4 则直接返回空列表。
// 使用两层循环分别枚举四元组的前两个元素 nums[i] 与 nums[j]（i < j），并在每一层跳过与前一个相同的元素避免重复组合。
// 固定前两个数后，用左右指针 k = j + 1 与 l = n - 1 在剩余有序区间中夹逼：计算四数之和 x（部分强类型语言需用 64 位整数防溢出），小于 target 右移 k，大于 target 左移 l，相等则记录四元组并对 k、l 进行相邻去重。
//
// 【图示推演】
// 示例：nums = [1, 0, -1, 0, -2, 2], target = 0 -> 排序后 [-2, -1, 0, 0, 1, 2]
// i=0(-2), j=1(-1): k=2(0), l=5(2) -> sum=-1 < 0 -> k=3(0) -> sum=-1 < 0 -> k=4(1) -> sum=0 收集 [-2,-1,1,2]
// i=0(-2), j=2(0):  k=3(0), l=5(2) -> sum=0 收集 [-2,0,0,2]
// i=1(-1), j=2(0):  k=3(0), l=4(1) -> sum=0 收集 [-1,0,0,1]
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，排序耗时 O(n log n)，两层枚举加双指针夹逼耗时 O(n^3)，n 为数组长度。
// - 空间复杂度：O(log n)，排序所需的额外栈空间（不计返回值）。
// ============================================================================

public class Solution {
    public IList<IList<int>> FourSum(int[] nums, int target) {
        int n = nums.Length;
        var ans = new List<IList<int>>();
        if (n < 4) {
            return ans;
        }
        // 升序排序为去重和双指针收缩提供前提
        Array.Sort(nums);
        for (int i = 0; i < n - 3; ++i) {
            // 跳过重复的首元素 nums[i]
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < n - 2; ++j) {
                // 跳过重复的次元素 nums[j]
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                int k = j + 1, l = n - 1;
                while (k < l) {
                    // 转为 long 求和避免 32 位整数溢出
                    long x = (long) nums[i] + nums[j] + nums[k] + nums[l];
                    if (x < target) {
                        ++k;
                    } else if (x > target) {
                        --l;
                    } else {
                        ans.Add(new List<int> {nums[i], nums[j], nums[k++], nums[l--]});
                        // 命中目标后跳过双指针两侧的重复值
                        while (k < l && nums[k] == nums[k - 1]) {
                            ++k;
                        }
                        while (k < l && nums[l] == nums[l + 1]) {
                            --l;
                        }
                    }
                }
            }
        }
        return ans;
    }
}
