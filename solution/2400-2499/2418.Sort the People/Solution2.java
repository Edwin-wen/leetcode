// clang-format off
// ============================================================================
// 2418. 按身高排序 - 方法二：二元组绑定排序
// 【算法思路】
// 将每个人的身高与下标（或姓名）打包为二元组，按身高降序对二元组列表排序。
// 最后按排序后的顺序提取对应姓名组成结果数组返回。
// 【图示推演】
// 以 names = [「Mary」, 「John」, 「Emma」], heights = [180, 165, 170] 为例：
//   打包二元组：[(180, 「Mary」), (165, 「John」), (170, 「Emma」)]
//   按身高降序：[(180, 「Mary」), (170, 「Emma」), (165, 「John」)]
//   提取姓名：[「Mary」, 「Emma」, 「John」]
// 【复杂度分析】
// 时间复杂度：O(n log n)，二元组排序耗时 O(n log n)。
// 空间复杂度：O(n)，用于存储二元组数组。
// ============================================================================
// clang-format on

class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = names.length;
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; ++i) {
            arr[i] = new int[] {heights[i], i};
        }
        // 将 (身高, 下标) 二元组按身高降序排列
        Arrays.sort(arr, (a, b) -> b[0] - a[0]);
        String[] ans = new String[n];
        for (int i = 0; i < n; ++i) {
            // 依次取出对应下标的姓名
            ans[i] = names[arr[i][1]];
        }
        return ans;
    }
}