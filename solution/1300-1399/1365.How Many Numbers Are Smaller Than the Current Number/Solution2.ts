// ============================================================================
// 1365. 有多少小于当前数字的数字 - 方法二：计数排序 + 前缀和
// 【算法思路】
// 由于元素值域仅为 [0, 100]，开长度为 102 的计数数组 cnt，统计每个元素 x 出现的次数并记录在 cnt[x + 1]。
// 对 cnt 做前缀和后，cnt[x] 即表示所有严格小于 x 的元素总数，最后遍历 nums 直接查表即可。
// 【图示推演】
// nums = [8, 1, 2, 2, 3]
// cnt[x+1] 计数: cnt[2]=1, cnt[3]=2, cnt[4]=1, cnt[9]=1
// 前缀和后: cnt[1]=0, cnt[2]=1, cnt[3]=3, cnt[8]=4 => [4, 0, 1, 1, 3]
// 【复杂度分析】
// 时间复杂度：O(n + M)，空间复杂度：O(M)，其中 n 为数组长度，M = 102 为值域大小。
// ============================================================================

function smallerNumbersThanCurrent(nums: number[]): number[] {
    const cnt: number[] = new Array(102).fill(0);
    for (const x of nums) {
        // 统计频次并偏移一位存入 cnt[x+1]
        ++cnt[x + 1];
    }
    for (let i = 1; i < cnt.length; ++i) {
        // 计算前缀和，cnt[x] 即为严格小于 x 的元素个数
        cnt[i] += cnt[i - 1];
    }
    const n = nums.length;
    const ans: number[] = new Array(n);
    for (let i = 0; i < n; ++i) {
        ans[i] = cnt[nums[i]];
    }
    return ans;
}
