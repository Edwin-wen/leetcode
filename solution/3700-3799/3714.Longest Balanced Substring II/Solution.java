// clang-format off
// ============================================================================
// 3714. 最长的平衡子串 II - 方法一：枚举 + 前缀和 + 哈希表
//
// 【算法思路】
// 1. 字符串仅含 'a'、'b'、'c' 三种字符，平衡子串按包含的字符种类数可分为三种情况，分别求解取最大值。
// 2. 仅含 1 种字符（calc1）：双指针求最长连续相同字符段。仅含 2 种字符（calc2）：枚举允许的字符对 (a, b)，在不含第三种字符的连续段内，用前缀差 d = cnt[a] - cnt[b] 配合哈希表记录首次出现位置，相同 d 之间即为平衡子串。
// 3. 包含 3 种字符（calc3）：用二维前缀差 (cnt[a] - cnt[b], cnt[b] - cnt[c]) 配合哈希表记录首次出现位置，相同二维差值之间三种字符增量相等，即为平衡子串。
//
// 【图示推演】
// 示例: s = 「abbac」
//   calc1(单字符): 「bb」 -> 长度 2
//   calc2(双字符 'a','b'): 连续段 「abba」, d 变化: 0(-1)->1(0)->0(1)->-1(2)->0(3)
//     d=0 在 3 与 -1 处相同 -> 长度 3 - (-1) = 4
//   calc3(三字符): (a-b, b-c) 无更长匹配 -> 最终返回 max(2, 4, 3) = 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，calc1、三次 calc2 与 calc3 各线性扫描一次字符串。
// 空间复杂度：O(n)，哈希表最多存储 O(n) 个前缀差状态。
// ============================================================================
// clang-format on

class Solution {
    public int longestBalanced(String s) {
        char[] cs = s.toCharArray();
        int x = calc1(cs);
        int y = Math.max(calc2(cs, 'a', 'b'), Math.max(calc2(cs, 'b', 'c'), calc2(cs, 'a', 'c')));
        int z = calc3(cs);
        return Math.max(x, Math.max(y, z));
    }

    // 情况 1：统计仅包含单一字符的最长连续子串
    private int calc1(char[] s) {
        int res = 0;
        int i = 0, n = s.length;
        while (i < n) {
            int j = i + 1;
            while (j < n && s[j] == s[i]) {
                j++;
            }
            res = Math.max(res, j - i);
            i = j;
        }
        return res;
    }

    // 情况 2：在仅含字符 a、b 的连续段内，用前缀差 + 哈希表求最长平衡子串
    private int calc2(char[] s, char a, char b) {
        int res = 0;
        int i = 0, n = s.length;
        while (i < n) {
            while (i < n && s[i] != a && s[i] != b) {
                i++;
            }
            Map<Integer, Integer> pos = new HashMap<>();
            pos.put(0, i - 1);
            int d = 0;
            while (i < n && (s[i] == a || s[i] == b)) {
                d += (s[i] == a) ? 1 : -1;
                Integer prev = pos.get(d);
                if (prev != null) {
                    res = Math.max(res, i - prev);
                } else {
                    pos.put(d, i);
                }
                i++;
            }
        }
        return res;
    }

    // 情况 3：用二维前缀差 (cnt[a]-cnt[b], cnt[b]-cnt[c]) 求含三种字符的最长平衡子串
    private int calc3(char[] s) {
        Map<Long, Integer> pos = new HashMap<>();
        pos.put(f(0, 0), -1);

        int[] cnt = new int[3];
        int res = 0;

        for (int i = 0; i < s.length; i++) {
            char c = s[i];
            ++cnt[c - 'a'];
            int x = cnt[0] - cnt[1];
            int y = cnt[1] - cnt[2];
            long k = f(x, y);

            Integer prev = pos.get(k);
            if (prev != null) {
                res = Math.max(res, i - prev);
            } else {
                pos.put(k, i);
            }
        }
        return res;
    }

    private long f(int x, int y) {
        return ((long) (x + 100000) << 20) | (y + 100000);
    }
}
