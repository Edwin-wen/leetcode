// ============================================================================
// 2818. 操作使得分最大 - 方法一：单调栈 + 排序贪心
//
// 【算法思路】
// 先通过试除法计算每个元素的质数分数（不同质因子的个数）。
// 使用单调栈求出每个位置 i 左侧第一个质数分数 >= f[i] 的位置 left[i]，以及右侧第一个质数分数 > f[i] 的位置 right[i]（保证质数分数相同时取最左下标）。
// 则 nums[i] 可作为最高质数分数被选中的子数组共有 cnt = (i - left[i]) * (right[i] - i) 个。将元素按数值降序排列，贪心地用快速幂累乘 nums[i]^min(cnt, k) 直至用完 k 次操作。
//
// 【图示推演】
// nums = [8, 3, 9, 3, 8], k = 2
// 质数分数均为 1 (8=2^3, 3=3, 9=3^2)
// 按数值降序首项为 nums[2] = 9: left[2]=1, right[2]=5 -> cnt = (2-1)*(5-2) = 3 >= k(2)
// 直接取 9^2 = 81 用尽 k=2 次操作，返回 81
//
// 【复杂度分析】
// 时间复杂度 O(n * sqrt(M) + n log n)，空间复杂度 O(n)，其中 n 为数组长度，M 为数组最大值。
// ============================================================================

function maximumScore(nums: number[], k: number): number {
    const mod = 10 ** 9 + 7;
    const n = nums.length;
    const arr: number[][] = Array(n)
        .fill(0)
        .map(() => Array(3).fill(0));
    const left: number[] = Array(n).fill(-1);
    const right: number[] = Array(n).fill(n);
    for (let i = 0; i < n; ++i) {
        arr[i] = [i, primeFactors(nums[i]), nums[i]];
    }
    const stk: number[] = [];
    for (const [i, f, _] of arr) {
        // 单调栈寻找左侧第一个质数分数大于等于当前元素的位置
        while (stk.length && arr[stk.at(-1)!][1] < f) {
            stk.pop();
        }
        if (stk.length) {
            left[i] = stk.at(-1)!;
        }
        stk.push(i);
    }
    stk.length = 0;
    for (let i = n - 1; i >= 0; --i) {
        const f = arr[i][1];
        // 单调栈寻找右侧第一个质数分数严格大于当前元素的位置
        while (stk.length && arr[stk.at(-1)!][1] <= f) {
            stk.pop();
        }
        if (stk.length) {
            right[i] = stk.at(-1)!;
        }
        stk.push(i);
    }
    // 按元素数值降序排序，优先使用数值更大的元素贡献乘积
    arr.sort((a, b) => b[2] - a[2]);
    let ans = 1n;
    for (const [i, _, x] of arr) {
        const l = left[i];
        const r = right[i];
        // 计算 nums[i] 可主导的子数组总数 cnt，并用快速幂累乘
        const cnt = (i - l) * (r - i);
        if (cnt <= k) {
            ans = (ans * qpow(BigInt(x), cnt, mod)) % BigInt(mod);
            k -= cnt;
        } else {
            ans = (ans * qpow(BigInt(x), k, mod)) % BigInt(mod);
            break;
        }
    }
    return Number(ans);
}

function primeFactors(n: number): number {
    let i = 2;
    const s: Set<number> = new Set();
    while (i * i <= n) {
        while (n % i === 0) {
            s.add(i);
            n = Math.floor(n / i);
        }
        ++i;
    }
    if (n > 1) {
        s.add(n);
    }
    return s.size;
}

function qpow(a: bigint, n: number, mod: number): bigint {
    let ans = 1n;
    for (; n; n >>>= 1) {
        if (n & 1) {
            ans = (ans * a) % BigInt(mod);
        }
        a = (a * a) % BigInt(mod);
    }
    return ans;
}
