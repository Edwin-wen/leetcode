// clang-format off
// ============================================================================
// 3031. 将单词恢复初始状态所需的最短时间 II - 方法一：枚举 + 字符串哈希
//
// 【算法思路】
// 本题与 3029 题题意相同，但数据范围扩大到 n <= 10^6，不能直接 O(n^2) 切片比较。
// 经过 i/k 秒后原串剩余后缀为 word[i..n-1]，只要它等于原串等长前缀 word[0..n-i-1] 即可恢复。
// 预处理字符串的多项式前缀哈希数组 h 与幂数组 p，按步长 k 枚举 i，
// 在 O(1) 时间内比较区间 [1, n-i] 与 [i+1, n] 的哈希值；若均不等则返回 ceil(n / k)。
//
// 【图示推演】
// 以 word = 「abacaba」, n = 7, k = 3 为例（1-indexed）：
//   预处理前缀哈希 h[1..7] 与幂次 p[0..7]
//   i = 3: query(1, 4)「abac」 != query(4, 7)「caba」
//   i = 6: query(1, 1)「a」    == query(7, 7)「a」 -> 返回 6 / 3 = 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，预处理哈希 O(n)，枚举查询 O(n / k)。
// 空间复杂度：O(n)，用于存储哈希前缀数组 h 和幂数组 p。
// ============================================================================
// clang-format on

class Hashing {
    private final long[] p;
    private final long[] h;
    private final long mod;

    public Hashing(String word, long base, int mod) {
        int n = word.length();
        p = new long[n + 1];
        h = new long[n + 1];
        p[0] = 1;
        this.mod = mod;
        for (int i = 1; i <= n; i++) {
            // 预处理 base 的各次幂与前缀哈希值
            p[i] = p[i - 1] * base % mod;
            h[i] = (h[i - 1] * base + word.charAt(i - 1) - 'a') % mod;
        }
    }

    public long query(int l, int r) {
        // O(1) 计算 1-indexed 区间 [l, r] 的子串哈希
        return (h[r] - h[l - 1] * p[r - l + 1] % mod + mod) % mod;
    }
}

class Solution {
    public int minimumTimeToInitialState(String word, int k) {
        Hashing hashing = new Hashing(word, 13331, 998244353);
        int n = word.length();
        for (int i = k; i < n; i += k) {
            // O(1) 比较前缀 [1, n-i] 与后缀 [i+1, n] 是否相等
            if (hashing.query(1, n - i) == hashing.query(i + 1, n)) {
                return i / k;
            }
        }
        return (n + k - 1) / k;
    }
}