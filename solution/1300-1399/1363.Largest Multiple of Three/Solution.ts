// ============================================================================
// 1363. 形成三的最大倍数 - 方法一：贪心 + 动态规划 + 逆推
// 【算法思路】
// 先将 digits 升序排序，定义 f[i][j] 为前 i 个数字中选出若干个、其和模 3 余 j 的最大个数，转移方程为 f[i][j] = max(f[i-1][j], f[i-1][(j - x%3 + 3)%3] + 1)。
// 若 f[n][0] <= 0 返回空串；否则从 (n, 0) 逆向回溯，优先选大数字（因为已升序，从后往前能选则选），最后去除多余前导零。
// 【图示推演】
// digits = [8, 1, 9] -> 排序后 [1, 8, 9]
// DP 得 f[3][0] = 3 (总和 18 % 3 == 0)
// 逆推 i=3(9)->选, i=2(8)->选, i=1(1)->选 => 「981」
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================

function largestMultipleOfThree(digits: number[]): string {
    // 升序排序，便于逆推时优先选大数
    digits.sort((a, b) => a - b);
    const n = digits.length;
    const f: number[][] = new Array(n + 1).fill(0).map(() => new Array(3).fill(-Infinity));
    f[0][0] = 0;
    for (let i = 1; i <= n; ++i) {
        for (let j = 0; j < 3; ++j) {
            // DP 状态转移：求模 3 余 j 时的最大选取个数
            f[i][j] = Math.max(f[i - 1][j], f[i - 1][(j - (digits[i - 1] % 3) + 3) % 3] + 1);
        }
    }
    if (f[n][0] <= 0) {
        return '';
    }
    const arr: number[] = [];
    for (let i = n, j = 0; i; --i) {
        const k = (j - (digits[i - 1] % 3) + 3) % 3;
        // 从末尾逆推重构结果并去除多余前导零
        if (f[i - 1][k] + 1 === f[i][j]) {
            arr.push(digits[i - 1]);
            j = k;
        }
    }
    let i = 0;
    while (i < arr.length - 1 && arr[i] === 0) {
        ++i;
    }
    return arr.slice(i).join('');
}
