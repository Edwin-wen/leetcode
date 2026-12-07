// clang-format off
// ============================================================================
// 3006. 找出数组中的美丽下标 I - 方法一：KMP 字符串匹配 + 双指针/二分查找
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
// 本实现使用 KMP 匹配后，对 b 的出现下标做二分查找定位 [indexA - k, indexA + k] 范围内的合法位置。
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
