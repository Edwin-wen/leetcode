// clang-format off
// ============================================================================
// 3008. 找出数组中的美丽下标 II - 方法一：KMP 字符串匹配 + 双指针/二分查找
// 【题目描述】
// 给你一个下标从 0 开始的字符串 s 、字符串 a 、字符串 b 和一个整数 k 。
//
// 如果下标 i 满足以下条件，则认为它是一个 美丽下标 ：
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
// - 1 <= k <= s.length <= 5 * 10^5
//
// - 1 <= a.length, b.length <= 5 * 10^5
//
// - s、a、和 b 只包含小写英文字母。
//
// 【算法思路】
// 本题数据规模扩大至 |s|, |a|, |b| <= 5 * 10^5，朴素匹配会超时，需使用线性时间的 KMP 算法分别求出 a 和 b 的所有起始匹配下标。
// 由于 KMP 输出的下标天然升序，对每个 a 的匹配位置 i，利用双指针或二分查找在 b 的下标列表中快速判断是否存在满足 |j - i| <= k 的位置 j。
// 【图示推演】
// 以 s = 「isawsquirrelnearmysquirrelhouseohmy」, a = 「my」, b = 「squirrel」, k = 15 为例：
//   1. KMP 线性扫描得 a 出现位置：[16, 33]
//   2. KMP 线性扫描得 b 出现位置：[4, 18]
//   3. 双指针/二分校验：16 邻近 4 (距离 12 <= 15)，33 邻近 18 (距离 15 <= 15)
// 最终返回 [16, 33]。
// 【复杂度分析】
// 时间复杂度 O(n + m1 + m2)（双指针）或 O(n log n + m1 + m2)（二分），空间复杂度 O(n + m1 + m2)。
//
// 【语言实现说明】
// 本实现使用 KMP 匹配后，对 b 的出现下标做二分查找定位合法区间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> beautifulIndices(string s, string patternA, string patternB, int k) {
        // 分别用 KMP 算法找出模式串 a 和 b 的所有起始匹配下标
        vector<int> beautifulIndicesA = kmpSearch(s, patternA);
        vector<int> beautifulIndicesB = kmpSearch(s, patternB);

        sort(beautifulIndicesB.begin(), beautifulIndicesB.end());

        vector<int> result;
        for (int indexA : beautifulIndicesA) {
            // 二分定位 b 的出现位置区间，检查是否存在满足 |j - i| <= k 的下标
            int left = lower_bound(beautifulIndicesB.begin(), beautifulIndicesB.end(), indexA - k) - beautifulIndicesB.begin();
            int right = lower_bound(beautifulIndicesB.begin(), beautifulIndicesB.end(), indexA + k + patternB.length()) - beautifulIndicesB.begin();

            left = (left >= 0) ? left : -(left + 1);
            right = (right >= 0) ? right : -(right + 1);

            for (int indexB = left; indexB < right; indexB++) {
                if (abs(beautifulIndicesB[indexB] - indexA) <= k) {
                    result.push_back(indexA);
                    break;
                }
            }
        }

        return result;
    }

private:
    vector<int> kmpSearch(string text, string pattern) {
        vector<int> indices;
        vector<int> pi = computePrefixFunction(pattern);

        int q = 0;
        for (int i = 0; i < text.length(); i++) {
            while (q > 0 && pattern[q] != text[i]) {
                q = pi[q - 1];
            }
            if (pattern[q] == text[i]) {
                q++;
            }
            if (q == pattern.length()) {
                indices.push_back(i - q + 1);
                q = pi[q - 1];
            }
        }

        return indices;
    }

    // 计算 KMP 前缀函数 pi，用于失配时快速回退
    vector<int> computePrefixFunction(string pattern) {
        int m = pattern.length();
        vector<int> pi(m, 0);
        int k = 0;
        for (int q = 1; q < m; q++) {
            while (k > 0 && pattern[k] != pattern[q]) {
                k = pi[k - 1];
            }
            if (pattern[k] == pattern[q]) {
                k++;
            }
            pi[q] = k;
        }
        return pi;
    }
};
