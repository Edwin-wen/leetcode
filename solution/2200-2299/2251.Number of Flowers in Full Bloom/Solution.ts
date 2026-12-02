// ============================================================================
// 2251. 花期内花的数目 - 方法一：排序 + 二分查找
// 【算法思路】
// 在时刻 p 处于花期的花满足 start <= p <= end，其数量等于「在时刻 p 及之前已经开放的花数」减去「在时刻 p 之前已经凋谢的花数」。
// 将所有花的开放时间 start 与凋谢时间 end 分别提取并升序排序。
// 对每个人的到达时刻 p，用 upper_bound(start, p) 求出 start <= p 的数量，用 lower_bound(end, p) 求出 end < p 的数量，两者相减即为答案。
// 【图示推演】
// 以 flowers = [[1,6],[3,7],[9,12],[4,13]], people = [2,3,7,11] 为例：
// start = [1, 3, 4, 9], end = [6, 7, 12, 13]
//   p=2:  upper(start,2)=1, lower(end,2)=0  -> 1 - 0 = 1
//   p=3:  upper(start,3)=2, lower(end,3)=0  -> 2 - 0 = 2
//   p=7:  upper(start,7)=3, lower(end,7)=1  -> 3 - 1 = 2
//   p=11: upper(start,11)=4, lower(end,11)=2 -> 4 - 2 = 2
// 返回 [1, 2, 2, 2]。
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，其中 n 为花的数量，m 为人数。
// 空间复杂度：O(n)，用于存储排序后的 start 和 end 数组。
// ============================================================================

function fullBloomFlowers(flowers: number[][], people: number[]): number[] {
    const n = flowers.length;
    const start = new Array(n).fill(0);
    const end = new Array(n).fill(0);
    for (let i = 0; i < n; ++i) {
        start[i] = flowers[i][0];
        end[i] = flowers[i][1];
    }
    // 将开花时间 start 与凋谢时间 end 分别升序排序
    start.sort((a, b) => a - b);
    end.sort((a, b) => a - b);
    const ans: number[] = [];
    for (const p of people) {
        // 已开花数（start <= p）减去已凋谢数（end < p）
        const r = search(start, p + 1);
        const l = search(end, p);
        ans.push(r - l);
    }
    return ans;
}

// 辅助二分函数：查找有序数组中首个 >= x 的下标
function search(nums: number[], x: number): number {
    let l = 0;
    let r = nums.length;
    while (l < r) {
        const mid = (l + r) >> 1;
        if (nums[mid] >= x) {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    return l;
}
