// ============================================================================
// 3748. 统计稳定子数组的数目 - 方法一：分段计数
//
// 【算法思路】
// 无逆序对的子数组即非降序子数组。将 nums 按 nums[r] > nums[r + 1] 切分为若干极大非降序段，
// 用 seg 记录每段的左端点，用前缀和数组 s 记录前若干个完整段内的稳定子数组总数（长 k 的段贡献 k*(k+1)/2）。
// 对查询 [left, right]，二分定位首个起点 > left 的段下标 i，以及包含 right 的段下标 j：
// 1. 若 i > j，说明 [left, right] 完整落在同一段内，直接返回 k*(k+1)/2；
// 2. 否则拆分为左残段（长 a = seg[i] - left）、中间完整段（s[j] - s[i]）和右残段（长 b = right - seg[j] + 1）三部分求和。
//
// 【图示推演】
// 以 nums = [3, 1, 2], query = [0, 2] 为例：
// 非降序段：[3]（起点 0，贡献 1）与 [1, 2]（起点 1，贡献 3）。
// seg = [0, 1], s = [0, 1, 4]。
// 查询 [0, 2]: i = upper_bound(seg, 0) = 1, j = upper_bound(seg, 2) - 1 = 1。
// i <= j: 左残段 a = seg[1] - 0 = 1（贡献 1），中间 s[1] - s[1] = 0，右残段 b = 2 - seg[1] + 1 = 2（贡献 3）-> 总计 4。
//
// 【复杂度分析】
// 时间复杂度：O(n + q log n)，预处理分段 O(n)，每次查询二分定位 O(log n)。
// 空间复杂度：O(n)，用于存储段起点数组 seg 与前缀和数组 s。
// ============================================================================

function countStableSubarrays(nums: number[], queries: number[][]): number[] {
    const n = nums.length;
    const seg: number[] = [];
    const s: number[] = [0];

    let l = 0;
    for (let r = 0; r < n; r++) {
        // 切分极大非降序段并计算段内稳定子数组前缀和
        if (r === n - 1 || nums[r] > nums[r + 1]) {
            seg.push(l);
            const k = r - l + 1;
            s.push(s[s.length - 1] + (k * (k + 1)) / 2);
            l = r + 1;
        }
    }

    const ans: number[] = [];
    for (const [left, right] of queries) {
        // 二分定位 left 后的首段下标 i 与 right 所在段下标 j
        const i = _.sortedIndex(seg, left + 1);
        const j = _.sortedIndex(seg, right + 1) - 1;

        if (i > j) {
            const k = right - left + 1;
            ans.push((k * (k + 1)) / 2);
        } else {
            const a = seg[i] - left;
            const b = right - seg[j] + 1;
            // 合并左残段、中间整段与右残段的稳定子数组数量
            ans.push((a * (a + 1)) / 2 + s[j] - s[i] + (b * (b + 1)) / 2);
        }
    }

    return ans;
}
