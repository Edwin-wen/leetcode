// ============================================================================
// 2657. 找到两个数组的前缀公共数组 - 方法三：位运算（空间优化）
// 【算法思路】
// 由于 n <= 50，可以用两个 64 位整数 x 和 y 作为位集，分别用第 v 位表示数字 v 是否在 A[0..i] 或 B[0..i] 中出现过。
// 每步执行 x |= 1 << A[i] 和 y |= 1 << B[i]，则按位与 x & y 中二进制 1 的个数（popcount）即为当前前缀的公共元素个数。
// 【图示推演】
// A = [1, 3, 2, 4], B = [3, 1, 2, 4]：
//   i=0: x=0b0010, y=0b1000 -> popcount(x & y) = 0
//   i=1: x=0b1010, y=0b1010 -> popcount(x & y) = 2
//   i=2: x=0b1110, y=0b1110 -> popcount(x & y) = 3
// 【复杂度分析】
// 时间复杂度：O(n)。
// 空间复杂度：O(1)（不计返回数组）。
// ============================================================================

function findThePrefixCommonArray(A: number[], B: number[]): number[] {
    const n = A.length;
    const ans: number[] = [];
    let [x, y] = [0n, 0n];
    for (let i = 0; i < n; i++) {
        // 使用 BigInt 64 位掩码记录前缀元素集合
        x |= 1n << BigInt(A[i]);
        y |= 1n << BigInt(B[i]);
        // 计算按位与结果的置位数
        ans.push(bitCount64(x & y));
    }
    return ans;
}

function bitCount64(i: bigint): number {
    // SWAR 并行位计数算法求 64 位 BigInt 的 popcount
    i = i - ((i >> 1n) & 0x5555555555555555n);
    i = (i & 0x3333333333333333n) + ((i >> 2n) & 0x3333333333333333n);
    i = (i + (i >> 4n)) & 0x0f0f0f0f0f0f0f0fn;
    i = i + (i >> 8n);
    i = i + (i >> 16n);
    i = i + (i >> 32n);
    return Number(i & 0x7fn);
}
