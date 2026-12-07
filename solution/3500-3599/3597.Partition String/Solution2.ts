// ============================================================================
// 3597. 分割字符串 - 方法二：字符串哈希 + 哈希表 + 模拟
//
// 【算法思路】
// 预处理字符串 s 的多项式前缀哈希数组 h 与幂次数组 p，支持在 O(1) 时间内查询任意子串 [l, r] 的哈希值。
// 维护当前段的左端点 l（1-based），向右移动右端点 r 并查询子串 [l, r] 的哈希值 x。
// 若 x 未在哈希集合 vis 中出现，则将 x 记入 vis、切下对应子串加入答案，并令 l = r + 1 开启新段。
//
// 【图示推演】
// 以 s = 「abbcc」 为例（1-based）：
// l=1, r=1: hash(1,1)=hash(「a」) 未出现 -> 切下「a」, l=2
// l=2, r=2: hash(2,2)=hash(「b」) 未出现 -> 切下「b」, l=3
// l=3, r=3: hash(3,3)=hash(「b」) 已出现 -> r 右移
// l=3, r=4: hash(3,4)=hash(「bc」) 未出现 -> 切下「bc」, l=5
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为字符串长度。
// ============================================================================

class Hashing {
    private p: bigint[];
    private h: bigint[];
    private mod: bigint;

    constructor(s: string, base: bigint = 13331n, mod: bigint = 998244353n) {
        const n = s.length;
        this.mod = mod;
        this.p = new Array<bigint>(n + 1).fill(1n);
        this.h = new Array<bigint>(n + 1).fill(0n);
        for (let i = 1; i <= n; i++) {
            this.p[i] = (this.p[i - 1] * base) % mod;
            // 使用 BigInt 预处理前缀哈希数组，避免大数乘法精度丢失
            this.h[i] = (this.h[i - 1] * base + BigInt(s.charCodeAt(i - 1))) % mod;
        }
    }

    query(l: number, r: number): bigint {
        // O(1) 计算子串 [l, r] 的多项式哈希值
        return (this.h[r] - ((this.h[l - 1] * this.p[r - l + 1]) % this.mod) + this.mod) % this.mod;
    }
}

function partitionString(s: string): string[] {
    const n = s.length;
    const hashing = new Hashing(s);
    const vis = new Set<string>();
    const ans: string[] = [];
    let l = 1;
    for (let r = 1; r <= n; r++) {
        const x = hashing.query(l, r).toString();
        // 若当前子串哈希未出现过，则切分该段并移动左端点 l
        if (!vis.has(x)) {
            vis.add(x);
            ans.push(s.slice(l - 1, r));
            l = r + 1;
        }
    }
    return ans;
}
