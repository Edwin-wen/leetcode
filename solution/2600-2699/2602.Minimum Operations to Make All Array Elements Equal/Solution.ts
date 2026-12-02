// ============================================================================
// 2602. 使数组元素全部相等的最少操作次数 - 方法一：排序 + 前缀和 + 二分查找
//
// 【算法思路】
// 1. 将 nums 升序排序并预处理前缀和数组 s，其中 s[i] 表示前 i 个元素之和。
// 2. 对每个查询值 x，总操作次数为 sum(|nums[k] - x|)：二分找到第一个大于 x 的下标 i，右侧 n - i 个元素的减少代价为 (s[n] - s[i]) - (n - i) * x。
// 3. 再二分找到第一个大于等于 x 的下标 j，左侧 j 个元素的增加代价为 j * x - s[j]，两者相加即为当前查询的最少操作次数。
//
// 【图示推演】
// 示例: nums = [3, 1, 6, 8], queries = [1, 5]
// 排序后 nums = [1, 3, 6, 8], 前缀和 s = [0, 1, 4, 10, 18]
// 查询 x=5: 第一个 >5 的下标 i=2，右侧减小代价 (18-4) - 2*5 = 4
// 第一个 >=5 的下标 j=2，左侧增大代价 2*5 - 4 = 6 -> 总代价 4 + 6 = 10
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，空间复杂度：O(n)，其中 n 为 nums 长度，m 为 queries 长度。
// ============================================================================

function minOperations(nums: number[], queries: number[]): number[] {
    // 升序排序并预处理前缀和
    nums.sort((a, b) => a - b);
    const n = nums.length;
    const s: number[] = new Array(n + 1).fill(0);
    for (let i = 0; i < n; ++i) {
        s[i + 1] = s[i] + nums[i];
    }
    const search = (x: number): number => {
        let l = 0;
        let r = n;
        while (l < r) {
            const mid = (l + r) >> 1;
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    const ans: number[] = [];
    for (const x of queries) {
        const i = search(x + 1);
        // 计算所有大于 x 的元素减小到 x 的代价
        let t = s[n] - s[i] - (n - i) * x;
        const j = search(x);
        // 计算所有小于 x 的元素增大到 x 的代价
        t += x * j - s[j];
        ans.push(t);
    }
    return ans;
}
