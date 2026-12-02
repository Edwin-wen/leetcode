// clang-format off
// ============================================================================
// 334. 递增的三元子序列 - 方法一：贪心双阈值
//
// 【算法思路】
// 遍历数组时维护两个阈值：mi 记录目前已遍历过的最小元素（潜在三元组第一项），mid 记录存在更小前驱的第二小元素（潜在三元组第二项），初始均为正无穷。
// 扫描当前元素 num：若 num > mid，说明已找到递增三元组返回 true；否则若 num <= mi，更新 mi = num；若 mi < num <= mid，则收紧 mid = num。
// 即便后续出现了更小的元素更新了 mi，也不影响 mid 之前原本就存在合法前驱这一事实——因为只要后面再出现大于 mid 的数，就能与旧 mi 和 mid 构成递增三元组，而更新 mi 还能为未来创造更宽松的递增机会。
//
// 【图示推演】
// 以 nums = [2, 1, 5, 0, 4, 6] 为例：
//   num=2: mi=2, mid=inf
//   num=1: mi=1, mid=inf
//   num=5: mi=1, mid=5   (形成候选递增对 1 < 5)
//   num=0: mi=0, mid=5   (mi 变小但原候选对 1 < 5 仍有效)
//   num=4: mi=0, mid=4   (以 0 接 4 收紧第二阈值)
//   num=6: 6 > mid(4) -> 立即返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次线性扫描数组。
// 空间复杂度：O(1)，仅使用两个状态变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean increasingTriplet(int[] nums) {
        int min = Integer.MAX_VALUE, mid = Integer.MAX_VALUE;
        for (int num : nums) {
            // 大于第二阈值 mid 即命中递增三元子序列
            if (num > mid) {
                return true;
            }
            // 尝试更新第一阈值 min
            if (num <= min) {
                min = num;
            } else {
                // 介于 min 与 mid 之间时更新第二阈值 mid
                mid = num;
            }
        }
        return false;
    }
}
