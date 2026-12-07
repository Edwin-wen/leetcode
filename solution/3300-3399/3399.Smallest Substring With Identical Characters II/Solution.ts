// ============================================================================
// 3399. 字符相同的最短子字符串 II - 方法一：二分答案 + 贪心校验
// 【算法思路】
// 与 3398 题题意相同但数据规模扩大至 n <= 10^5。二分答案的时间复杂度为 O(n log n)，依然能轻松通过。
// 校验长度 m 是否可行：m == 1 时分别与「0101...」和「1010...」比对取较小翻转次数；m >= 2 时对每个长度为 k 的极长相同字符段累加 floor(k / (m + 1))，判断总翻转次数是否不超过 numOps。
// 【图示推演】
// 示例 2: s = 「0000」, numOps = 2
// 二分 mid = 1: 与「0101」差 2 位，与「1010」差 2 位 -> min(2, 2) = 2 <= 2 (可行)
// 右边界收缩至 r = 1，循环结束返回 1
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为字符串长度。空间复杂度：O(1)。
// ============================================================================

function minLength(s: string, numOps: number): number {
    const n = s.length;
    const check = (m: number): boolean => {
        let cnt = 0;
        // m == 1 时取两种交替串翻转次数的较小值
        if (m === 1) {
            const t = '01';
            for (let i = 0; i < n; ++i) {
                if (s[i] === t[i & 1]) {
                    ++cnt;
                }
            }
            cnt = Math.min(cnt, n - cnt);
        } else {
            let k = 0;
            for (let i = 0; i < n; ++i) {
                ++k;
                if (i === n - 1 || s[i] !== s[i + 1]) {
                    // m >= 2 时每段连续字符按 floor(k / (m + 1)) 计翻转次数
                    cnt += Math.floor(k / (m + 1));
                    k = 0;
                }
            }
        }
        return cnt <= numOps;
    };
    let [l, r] = [1, n];
    // 二分查找最小可行长度
    while (l < r) {
        const mid = (l + r) >> 1;
        if (check(mid)) {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    return l;
}
