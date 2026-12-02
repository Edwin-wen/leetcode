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

function intervalIntersection(firstList: number[][], secondList: number[][]): number[][] {
    const n = firstList.length;
    const m = secondList.length;
    const res = [];
    let i = 0;
    let j = 0;
    while (i < n && j < m) {
        // 计算当前两个区间的交集边界
        const start = Math.max(firstList[i][0], secondList[j][0]);
        const end = Math.min(firstList[i][1], secondList[j][1]);
        // 左端点小于等于右端点时记录交集
        if (start <= end) {
            res.push([start, end]);
        }
        // 推进右端点较小的区间指针
        if (firstList[i][1] < secondList[j][1]) {
            i++;
        } else {
            j++;
        }
    }
    return res;
}
