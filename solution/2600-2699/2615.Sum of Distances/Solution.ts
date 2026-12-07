// ============================================================================
// 2615. 等值距离和 - 方法一：哈希表 + 前缀和
// 【算法思路】
// 先用哈希表 d 按数值分组，收集每个值在 nums 中出现的所有下标列表 idx（天然按升序排列）。
// 对同一组下标 idx（长度为 m），用 left 维护当前下标左侧所有同值下标到它的距离和，right 维护右侧距离和。
// 初始时在 idx[0] 处，left = 0，right = sum(idx) - m * idx[0]；当指针从 i 移到 i + 1（位移 delta = idx[i+1] - idx[i]）时，
// 左侧 i + 1 个点距离各增加 delta，右侧 m - i - 1 个点距离各减少 delta，从而 O(1) 递推每个下标的答案。
// 【图示推演】
// nums = [1, 3, 1, 1, 2]，值 1 的下标列表 idx = [0, 2, 3] (m = 3)：
//   初始 i=0 (pos=0): left=0, right=(0+2+3)-3*0=5 -> ans[0]=5
//   移到 i=1 (pos=2, delta=2): left=0+2*1=2, right=5-2*2=1 -> ans[2]=3
//   移到 i=2 (pos=3, delta=1): left=2+1*2=4, right=1-1*1=0 -> ans[3]=4
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标仅入表和遍历一次。
// 空间复杂度：O(n)，哈希表存储全部下标。
// ============================================================================

function distance(nums: number[]): number[] {
    const n = nums.length;
    const ans = new Array(n).fill(0);
    const d = new Map<number, number[]>();
    for (let i = 0; i < n; ++i) {
        if (!d.has(nums[i])) {
            d.set(nums[i], []);
        }
        // 按数值将下标分组收集
        d.get(nums[i])!.push(i);
    }
    for (const idx of d.values()) {
        const m = idx.length;
        let left = 0;
        // 初始化 idx[0] 的右侧距离和
        let right = -1 * m * idx[0];
        for (const i of idx) {
            right += i;
        }
        for (let i = 0; i < m; ++i) {
            ans[idx[i]] = left + right;
            if (i + 1 < m) {
                // 根据相邻下标差增量递推左右距离和
                left += (idx[i + 1] - idx[i]) * (i + 1);
                right -= (idx[i + 1] - idx[i]) * (m - i - 1);
            }
        }
    }
    return ans;
}
