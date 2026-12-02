// clang-format off
// ============================================================================
// 986. 区间列表的交集 - 方法一：双指针
// 【算法思路】
// 两个区间列表各自有序且内部不相交，使用双指针 i、j 分别指向两个列表的当前区间。
// 当前两个区间的潜在交集为 [max(s1, s2), min(e1, e2)]，若左端点小于等于右端点则为有效交集并加入答案；随后将右端点较小的区间指针右移一位，因为它不可能再与另一列表后续区间相交。
// 【图示推演】
// 示例：first = [[0,2],[5,10]], second = [[1,5],[8,12]]
//   i=0 [0,2], j=0 [1,5]: 交集 [1,2] 有效；e1=2 < e2=5 -> i++
//   i=1 [5,10], j=0 [1,5]: 交集 [5,5] 有效；e1=10 >= e2=5 -> j++
//   i=1 [5,10], j=1 [8,12]: 交集 [8,10] 有效；e1=10 < e2=12 -> i++ 结束
//   输出：[[1,2], [5,5], [8,10]]
// 【复杂度分析】
// 时间复杂度：O(m + n)，每个指针最多遍历各自列表一次。空间复杂度：O(1)（不计返回结果）。
// ============================================================================
// clang-format on

class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> ans = new ArrayList<>();
        int m = firstList.length, n = secondList.length;
        for (int i = 0, j = 0; i < m && j < n;) {
            // 计算当前两个区间的交集左右端点
            int l = Math.max(firstList[i][0], secondList[j][0]);
            int r = Math.min(firstList[i][1], secondList[j][1]);
            // 满足 l <= r 时记录有效交集
            if (l <= r) {
                ans.add(new int[] {l, r});
            }
            // 将右端点较小的区间指针后移一位
            if (firstList[i][1] < secondList[j][1]) {
                ++i;
            } else {
                ++j;
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}