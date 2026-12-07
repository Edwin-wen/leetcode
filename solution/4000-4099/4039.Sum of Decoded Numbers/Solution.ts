// ============================================================================
// 4039. 解码值之和 - 方法一：模拟 + 快速幂
// 【算法思路】
// 对每个编码整数 v，末位数字 w = v % 10 为宽度，去掉末位后的数 d = v // 10 转为十进制字符串 s。
// 截取 s 的前 w 位得到底数 x，剩余后缀得到指数 y；因 y 可达 10^9，使用快速幂在 O(log y) 时间内计算 x^y mod (10^9 + 7) 并累加取模。
// 【图示推演】
// 示例 nums = [2522, 2101]：
//   v = 2522 -> w = 2, d = 252 -> x = 25, y = 2 -> 25^2 = 625
//   v = 2101 -> w = 1, d = 210 -> x = 2, y = 10 -> 2^10 = 1024
//   累加取模：(625 + 1024) % (10^9 + 7) = 1649
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M 为元素最大值，每次快速幂耗时 O(log M)。
// 空间复杂度：O(log M)，用于存储十进制字符串表示。
// ============================================================================

function sumDecoded(nums: number[]): number {
    const mod = 1000000007n;
    let ans = 0n;

    for (const v of nums) {
        // 分离主体数值 d 与末位宽度 w
        const d = Math.floor(v / 10);
        const w = v % 10;

        const s = String(d);
        // 使用 BigInt 避免大数乘法精度丢失，拆分底数 x 与指数 y
        const x = BigInt(s.slice(0, w));
        const y = BigInt(s.slice(w));

        ans = (ans + pow(x, y, mod)) % mod;
    }

    return Number(ans);
}

function pow(x: bigint, y: bigint, mod: bigint): bigint {
    let res = 1n;

    // BigInt 二进制快速幂计算 x^y % mod
    while (y > 0n) {
        if (y & 1n) {
            res = (res * x) % mod;
        }
        x = (x * x) % mod;
        y >>= 1n;
    }

    return res;
}
