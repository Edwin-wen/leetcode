// clang-format off
// ============================================================================
// 1966. 未排序数组中的可被二分查找的数 - 方法一：前缀最大值 + 后缀最小值
//
// 【题目描述】
// 有一个 类似 二分查找 的方法。 这个方法有两个入参: sequence 是一个整数数组， target 是一个整数。 这个方法可以判断 target 是否存在 sequence中。
//
// 该方法的伪代码如下：
//
// func(sequence, target)
// while sequence is not empty
// randomly choose an element from sequence as the pivot
// if pivot = target, return true
// else if pivot < target, remove pivot and all elements to its left from the sequence
// else, remove pivot and all elements to its right from the sequence
// end while
// return false
//
// 当 sequence 是排好序时, 这个方法对 所有 值都可正常判断。如果 sequence 不是排好序的, 该方法并不是对所有值都可正常判断, 但对一些 值仍可正常判断。
//
// 给定一个仅包含不同数字的数组 nums表示 sequence， nums是否排序未知，对于 所有可能的选择, 返回通过这个方法保证能找到的值的数量。
//
// 示例 1:
//
// 输入: nums = [7]
// 输出: 1
// 解释:
// 7 保证能被找到.
// 因为数组中只有一个数字, 7 一定会被选中. 因为选中的值等于target, 这个方法会返回 true.
//
// 示例 2:
//
// 输入: nums = [-1,5,2]
// 输出: 1
// 解释:
// 只有 -1 保证能被找到.
// 如果 -1 被选中, 这个方法就会返回 true.
// 如果 5 被选中, 5 和 2 会被移除。 在下一次循环时, 这个序列只有一个元素： -1 ，这个方法就会返回 true.
// 如果 2 被选中, 2 将会被移除。 在下次循环时, 这个序列里将会有 -1 和 5. 无论哪个数字被选中, 这个方法都会找到 -1 且返回 true.
//
// 5 不能保证被找到。
// 如果 2 被选中, -1, 5 和 2 将会被移除。 这个序列将会被清空且这个方法会返回 false。
//
// 2 不能保证被找到.
// 如果 5 被选中, 5 和 2 将会被移除。在下次循环时, 这个序列只会有一个元素： -1 且这个方法会返回 false。
//
// 因为只有-1 是保证能被找到的, 你应该返回 1.
//
// 提示:
//
// - 1 <= nums.length <= 10^5
//
// - -10^5 <= nums[i] <= 10^5
//
// - nums 中所有值都 不同.
//
// 提升: 如果 nums 存在 重复的值, 你会如何修改你的算法吗?
//
// 【算法思路】
// 1. 随机选枢轴 pivot 的二分查找保证能找到 nums[i]，当且仅当无论选到哪个 pivot，nums[i] 都不会被错误丢弃。
// 2. 若左侧存在大于 nums[i] 的元素，选它为 pivot 时会丢弃右侧（含 nums[i]）；同理右侧不能存在小于 nums[i] 的元素。
// 3. 因此 nums[i] 合法的充要条件是：它严格大于左侧所有元素（前缀最大值 mx），且严格小于右侧所有元素（后缀最小值 mi）。
// 4. 正反两遍线性扫描标记 ok[i]，最后统计仍为 1 的元素个数。
//
// 【图示推演】
// 示例：nums = [-1, 5, 2]
//   从左到右维护前缀最大 mx：
//     i=0 (-1 > -inf): ok[0]=1, mx=-1
//     i=1 ( 5 > -1  ): ok[1]=1, mx=5
//     i=2 ( 2 < 5   ): ok[2]=0, mx=5
//   从右到左维护后缀最小 mi：
//     i=2 ( 2 < +inf): ok[2]=0, mi=2
//     i=1 ( 5 > 2   ): ok[1]=0, mi=2
//     i=0 (-1 < 2   ): ok[0]=1, mi=-1  => 总计 1 个
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，正反各遍历一次。
// 空间复杂度：O(n)，用于存储标记数组 ok。
// ============================================================================
// clang-format on

class Solution {
    public int binarySearchableNumbers(int[] nums) {
        int n = nums.length;
        int[] ok = new int[n];
        Arrays.fill(ok, 1);
        int mx = -1000000, mi = 1000000;
        for (int i = 0; i < n; ++i) {
            // 若当前值小于前缀最大值，标记为不可被二分查找到
            if (nums[i] < mx) {
                ok[i] = 0;
            }
            mx = Math.max(mx, nums[i]);
        }
        int ans = 0;
        for (int i = n - 1; i >= 0; --i) {
            // 若当前值大于后缀最小值，标记为不可被二分查找到
            if (nums[i] > mi) {
                ok[i] = 0;
            }
            mi = Math.min(mi, nums[i]);
            // 累加合法元素个数
            ans += ok[i];
        }
        return ans;
    }
}