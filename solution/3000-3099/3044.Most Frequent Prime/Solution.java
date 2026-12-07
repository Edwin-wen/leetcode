// clang-format off
// ============================================================================
// 3044. 出现频率最高的质数 - 方法一：哈希表 + 枚举
//
// 【算法思路】
// 矩阵尺寸很小（m, n <= 6），直接枚举每个起点 (i, j) 及 8 个移动方向 (a, b)（a, b in {-1, 0, 1} 且不全为 0）。
// 沿该方向每前进一步，就将当前格数字拼接到 v 的末尾（v = v * 10 + mat[x][y]，至少走一步故 v > 10），
// 用试除法判断 v 是否为质数，若是则在哈希表 cnt 中累加其出现次数。
// 最后遍历哈希表，选出出现频率最高且并列时数值最大的质数；若无质数则返回 -1。
//
// 【图示推演】
// 以起点 (0, 0) = 1，向南方向 (a=1, b=0) 经过 9 -> 1 为例：
//   第 1 步 (1, 0): v = 1 * 10 + 9 = 19  -> 是质数，cnt[19] += 1
//   第 2 步 (2, 0): v = 19 * 10 + 1 = 191 -> 是质数，cnt[191] += 1
// 枚举完所有起点与方向后，按 (频次, 数值) 字典序取最大键。
//
// 【复杂度分析】
// 时间复杂度：O(mn * max(m, n) * 10^(max(m, n)/2))，枚举所有路径并对拼出的数做 O(sqrt(v)) 试除。
// 空间复杂度：O(mn * max(m, n))，哈希表存储所有生成的质数及其频次。
// ============================================================================
// clang-format on

class Solution {
    public int mostFrequentPrime(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 枚举 8 个移动方向 (a, b)，排除静止方向 (0, 0)
                for (int a = -1; a <= 1; ++a) {
                    for (int b = -1; b <= 1; ++b) {
                        if (a == 0 && b == 0) {
                            continue;
                        }
                        int x = i + a, y = j + b, v = mat[i][j];
                        while (x >= 0 && x < m && y >= 0 && y < n) {
                            // 沿当前方向拼接数字（至少走一步，故 v 必大于 10）
                            v = v * 10 + mat[x][y];
                            if (isPrime(v)) {
                                cnt.merge(v, 1, Integer::sum);
                            }
                            x += a;
                            y += b;
                        }
                    }
                }
            }
        }
        int ans = -1, mx = 0;
        for (var e : cnt.entrySet()) {
            int v = e.getKey(), x = e.getValue();
            // 选出频次最高、频次相同时数值最大的质数
            if (mx < x || (mx == x && ans < v)) {
                mx = x;
                ans = v;
            }
        }
        return ans;
    }

    private boolean isPrime(int n) {
        // 试除法判断 n 是否为质数
        for (int i = 2; i <= n / i; ++i) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}