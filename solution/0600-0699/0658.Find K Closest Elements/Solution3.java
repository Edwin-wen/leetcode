// clang-format off
// ============================================================================
// 658. 找到 K 个最接近的元素 - 方法三：二分查找窗口左边界
//
// 【题目描述】
// 给定一个 排序好 的数组 arr ，两个整数 k 和 x ，从数组中找到最靠近 x（两数之差最小）的 k 个数。返回的结果必须要是按升序排好的。
//
// 整数 a 比整数 b 更接近 x 需要满足：
//
// - |a - x| < |b - x| 或者
//
// - |a - x| == |b - x| 且 a < b
//
// 示例 1：
//
// 输入：arr = [1,2,3,4,5], k = 4, x = 3
// 输出：[1,2,3,4]
//
// 示例 2：
//
// 输入：arr = [1,1,2,3,4,5], k = 4, x = -1
// 输出：[1,1,2,3]
//
// 提示：
//
// - 1 <= k <= arr.length
//
// - 1 <= arr.length <= 10^4
//
// - arr 按 升序 排列
//
// - -10^4 <= arr[i], x <= 10^4
//
// 【算法思路】
// 同样基于结果是长度为 k 的连续子数组，设该窗口的左边界为 left，则 left 的合法取值范围是 [0, n - k]。
// 考察候选窗口 [mid, mid + k - 1] 与向右移动一格后的窗口 [mid + 1, mid + k]：两者的公共部分完全相同，优劣仅取决于移出的左端 arr[mid] 与新入的右端 arr[mid + k] 谁离 x 更近。
// 在有序数组中比较 x - arr[mid] 与 arr[mid + k] - x（注意不用绝对值即可同时处理 x 落在窗口内、左侧或右侧的所有情形）：若 x - arr[mid] <= arr[mid + k] - x，说明 arr[mid] 至少不比 arr[mid + k] 差，最优左边界不可能在 mid 右侧，故收缩 right = mid；否则令 left = mid + 1。最终返回 arr[left : left + k]。
//
// 【图示推演】
// 示例：arr = [1, 2, 3, 4, 5], k = 4, x = 3 (n = 5)
// 二分范围 left=0, right=5-4=1
// mid = (0 + 1) / 2 = 0: 比较 x-arr[0] = 3-1 = 2 与 arr[4]-x = 5-3 = 2
// 2 <= 2 成立 -> right = 0，循环结束，返回 arr[0..4] = [1, 2, 3, 4]
//
// 【复杂度分析】
// - 时间复杂度：O(log(n - k) + k)，二分查找左边界耗时 O(log(n - k))，构造长度 k 的结果耗时 O(k)。
// - 空间复杂度：O(1)，忽略返回值存储，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0;
        int right = arr.length - k;
        while (left < right) {
            int mid = (left + right) >> 1;
            // 二分搜索窗口左边界：比较候选左端 arr[mid] 与移出替补 arr[mid + k] 到 x 的距离
            if (x - arr[mid] <= arr[mid + k] - x) {
                right = mid;
            // 若 arr[mid] 更优或等距，收缩右边界 right = mid
            } else {
                left = mid + 1;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = left; i < left + k; ++i) {
            ans.add(arr[i]);
        // 复制从 left 开始的连续 k 个元素作为答案
        }
        return ans;
    }
}