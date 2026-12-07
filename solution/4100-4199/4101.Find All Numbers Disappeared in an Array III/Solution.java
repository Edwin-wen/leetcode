// clang-format off
// ============================================================================
// 4101. 找到所有数组中消失的数字 III - 方法一：排序 + 二分查找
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