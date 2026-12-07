// ============================================================================
// 3215. 用偶数异或设置位计数三元组 II - 方法一：位运算
// 【题目描述】
// 给定三个整数数组 a，b 和 c，返回组内元素按位 XOR 有 偶数 个 设置位 的三元组 (a[i], b[j], c[k]) 的数量。
//
// 示例 1:
//
// 输入：a = [1], b = [2], c = [3]
//
// 输出：1
//
// 解释：
//
// 只有一个三元组 (a[0], b[0], c[0]) 并且它们的 XOR 为：1 XOR 2 XOR 3 = 00_2。
//
// 示例 2:
//
// 输入：a = [1,1], b = [2,3], c = [1,5]
//
// 输出：4
//
// 解释：
//
// 考虑以下 4 个三元组：
//
// - (a[0], b[1], c[0]): 1 XOR 3 XOR 1 = 011_2
//
// - (a[1], b[1], c[0]): 1 XOR 3 XOR 1 = 011_2
//
// - (a[0], b[0], c[1]): 1 XOR 2 XOR 5 = 110_2
//
// - (a[1], b[0], c[1]): 1 XOR 2 XOR 5 = 110_2
//
// 提示：
//
// - 1 <= a.length, b.length, c.length <= 10^5
//
// - 0 <= a[i], b[i], c[i] <= 10^9
//
// 【算法思路】
// 两个数按位异或后，结果中 1 的个数（popcount）的奇偶性等于两数各自 popcount 之和的奇偶性；该性质可推广至三个数的异或。
// 因此分别统计数组 a、b、c 中 popcount 为偶数和奇数的元素个数 cnt1、cnt2、cnt3。
// 枚举三元组各自 popcount 的奇偶性 (i, j, k)，当 (i + j + k) 为偶数时，将 cnt1[i] * cnt2[j] * cnt3[k] 累加到答案。
// 【图示推演】
// 以 a = [1,1], b = [2,3], c = [1,5] 为例：
// popcount 奇偶统计：cnt1 = [0, 2], cnt2 = [1, 1], cnt3 = [1, 1]
// 合法奇偶组合 (i+j+k 为偶数)：
// (1,0,1): 2*1*1 = 2；(1,1,0): 2*1*1 = 2；其余含 cnt1[0]=0 贡献为 0
// 总计 2 + 2 = 4。
// 【复杂度分析】
// 时间复杂度 O(|a| + |b| + |c|)，空间复杂度 O(1)。
// ============================================================================

function tripletCount(a: number[], b: number[], c: number[]): number {
    const cnt1: [number, number] = [0, 0];
    const cnt2: [number, number] = [0, 0];
    const cnt3: [number, number] = [0, 0];
    for (const x of a) {
        // 按 popcount 奇偶性统计数组 a 的元素个数
        ++cnt1[bitCount(x) & 1];
    }
    for (const x of b) {
        ++cnt2[bitCount(x) & 1];
    }
    for (const x of c) {
        ++cnt3[bitCount(x) & 1];
    }
    let ans = 0;
    for (let i = 0; i < 2; ++i) {
        for (let j = 0; j < 2; ++j) {
            for (let k = 0; k < 2; ++k) {
                // 三数 popcount 奇偶之和为偶数时异或结果含偶数个 1
                if ((i + j + k) % 2 === 0) {
                    ans += cnt1[i] * cnt2[j] * cnt3[k];
                }
            }
        }
    }
    return ans;
}

function bitCount(i: number): number {
    // SWAR 并行位计数算法计算 32 位整数的二进制 1 的个数
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
