// clang-format off
// ============================================================================
// 2168. 每个数字的频率都相同的不同子字符串的数量 - 方法一：前缀和 + 哈希集合去重
//
// 【算法思路】
// 预处理二维前缀和数组 presum[i+1][d]，表示前 i+1 个字符中数字 d（0..9）出现的次数。这样可在 O(10) 时间内得到任意子串 s[i..j] 中每个数字的频次。
// 枚举所有子串区间 [i, j]，检查区间内所有非零频次是否完全相等（即不同非零频次集合大小不超过 1）；若合法则将子串加入哈希集合 vis 去重，最终返回集合大小。
//
// 【图示推演】
// 以 s = 「1212」 为例：
//   合法子串及其频次：
//     「1」(1:1), 「2」(2:1), 「12」(1:1,2:1), 「21」(2:1,1:1), 「1212」(1:2,2:2)
//   非法子串：「121」(1:2,2:1 频次不等), 「212」(2:2,1:1 频次不等)
//   去重后共 5 个不同合法子串
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)（枚举 O(n^2) 个子串，提取子串与哈希耗时最坏 O(n)），其中 n 为字符串 s 的长度。
// - 空间复杂度：O(n^3)（哈希集合存储所有不同合法子串，前缀和数组为 O(10n)）。
// ============================================================================
// clang-format on

class Solution {
    public int equalDigitFrequency(String s) {
        int n = s.length();
        int[][] presum = new int[n + 1][10];
        for (int i = 0; i < n; ++i) {
            // 预处理每个数字 0..9 的前缀计数数组 presum
            ++presum[i + 1][s.charAt(i) - '0'];
            for (int j = 0; j < 10; ++j) {
                presum[i + 1][j] += presum[i][j];
            }
        }
        Set<String> vis = new HashSet<>();
        for (int i = 0; i < n; ++i) {
            for (int j = i; j < n; ++j) {
                if (check(i, j, presum)) {
                    // 将满足等频条件的子串存入 HashSet 去重
                    vis.add(s.substring(i, j + 1));
                }
            }
        }
        return vis.size();
    }

    private boolean check(int i, int j, int[][] presum) {
        Set<Integer> v = new HashSet<>();
        for (int k = 0; k < 10; ++k) {
            // 通过前缀和相减得到子串内数字 k 的频次并校验唯一性
            int cnt = presum[j + 1][k] - presum[i][k];
            if (cnt > 0) {
                v.add(cnt);
            }
            if (v.size() > 1) {
                return false;
            }
        }
        return true;
    }
}