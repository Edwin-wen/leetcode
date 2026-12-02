// clang-format off
// ============================================================================
// 1122. 数组的相对排序 - 方法一：自定义排序
// 【算法思路】
// 先用哈希表 pos 记录 arr2 中每个元素对应的下标位置，作为相对顺序优先级。
// 将 arr1 中的元素映射为排序键：若在 arr2 中则按 pos[x] 排在前面，否则统一赋予大于 arr2 长度的优先级并按元素值 x 升序排在末尾，排序后还原数组即可。
// 【图示推演】
// 示例：arr1 = [2,3,1,3,2,7], arr2 = [2,1,3]
// pos = {2:0, 1:1, 3:2}
// 映射 (优先级, 值): (0,2), (2,3), (1,1), (2,3), (0,2), (3,7)
// 排序后:            (0,2), (0,2), (1,1), (2,3), (2,3), (3,7)
// 提取元素值 ->      [2, 2, 1, 3, 3, 7]
// 【复杂度分析】
// 时间复杂度：O(n log n + m)，其中 n、m 分别为 arr1 和 arr2 的长度。
// 空间复杂度：O(n + m)，用于存储哈希表与排序辅助数组。
// ============================================================================
// clang-format on

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        Map<Integer, Integer> pos = new HashMap<>(arr2.length);
        for (int i = 0; i < arr2.length; ++i) {
            // 建立 arr2 元素到下标的哈希映射
            pos.put(arr2[i], i);
        }
        int[][] arr = new int[arr1.length][0];
        for (int i = 0; i < arr.length; ++i) {
            // 未在 arr2 出现的元素用 arr2.length + val 保证排在后面且升序
            arr[i] = new int[] {arr1[i], pos.getOrDefault(arr1[i], arr2.length + arr1[i])};
        }
        // 按计算出的排序键升序排列
        Arrays.sort(arr, (a, b) -> a[1] - b[1]);
        for (int i = 0; i < arr.length; ++i) {
            arr1[i] = arr[i][0];
        }
        return arr1;
    }
}