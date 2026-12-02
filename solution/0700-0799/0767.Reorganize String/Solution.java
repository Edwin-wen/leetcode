// clang-format off
// ============================================================================
// 767. 重构字符串 - 方法一：哈希表（频次排序 + 隔位填充）
//
// 【算法思路】
// 先统计字符串 s 中每个字母的出现次数及最大频次 mx。若 mx > (n + 1) / 2，根据抽屉原理必然存在相同字符相邻，直接返回空字符串。
// 否则，将所有出现过的字符按频次从大到小排序，设置写入指针 k = 0，每次按步长 2 间隔填充偶数下标。
// 当偶数下标填满（k >= n）时，将 k 重置为 1 继续填充剩余奇数下标；由于最高频字符最多占 ceil(n/2) 个偶数位，同一种字符绝不会相邻。
//
// 【图示推演】
// 示例：s = 「aab」，n = 3，统计频次 a:2, b:1，mx = 2 <= (3+1)/2 = 2
// 按频次降序填入长为 3 的数组：
// 填 'a'(2次): k=0 -> ['a', _, _], k=2 -> ['a', _, 'a'], k=4>=3 重置 k=1
// 填 'b'(1次): k=1 -> ['a', 'b', 'a'] -> 返回 「aba」
//
// 【复杂度分析】
// - 时间复杂度：O(n + |Sigma| log |Sigma|)，其中 n 为字符串长度，|Sigma| = 26 为字符集大小。
// - 空间复杂度：O(|Sigma|)，用于计数数组与排序后的字符频次列表（不计输出数组）。
// ============================================================================
// clang-format on

class Solution {
    public String reorganizeString(String s) {
        // 统计各字母频次并同步更新最大出现次数 mx
        int[] cnt = new int[26];
        int mx = 0;
        for (char c : s.toCharArray()) {
            int t = c - 'a';
            ++cnt[t];
            mx = Math.max(mx, cnt[t]);
        }
        int n = s.length();
        // 若 mx > (n + 1) / 2，则必然相邻冲突，返回空字符串
        if (mx > (n + 1) / 2) {
            return "";
        }
        int k = 0;
        for (int v : cnt) {
            if (v > 0) {
                ++k;
            }
        }
        // 提取有效字符并按频次降序排列
        int[][] m = new int[k][2];
        k = 0;
        for (int i = 0; i < 26; ++i) {
            if (cnt[i] > 0) {
                m[k++] = new int[] {cnt[i], i};
            }
        }
        Arrays.sort(m, (a, b) -> b[0] - a[0]);
        k = 0;
        StringBuilder ans = new StringBuilder(s);
        for (int[] e : m) {
            int v = e[0], i = e[1];
            // 每隔一位写入字符，k 越界后回到下标 1 填满奇数位置
            while (v-- > 0) {
                ans.setCharAt(k, (char) ('a' + i));
                k += 2;
                if (k >= n) {
                    k = 1;
                }
            }
        }
        return ans.toString();
    }
}