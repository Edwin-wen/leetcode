// ============================================================================
// 2172. 数组的最大与和 - 方法一：状态压缩 + 动态规划
//
// 【算法思路】
// 每个篮子至多放 2 个数，可将 numSlots 个篮子拆成 m = 2 * numSlots 个容量为 1 的槽位，槽位 j 对应的篮子编号为 j / 2 + 1。
// 定义 f[i] 表示已占用槽位集合为二进制掩码 i 时的最大与和：记 i 中 1 的个数为 cnt，若 cnt <= n，则前 cnt 个数已放入这 cnt 个槽位。枚举 i 中为 1 的每一位 j，表示将 nums[cnt - 1] 放入槽位 j，从 f[i ^ (1 << j)] 转移并加上 (nums[cnt - 1] & (j / 2 + 1))。
//
// 【图示推演】
// 以 nums = [1, 2], numSlots = 2 (m = 4 个槽位，编号 1,1,2,2) 为例：
//   cnt=1 (放 nums[0]=1)：f[0001]=1&1=1, f[0100]=1&2=0
//   cnt=2 (放 nums[1]=2)：
//     f[0101] = max(f[0001]+(2&2), f[0100]+(2&1)) = max(1+2, 0+0) = 3
//   所有状态最大值为 3
//
// 【复杂度分析】
// - 时间复杂度：O(k * 4^k)，其中 k = numSlots，共 2^(2k) = 4^k 个状态，每个状态枚举 2k 个槽位。
// - 空间复杂度：O(4^k)，用于存储状态压缩 DP 数组 f。
// ============================================================================

function maximumANDSum(nums: number[], numSlots: number): number {
    const n = nums.length;
    // 将 numSlots 个篮子拆为 2*numSlots 个单容量槽位
    const m = numSlots << 1;
    const f: number[] = new Array(1 << m).fill(0);
    for (let i = 0; i < 1 << m; ++i) {
        const cnt = i
            .toString(2)
            .split('')
            .filter(c => c === '1').length;
        // 若已用槽位数超过元素总数 n 则跳过无效状态
        if (cnt > n) {
            continue;
        }
        for (let j = 0; j < m; ++j) {
            if (((i >> j) & 1) === 1) {
                // 枚举槽位 j 放置 nums[cnt-1]，对应篮子编号 (j>>1)+1，进行状态转移
                f[i] = Math.max(f[i], f[i ^ (1 << j)] + (nums[cnt - 1] & ((j >> 1) + 1)));
            }
        }
    }
    let ans = 0;
    for (const x of f) {
        ans = Math.max(ans, x);
    }
    return ans;
}
