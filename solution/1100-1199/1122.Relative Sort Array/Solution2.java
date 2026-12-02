// clang-format off
// ============================================================================
// 1122. 数组的相对排序 - 方法二：计数排序
// 【算法思路】
// 由于元素值域较小（0 <= arr1[i] <= 1000），先用计数数组 cnt 统计 arr1 中每个值的出现次数，并记录最小值 mi 与最大值 mx。
// 先按 arr2 的顺序将对应元素按出现次数填入答案数组并清零计数；再从 mi 到 mx 升序遍历剩余计数非零的元素，依次填入答案末尾。
// 【图示推演】
// 示例：arr1 = [2,3,1,3,2,7], arr2 = [2,1,3]
// 计数 cnt: 1->1, 2->2, 3->2, 7->1
// 按 arr2 输出: 2,2 -> 1 -> 3,3（对应计数清零）
// 扫描剩余 [mi..mx]: 7->1 输出 7
// 最终结果: [2, 2, 1, 3, 3, 7]
// 【复杂度分析】
// 时间复杂度：O(n + m + U)，其中 U <= 1001 为值域范围。
// 空间复杂度：O(U)，用于计数数组 cnt。
// ============================================================================
// clang-format on

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] cnt = new int[1001];
        int mi = 1001, mx = 0;
        for (int x : arr1) {
            // 统计 arr1 频次并记录值域上下界
            ++cnt[x];
            mi = Math.min(mi, x);
            mx = Math.max(mx, x);
        }
        int m = arr1.length;
        int[] ans = new int[m];
        int i = 0;
        for (int x : arr2) {
            // 优先按 arr2 的相对顺序写入答案
            while (cnt[x] > 0) {
                --cnt[x];
                ans[i++] = x;
            }
        }
        // 将剩余元素按值升序写入答案末尾
        for (int x = mi; x <= mx; ++x) {
            while (cnt[x] > 0) {
                --cnt[x];
                ans[i++] = x;
            }
        }
        return ans;
    }
}
