// ============================================================================
// 3199. 用偶数异或设置位计数三元组 I - 方法一：位运算
//
// 【算法思路】
// 任意两个数按位异或时，每消除一对同为 1 的位都会减少 2 个 1，因此 popcount(x ^ y) ≡ popcount(x) + popcount(y) (mod 2)。
// 同理，a[i] ^ b[j] ^ c[k] 有偶数个 1，当且仅当三者二进制中 1 的个数奇偶性之和为偶数。
// 分别统计数组 a、b、c 中 1 的个数为偶数和奇数的元素数量 cnt1、cnt2、cnt3，再枚举 (i, j, k) ∈ {0, 1}^3，若 (i + j + k) % 2 == 0 则累加 cnt1[i] * cnt2[j] * cnt3[k]。
//
// 【图示推演】
// 以 a = [1, 1], b = [2, 3], c = [1, 5] 为例：
//   popcount 奇偶统计: cnt1=[0, 2], cnt2=[1, 1], cnt3=[1, 1]
//   满足 i+j+k 为偶数的奇偶组合 (i,j,k) 有 (0,0,0), (0,1,1), (1,0,1), (1,1,0)
//   累加: 0*1*1 + 0*1*1 + 2*1*1 + 2*1*1 = 4
//
// 【复杂度分析】
// 时间复杂度：O(|a| + |b| + |c|)，空间复杂度：O(1)。
// ============================================================================

function tripletCount(a: number[], b: number[], c: number[]): number {
    const cnt1: [number, number] = [0, 0];
    const cnt2: [number, number] = [0, 0];
    const cnt3: [number, number] = [0, 0];
    for (const x of a) {
        // 统计数组 a 中元素置位数的奇偶频次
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
                // 三者置位数奇偶性之和为偶数时，异或结果有偶数个 1
                if ((i + j + k) % 2 === 0) {
                    // 按乘法原理累加合法三元组数
                    ans += cnt1[i] * cnt2[j] * cnt3[k];
                }
            }
        }
    }
    return ans;
}

function bitCount(i: number): number {
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
