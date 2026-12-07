// clang-format off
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
// clang-format on

class Hashing {
    private final long[] p;
    private final long[] h;
    private final long mod;

    public Hashing(String word) {
        this(word, 13331, 998244353);
    }

    public Hashing(String word, long base, int mod) {
        int n = word.length();
        p = new long[n + 1];
        h = new long[n + 1];
        p[0] = 1;
        this.mod = mod;
        for (int i = 1; i <= n; i++) {
            p[i] = p[i - 1] * base % mod;
            // 预处理前缀哈希数组 h 与基数幂次数组 p
            h[i] = (h[i - 1] * base + word.charAt(i - 1)) % mod;
        }
    }

    public long query(int l, int r) {
        // O(1) 计算子串 [l, r] 的多项式哈希值
        return (h[r] - h[l - 1] * p[r - l + 1] % mod + mod) % mod;
    }
}

class Solution {
    public List<String> partitionString(String s) {
        Hashing hashing = new Hashing(s);
        Set<Long> vis = new HashSet<>();
        List<String> ans = new ArrayList<>();
        for (int l = 1, r = 1; r <= s.length(); ++r) {
            long x = hashing.query(l, r);
            // 若当前子串哈希未出现过，则切分该段并移动左端点 l
            if (vis.add(x)) {
                ans.add(s.substring(l - 1, r));
                l = r + 1;
            }
        }
        return ans;
    }
}