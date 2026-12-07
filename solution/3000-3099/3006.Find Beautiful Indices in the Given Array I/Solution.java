// clang-format off
// ============================================================================
// 3006. 找出数组中的美丽下标 I - 方法一：KMP 字符串匹配 + 双指针/二分查找
// 【题目描述】
// 给你一个下标从 0 开始的字符串 s 、字符串 a 、字符串 b 和一个整数 k 。
//
// 如果下标 i 满足以下条件，则认为它是一个 美丽下标：
//
// - 0 <= i <= s.length - a.length
//
// - s[i..(i + a.length - 1)] == a
//
// - 存在下标 j 使得：
//
// - 0 <= j <= s.length - b.length
//
// - s[j..(j + b.length - 1)] == b
//
// - |j - i| <= k
//
// 以数组形式按 从小到大排序 返回美丽下标。
//
// 示例 1：
//
// 输入：s = "isawsquirrelnearmysquirrelhouseohmy", a = "my", b = "squirrel", k = 15
// 输出：[16,33]
// 解释：存在 2 个美丽下标：[16,33]。
// - 下标 16 是美丽下标，因为 s[16..17] == "my" ，且存在下标 4 ，满足 s[4..11] == "squirrel" 且 |16 - 4| <= 15 。
// - 下标 33 是美丽下标，因为 s[33..34] == "my" ，且存在下标 18 ，满足 s[18..25] == "squirrel" 且 |33 - 18| <= 15 。
// 因此返回 [16,33] 作为结果。
//
// 示例 2：
//
// 输入：s = "abcd", a = "a", b = "a", k = 4
// 输出：[0]
// 解释：存在 1 个美丽下标：[0]。
// - 下标 0 是美丽下标，因为 s[0..0] == "a" ，且存在下标 0 ，满足 s[0..0] == "a" 且 |0 - 0| <= 4 。
// 因此返回 [0] 作为结果。
//
// 提示：
//
// - 1 <= k <= s.length <= 10^5
//
// - 1 <= a.length, b.length <= 10
//
// - s、a、和 b 只包含小写英文字母。
//
// 【算法思路】
// 先分别对模式串 a 和 b 构造前缀函数（LPS 数组），用 KMP 算法在线性时间内找出 a、b 在 s 中所有按升序排列的起始出现下标列表。
// 由于两份下标列表均单调递增，对每个 a 的出现位置 i，只需通过双指针推进或二分查找在 b 的下标列表中定位距离 i 不超过 k 的最近位置 j，若 |j - i| <= k 则收集 i。
// 【图示推演】
// 以 s = 「isawsquirrelnearmysquirrelhouseohmy」, a = 「my」, b = 「squirrel」, k = 15 为例：
//   1. KMP 匹配 a 得到有序下标：[16, 33]
//   2. KMP 匹配 b 得到有序下标：[4, 18]
//   3. 逐一匹配：i=16 匹配 j=4 (|16-4|=12 <= 15) 命中；i=33 匹配 j=18 (|33-18|=15 <= 15) 命中
// 最终返回美丽下标 [16, 33]。
// 【复杂度分析】
// 时间复杂度 O(n + m1 + m2)（双指针）或 O(n log n + m1 + m2)（二分），空间复杂度 O(n + m1 + m2)。
//
// 【语言实现说明】
// 本实现使用 KMP 匹配后，对 b 的出现下标做二分查找（lowerBound）判断是否存在满足距离不超过 k 的下标。
// ============================================================================
// clang-format on

public class Solution {
    // 预处理模式串的 LPS 最长前后缀数组
    public void computeLPS(String pattern, int[] lps) {
        int M = pattern.length();
        int len = 0;

        lps[0] = 0;

        int i = 1;
        while (i < M) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }

    public List<Integer> KMP_codestorywithMIK(String pat, String txt) {
        int N = txt.length();
        int M = pat.length();
        List<Integer> result = new ArrayList<>();

        int[] lps = new int[M];
        computeLPS(pat, lps);

        int i = 0; // Index for text
        int j = 0; // Index for pattern

        while (i < N) {
            if (pat.charAt(j) == txt.charAt(i)) {
                i++;
                j++;
            }

            if (j == M) {
                result.add(i - j); // Pattern found at index i-j+1 (If you have to return 1 Based
                                   // indexing, that's why added + 1)
                j = lps[j - 1];
            } else if (i < N && pat.charAt(j) != txt.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return result;
    }

    private int lowerBound(List<Integer> list, int target) {
        int left = 0, right = list.size() - 1, result = list.size();

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (list.get(mid) >= target) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return result;
    }

    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        int n = s.length();

        // 分别通过 KMP 获取模式串 a 和 b 的所有出现下标
        List<Integer> i_indices = KMP_codestorywithMIK(a, s);
        List<Integer> j_indices = KMP_codestorywithMIK(b, s);

        List<Integer> result = new ArrayList<>();

        for (int i : i_indices) {

            int left_limit = Math.max(0, i - k); // To avoid out of bound -> I used max(0, i-k)
            int right_limit
                = Math.min(n - 1, i + k); // To avoid out of bound -> I used min(n-1, i+k)

            // 二分查找首个不小于 left_limit 的 b 下标并校验上界
            int lowerBoundIndex = lowerBound(j_indices, left_limit);

            if (lowerBoundIndex < j_indices.size()
                && j_indices.get(lowerBoundIndex) <= right_limit) {
                result.add(i);
            }
        }

        return result;
    }
}
