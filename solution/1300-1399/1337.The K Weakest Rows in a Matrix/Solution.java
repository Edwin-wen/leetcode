// clang-format off
// ============================================================================
// 1337. 矩阵中战斗力最弱的 K 行 - 方法一：二分查找 + 排序
// 【算法思路】
// 每行中 1 总是排在 0 之前，因此每行的军人数量等于该行第一个 0 出现的下标（若全为 1 则为 n），可用二分查找在 O(log n) 内求得。
// 求出每行战斗力后，按「军人数升序、行号升序」对行索引排序，取前 k 个即为战斗力最弱的 k 行。
// 【图示推演】
// 示例: mat = [[1,1,0,0,0], [1,1,1,1,0], [1,0,0,0,0], [1,1,0,0,0], [1,1,1,1,1]], k = 3
// 二分求每行首个 0 的位置（即军人数）: 行0->2, 行1->4, 行2->1, 行3->2, 行4->5
// 按 (军人数, 行号) 升序排序: [(1,2), (2,0), (2,3), (4,1), (5,4)]
// 取前 k=3 行的行号 -> [2, 0, 3]
// 【复杂度分析】
// 时间复杂度：O(m log n + m log m)，每行二分 O(log n)，对 m 行排序 O(m log m)。
// 空间复杂度：O(m)，存储每行军人数及行索引。
// ============================================================================
// clang-format on

class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int m = mat.length, n = mat[0].length;
        int[] res = new int[m];
        List<Integer> idx = new ArrayList<>();
        for (int i = 0; i < m; ++i) {
            idx.add(i);
            int[] row = mat[i];
            int left = 0, right = n;
            // 二分查找每行首个 0 的位置即军人数
            while (left < right) {
                int mid = (left + right) >> 1;
                if (row[mid] == 0) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            res[i] = left;
        }
        // 利用稳定排序按军人数升序排列行号（同数保持原行号升序）
        idx.sort(Comparator.comparingInt(a -> res[a]));
        int[] ans = new int[k];
        for (int i = 0; i < k; ++i) {
            // 取出前 k 个最弱行的索引
            ans[i] = idx.get(i);
        }
        return ans;
    }
}