// clang-format off
// ============================================================================
// 4101. 找到所有数组中消失的数字 III - 方法一：排序 + 二分查找
// 【题目描述】
// 给定一个整数数组 nums 和两个整数 lower 和 upper。
//
// 如果一个整数位于闭区间 [lower, upper] 内，且没有出现在 nums 中，则称该整数为 缺失整数。
//
// 返回一个二维整数数组，表示所有缺失整数按 连续区间 分组后的结果。每个区间表示为 [start, end]，包含两个端点，并按照 start 递增的顺序返回所有区间。
//
// 连续的缺失整数必须属于同一个区间。如果没有缺失整数，则返回一个空数组。
//
// 示例 1：
//
// 输入： nums = [3,9,7], lower = 1, upper = 12
//
// 输出： [[1,2],[4,6],[8,8],[10,12]]
//
// 解释：
//
// - 缺失整数为 [1, 2, 4, 5, 6, 8, 10, 11, 12]。
//
// - 将这些缺失整数分组成最少数量的连续区间，得到 [1, 2]、[4, 6]、[8, 8] 和 [10, 12]。
//
// - 因此，答案为 [[1, 2], [4, 6], [8, 8], [10, 12]]。
//
// 示例 2：
//
// 输入： nums = [1,1,1000000000], lower = 5, upper = 1000000000
//
// 输出： [[5,999999999]]
//
// 解释：
//
// - 整数 1 位于 [lower, upper] 范围之外，因此不会影响该区间内的缺失整数。
//
// - 在指定范围内，唯一出现在 nums 中的整数是 1000000000。
//
// - 从 5 到 999999999 的所有整数均缺失，且它们是连续的，因此构成一个区间 [5, 999999999]。
//
// 示例 3：
//
// 输入： nums = [2,3,5], lower = 2, upper = 3
//
// 输出： []
//
// 解释：
//
// - 整数 2 和 3 都出现在 nums 中，因此不存在缺失整数。
//
// - 所以，答案为 []。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - 1 <= lower <= upper <= 10^9
//
// 【算法思路】
// 将 nums 升序排序后，用二分查找定位所有落在 [lower, upper] 内的元素下标区间 [l, r)。
// 用 pre 记录当前待覆盖的最小整数（初始为 lower），遍历 [l, r) 中的元素 cur：若 pre < cur 则 [pre, cur - 1] 为缺失区间，随后更新 pre = cur + 1；遍历结束后若 pre <= upper 则补上末尾缺失区间 [pre, upper]。
// 【图示推演】
// 以 nums = [3, 9, 7], lower = 1, upper = 12 为例：
// 排序后 [3, 7, 9]，落在 [1, 12] 内的下标区间 [0, 3)，初始 pre = 1
// cur=3: pre<3 -> 加入 [1, 2], pre=4
// cur=7: pre<7 -> 加入 [4, 6], pre=8; cur=9: pre<9 -> 加入 [8, 8], pre=10
// 结束: pre=10<=12 -> 加入 [10, 12]
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，二分与遍历耗时 O(n)。
// 空间复杂度：O(log n)，为排序所需的栈空间（不计返回结果）。
// ============================================================================
// clang-format on

class Solution {
    public int[][] findDisappearedNumbers(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        // 二分定位落在 [lower, upper] 内的元素下标区间 [l, r)
        int l = lowerBound(nums, lower);
        int r = lowerBound(nums, upper + 1);
        List<int[]> ans = new ArrayList<>();
        int pre = lower;
        for (int i = l; i < r; i++) {
            int cur = nums[i];
            // 若 pre < cur，则 [pre, cur - 1] 整体缺失
            if (pre < cur) {
                ans.add(new int[] {pre, cur - 1});
            }
            pre = cur + 1;
        }
        // 补充末尾可能缺失的区间 [pre, upper]
        if (pre <= upper) {
            ans.add(new int[] {pre, upper});
        }
        return ans.toArray(new int[ans.size()][]);
    }

    private int lowerBound(int[] nums, int target) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }
}