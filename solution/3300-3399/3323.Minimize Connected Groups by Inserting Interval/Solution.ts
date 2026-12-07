// ============================================================================
// 3323. 通过插入区间最小化连通组 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 先将所有区间按左端点升序排序并合并所有相交区间，得到互不相交的有序区间列表 merged，此时初始连通组数量为 |merged|。
// 插入一个长度至多为 k 的新区间 [start_new, end_new]，最优策略一定是将其左端对齐某个合并后区间 merged[i] 的右端点 e，从而向右覆盖至 e + k。
// 利用二分查找找到第一个左端点 >= e + k + 1 的区间下标 j，则区间 i..j-1 共 j - i 个区间会被桥接为 1 个连通组，减少 j - i - 1 个连通组；枚举所有 i 取最小连通组数即可。
//
// 【图示推演】
// 以 intervals = [[1,3],[5,6],[8,10]], k = 3 为例：
//   排序合并后 merged = [[1,3], [5,6], [8,10]]，共 3 组
//   i=0: e=3，桥接范围 [3, 6]，找左端 >= 7 的首个下标 j=2 -> 剩余 3-(2-0-1)=2 组
//   i=1: e=6，桥接范围 [6, 9]，找左端 >= 10 的首个下标 j=3 -> 剩余 3-(3-1-1)=2 组
//   i=2: e=10，j=3 -> 剩余 3-(3-2-1)=3 组，最终最小值为 2。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，合并 O(n)，枚举每个合并区间并二分查找 O(n log n)。
// 空间复杂度：O(n)，用于存储合并后的区间数组 merged。
// ============================================================================

function minConnectedGroups(intervals: number[][], k: number): number {
    // 按区间左端点升序排序，便于线性合并相交区间
    intervals.sort((a, b) => a[0] - b[0]);
    const merged: number[][] = [];
    for (const interval of intervals) {
        const [s, e] = interval;
        // 当前区间与上一个合并区间不重叠则新增，否则扩展右端点
        if (merged.length === 0 || merged.at(-1)![1] < s) {
            merged.push(interval);
        } else {
            merged.at(-1)![1] = Math.max(merged.at(-1)![1], e);
        }
    }
    const search = (x: number): number => {
        // 二分查找首个左端点 >= x 的区间下标
        let [l, r] = [0, merged.length];
        while (l < r) {
            const mid = (l + r) >> 1;
            if (merged[mid][0] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    let ans = merged.length;
    for (let i = 0; i < merged.length; ++i) {
        const j = search(merged[i][1] + k + 1);
        // 区间 i 到 j-1 合并为 1 组，更新最小连通组数
        ans = Math.min(ans, merged.length - (j - i - 1));
    }
    return ans;
}
