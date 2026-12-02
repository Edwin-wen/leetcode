// ============================================================================
// 1906. 查询差绝对值的最小值 - 方法一：值域前缀和
//
// 【算法思路】
// 注意到元素值域非常小（1 <= nums[i] <= 100），可以预处理二维前缀和 preSum[i][v]，表示 nums 前 i 个元素中数值 v 出现的次数。
// 回答查询 [left, right] 时，按值域 j = 1..100 从小到大遍历：若 preSum[right + 1][j] > preSum[left][j]，说明数值 j 在该子数组中至少出现一次。
// 记录上一个出现的数值 last，相邻两个出现值的差 j - last 的最小值即为答案；若区间内不同值少于 2 个则返回 -1。
//
// 【图示推演】
// 示例: nums = [1, 3, 4, 8], query = [0, 3]
// 扫描 j=1..100，在 [0,3] 中出现过的值依次为: 1, 3, 4, 8
// 相邻差值: 3-1=2, 4-3=1, 8-4=4 -> 最小差绝对值 = 1
//
// 【复杂度分析】
// - 时间复杂度：O((m + q) * C)，其中 m 为 nums 长度，q 为查询数，C = 100 为值域大小。
// - 空间复杂度：O(m * C)，用于存储值域前缀和数组。
// ============================================================================

function minDifference(nums: number[], queries: number[][]): number[] {
    let m = nums.length,
        n = queries.length;
    let max = 100;
    // let max = Math.max(...nums);
    let pre: number[][] = [];
    pre.push(new Array(max + 1).fill(0));
    for (let i = 0; i < m; ++i) {
        let num = nums[i];
        // 拷贝前一行前缀计数并在当前元素位置加 1
        pre.push(pre[i].slice());
        pre[i + 1][num] += 1;
    }

    let ans = [];
    for (let [left, right] of queries) {
        let last = -1;
        let min = Infinity;
        for (let j = 1; j < max + 1; ++j) {
            // 前缀差 > 0 说明数值 j 在区间 [left, right] 中出现过
            if (pre[left][j] < pre[right + 1][j]) {
                if (last != -1) {
                    // 更新相邻出现值之差的最小值
                    min = Math.min(min, j - last);
                }
                last = j;
            }
        }
        ans.push(min == Infinity ? -1 : min);
    }
    return ans;
}
