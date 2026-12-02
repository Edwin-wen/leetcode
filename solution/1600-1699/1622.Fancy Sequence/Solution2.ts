// ============================================================================
// 1622. 奇妙序列 - 方法二：全局仿射变换 + 乘法逆元
// 【算法思路】
// 每次 addAll 和 multAll 均作用于当前所有已有元素，因此可以用全局线性变换 f(x) = (a * x + b) % MOD 统一表示后续所有操作，初始 a = 1, b = 0。
// 数组中存储逆变换后的原始值 x：append(val) 时存入 x = (val - b) * a^(-1) % MOD（由费马小定理 a^(-1) ≡ a^(MOD-2)），addAll(inc) 令 b += inc，multAll(m) 令 a *= m 且 b *= m，getIndex(idx) 直接返回 (a * nums[idx] + b) % MOD。
// 【图示推演】
// 以 append(2) -> addAll(3) -> multAll(2) -> getIndex(0) 为例：
// 初始 a=1, b=0；append(2): x = (2-0)*1 = 2 -> nums=[2]
// addAll(3): b = 3；multAll(2): a = 2, b = 6
// getIndex(0): (2 * 2 + 6) % MOD = 10
// 【复杂度分析】
// 时间复杂度：append 为 O(log MOD)（快速幂求逆元），addAll / multAll / getIndex 均为 O(1)。
// 空间复杂度：O(n)，存储逆变换后的序列 nums。
// ============================================================================

class Fancy {
    private mod = BigInt(1e9 + 7);
    private nums: bigint[] = [];
    private a = 1n;
    private b = 0n;

    append(val: number): void {
        const x = (((BigInt(val) - this.b) % this.mod) + this.mod) % this.mod;
        // 通过快速幂求模逆元，存入逆仿射变换后的数值
        this.nums.push((x * this.qpow(this.a, 1e9 + 5)) % this.mod);
    }

    addAll(inc: number): void {
        this.b = (this.b + BigInt(inc)) % this.mod;
    }

    multAll(m: number): void {
        // 全局乘法同步缩放 a 与 b
        this.a = (this.a * BigInt(m)) % this.mod;
        this.b = (this.b * BigInt(m)) % this.mod;
    }

    getIndex(idx: number): number {
        if (idx >= this.nums.length) {
            return -1;
        }
        // 利用当前全局线性变换 O(1) 还原真实值
        return Number((this.a * this.nums[idx] + this.b) % this.mod);
    }

    private qpow(x: bigint, n: number): bigint {
        let res = 1n;
        while (n) {
            if (n & 1) {
                res = (res * x) % this.mod;
            }
            x = (x * x) % this.mod;
            n >>= 1;
        }
        return res;
    }
}
