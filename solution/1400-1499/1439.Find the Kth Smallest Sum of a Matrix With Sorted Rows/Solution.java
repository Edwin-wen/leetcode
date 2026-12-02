// clang-format off
// ============================================================================
// 1439. 有序矩阵中的第 k 个最小数组和 - 方法一：逐行合并 + 排序截断
// 【算法思路】
// 每行非递减且 k <= 200，只需维护已处理行的前 k 小数组和集合 pre（初始为 [0]）。
// 逐行遍历矩阵，将 pre 中每个和与当前行每个元素相加得到候选集合 cur，排序后仅保留前 k 小作为新的 pre，最终 pre[k - 1] 即为答案。
// 【图示推演】
// mat = [[1, 3, 11], [2, 4, 6]], k = 5
// 初始 pre = [0]
// 第 0 行 [1, 3, 11]: 合并排序截断前 5 -> pre = [1, 3, 11]
// 第 1 行 [2, 4, 6] : 笛卡尔加得 [3, 5, 7, 5, 7, 9, 13, 15, 17]
// 排序截断前 5 -> pre = [3, 5, 5, 7, 7] -> 返回 pre[4] = 7
// 【复杂度分析】
// 时间复杂度 O(m * n * k * log(n * k))，空间复杂度 O(n * k)，其中 m、n 为矩阵行列数。
// ============================================================================
// clang-format on

class Solution {
    public int kthSmallest(int[][] mat, int k) {
        int m = mat.length, n = mat[0].length;
        List<Integer> pre = new ArrayList<>(k);
        List<Integer> cur = new ArrayList<>(n * k);
        pre.add(0);
        for (int[] row : mat) {
            cur.clear();
            for (int a : pre) {
                // 将前若干行的前 k 小和与当前行元素两两相加
                for (int b : row) {
                    cur.add(a + b);
                }
            // 排序后截断保留前 k 小结果写入 pre
            }
            Collections.sort(cur);
            pre.clear();
            for (int i = 0; i < Math.min(k, cur.size()); ++i) {
                pre.add(cur.get(i));
            }
        // 返回第 k 小的数组和
        }
        return pre.get(k - 1);
    }
}