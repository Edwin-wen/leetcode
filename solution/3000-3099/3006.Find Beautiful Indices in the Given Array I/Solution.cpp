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
