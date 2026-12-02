// clang-format off
// ============================================================================
// 955. 删列造序 II - 方法一：贪心
// 【算法思路】
// 字典序由从左到右第一个不同字符决定。维护布尔数组 st[i]，表示相邻字符串 strs[i] 与 strs[i+1] 是否已经通过前面的保留列确定了严格递增关系（strs[i] < strs[i+1]）。
// 从左到右扫描每一列 j：若存在某对尚未确定关系的相邻行（!st[i]）在当前列出现逆序（strs[i][j] > strs[i+1][j]），则该列必须删除（ans++）；否则保留该列，并将所有在本列严格递增且未确定的相邻对标记为 st[i] = true。
// 【图示推演】
// 例：strs = [「ca」, 「bb」, 「ac」]，初始 st = [false, false]
// 列 0：c > b 逆序且 !st[0] -> 必须删除列 0（ans = 1），st 不变
// 列 1：a < b 且 b < c，无逆序 -> 保留列 1，更新 st = [true, true]
// 遍历结束，返回 ans = 1。
// 【复杂度分析】
// 时间复杂度：O(n * m)，n 为行数、m 为列数。空间复杂度：O(n)，存储状态数组 st。
// ============================================================================
// clang-format on

class Solution {
    public int minDeletionSize(String[] strs) {
        int n = strs.length;
        int m = strs[0].length();
        // st[i] 标记 strs[i] < strs[i+1] 是否已确立
        boolean[] st = new boolean[n - 1];
        int ans = 0;
        for (int j = 0; j < m; ++j) {
            boolean mustDel = false;
            for (int i = 0; i < n - 1; ++i) {
                // 未确定顺序的相邻行在本列逆序，标记该列必删
                if (!st[i] && strs[i].charAt(j) > strs[i + 1].charAt(j)) {
                    mustDel = true;
                    break;
                }
            }
            if (mustDel) {
                ++ans;
            } else {
                for (int i = 0; i < n - 1; ++i) {
                    // 未删除该列，更新本列严格升序的相邻对
                    if (!st[i] && strs[i].charAt(j) < strs[i + 1].charAt(j)) {
                        st[i] = true;
                    }
                }
            }
        }
        return ans;
    }
}
