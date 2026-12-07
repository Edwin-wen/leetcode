// clang-format off
// ============================================================================
// 4107. 统计有效后缀排序的数量 I - 方法一：哈希表
//
// 【算法思路】
// 对后缀 nums[i..n-1] 非递增排序不会改变整个数组的多重集，且保持前缀 nums[0..i-1] 不变。先用哈希表 diff 校验两数组元素频次是否完全一致，若不一致直接返回 0。
// 合法起点 i 需同时满足两个边界：1) i <= maxI（首个 nums[k] != target[k] 的下标，全等时为 n-1），否则该差异留在未排序前缀中；2) i >= minI（target 最靠右严格上升 target[k-1] < target[k] 处的 k，无上升时为 0），否则 target[i..n-1] 非非递增。
// 由于多重集相同且前缀逐位相等，后缀多重集必然相同，此时非递增的 target[i..n-1] 必等于排序后的 nums[i..n-1]，故合法下标为 [minI, maxI]，数量为 max(maxI - minI + 1, 0)。
//
// 【图示推演】
// 以 nums = [1, 5, 6, 4, 6], target = [1, 5, 6, 6, 4] 为例：
//   1. 频次校验：两数组均含 {1:1, 4:1, 5:1, 6:2}，通过
//   2. 从左找首个不同位置：下标 3 处 4 != 6 -> maxI = 3
//   3. 从右找最右上升位置：target[1]=5 < target[2]=6 -> minI = 2
//   4. 合法区间为 [2, 3]，共有 3 - 2 + 1 = 2 个有效起点 (i=2, 3)
//
// 【复杂度分析】
// 时间复杂度：O(n)，哈希表统计与两次线性扫描均为 O(n)。
// 空间复杂度：O(n)，哈希表最多存储 n 个不同元素。
// ============================================================================
// clang-format on

class Solution {
    public int countSuffix(int[] nums, int[] target) {
        // 统计 nums 与 target 的元素频次差，校验多重集是否一致
        Map<Integer, Integer> diff = new HashMap<>();
        for (int x : nums) {
            diff.merge(x, 1, Integer::sum);
        }
        for (int x : target) {
            diff.merge(x, -1, Integer::sum);
            if (diff.get(x) < 0) {
                return 0;
            }
        }

        int n = nums.length;
        // 寻找从左到右第一处不同位置作为合法起点的上界 maxI
        int maxI = n - 1;
        for (int i = 0; i < n; i++) {
            if (nums[i] != target[i]) {
                maxI = i;
                break;
            }
        }

        // 从右向左寻找 target 最靠右的严格上升点作为合法起点的下界 minI
        int minI = 0;
        for (int i = n - 1; i > 0; i--) {
            if (target[i - 1] < target[i]) {
                minI = i;
                break;
            }
        }

        // 区间 [minI, maxI] 内的每个下标均合法，计算其长度
        return Math.max(maxI - minI + 1, 0);
    }
}