// clang-format off
// ============================================================================
// 3008. 找出数组中的美丽下标 II - 方法一：KMP 字符串匹配 + 双指针/二分查找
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
