// ============================================================================
// 4035. 最多有效分割位置 I - 方法一：枚举删除位置 + 前后缀 GCD
// 【算法思路】
// 数组长度 n <= 1000，直接枚举被移除元素的下标 del（del = -1 表示不移除），构造剩余数组 arr 并计算得分取最大值。
// 对给定数组 arr，预处理前缀最大公约数 pre[i] 与后缀最大公约数 suf[i]，统计满足 pre[i] == suf[i + 1] 的分割位置数量即可。
// 【图示推演】
// 示例 nums = [10, 30, 15, 10]：
//   枚举 del = 2（移除 15），得 arr = [10, 30, 10]
//   pre = [10, 10, 10]，suf = [10, 10, 10]
//   i=0: pre[0]=10 == suf[1]=10；i=1: pre[1]=10 == suf[2]=10 -> 得分 2
//   取所有删除方案的最大得分，返回 2
// 【复杂度分析】
// 时间复杂度：O(n^2 log M)，枚举 O(n) 种删除方案，每次前后缀 GCD 耗时 O(n log M)。
// 空间复杂度：O(n)，用于存储剩余数组及前后缀 GCD 数组。
// ============================================================================

function maxValidSplits(nums: number[]): number {
    const n = nums.length;
    const gcd = (a: number, b: number): number => (b === 0 ? a : gcd(b, a % b));
    const calc = (arr: number[]): number => {
        const m = arr.length;
        const pre: number[] = Array(m).fill(0);
        const suf: number[] = Array(m).fill(0);
        pre[0] = arr[0];
        // 预处理 arr 的前缀 GCD 与后缀 GCD 数组
        for (let i = 1; i < m; ++i) {
            pre[i] = gcd(pre[i - 1], arr[i]);
        }
        suf[m - 1] = arr[m - 1];
        for (let i = m - 2; i >= 0; --i) {
            suf[i] = gcd(suf[i + 1], arr[i]);
        }
        let ans = 0;
        for (let i = 0; i < m - 1; ++i) {
            // 统计满足 pre[i] === suf[i+1] 的有效分割位置数量
            if (pre[i] === suf[i + 1]) {
                ++ans;
            }
        }
        return ans;
    };
    let ans = 0;
    // 枚举删除下标 del（含 -1 不删除）并更新最大得分
    for (let del = -1; del < n; ++del) {
        const arr: number[] = [];
        for (let i = 0; i < n; ++i) {
            if (i !== del) {
                arr.push(nums[i]);
            }
        }
        ans = Math.max(ans, calc(arr));
    }
    return ans;
}
