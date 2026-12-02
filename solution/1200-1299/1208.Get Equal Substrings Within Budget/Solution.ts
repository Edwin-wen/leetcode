// ============================================================================
// 1208. 尽可能使字符串相等 - 方法一：前缀和 + 二分查找
// 【算法思路】
// 1. 预处理前缀和数组 f，其中 f[i] 表示将 s[0..i-1] 转化为 t[0..i-1] 的累计 ASCII 差值开销，任意子串 [i..j] 的开销可 O(1) 由 f[j+1] - f[i] 求得。
// 2. 可行子串长度具有单调性（长度 x 可行则 x - 1 必可行），在 [0, n] 上二分答案长度 mid，用 check(mid) 线性检验是否存在长度 mid 且开销 <= maxCost 的子串。
// 【图示推演】
// s = 「abcd」, t = 「bcdf」, maxCost = 3
// 逐位开销: [1, 1, 1, 2] -> 前缀和 f = [0, 1, 2, 3, 5]
// 二分 mid=3: f[3]-f[0]=3 <= 3 (可行); mid=4: f[4]-f[0]=5 > 3 (不可行) -> 答案 3
// 【复杂度分析】
// 时间复杂度：O(n log n)；空间复杂度：O(n)。
// ============================================================================

function equalSubstring(s: string, t: string, maxCost: number): number {
    const n = s.length;
    const f = Array(n + 1).fill(0);

    for (let i = 0; i < n; i++) {
        // 计算逐位转化开销的前缀和数组 f
        f[i + 1] = f[i] + Math.abs(s.charCodeAt(i) - t.charCodeAt(i));
    }

    const check = (x: number): boolean => {
        for (let i = 0; i + x - 1 < n; i++) {
            // 检验长度为 x 的滑动区间开销是否不超过 maxCost
            if (f[i + x] - f[i] <= maxCost) {
                return true;
            }
        }
        return false;
    };

    let l = 0,
        r = n;
    while (l < r) {
        // 二分最大可行子串长度
        const mid = (l + r + 1) >> 1;
        if (check(mid)) {
            l = mid;
        } else {
            r = mid - 1;
        }
    }

    return l;
}
