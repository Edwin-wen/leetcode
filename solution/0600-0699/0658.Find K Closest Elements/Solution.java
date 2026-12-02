// clang-format off
// ============================================================================
// 658. 找到 K 个最接近的元素 - 方法一：自定义排序
//
// 【算法思路】
// 根据题目对「更接近 x」的偏序定义：优先比较与 x 的绝对差值 |a - x|，差值更小者更接近；若绝对差值相等，则数值更小者（a < b）更接近。
// 因此可直接按该比较规则对原数组 arr 排序，截取前 k 个元素作为最接近 x 的候选集合；由于题目要求最终结果按数值升序返回，再对这 k 个元素做一次常规升序排序即可。
//
// 【图示推演】
// 示例：arr = [1, 2, 3, 4, 5], k = 4, x = 3
// 按 |v - 3| 及数值大小排序：[3, 2, 4, 1, 5]（差值分别为 0, 1, 1, 2, 2）
// 截取前 k=4 个元素：[3, 2, 4, 1]
// 再按值升序排序得到：[1, 2, 3, 4]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序整个数组耗时 O(n log n)，再排前 k 个耗时 O(k log k)。
// - 空间复杂度：O(log n + k)（或 O(n) 视语言排序与拷贝实现而定），用于排序栈空间和截取子序列。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> ans = Arrays.stream(arr)
                                .boxed()
                                // 按 |a - x| 升序排序，距离相同时按原值升序
                                .sorted((a, b) -> {
                                    int v = Math.abs(a - x) - Math.abs(b - x);
                                    return v == 0 ? a - b : v;
                                })
                                .collect(Collectors.toList());
        // 取最接近的 k 个元素并重新按值升序排列
        ans = ans.subList(0, k);
        Collections.sort(ans);
        return ans;
    }
}