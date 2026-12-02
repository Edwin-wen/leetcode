// clang-format off
// ============================================================================
// 1170. 比较字符串最小字母出现频次 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 定义函数 f(s)：用长度为 26 的计数数组统计各小写字母频次，从 「a」 到 「z」 找到第一个非零计数即为最小字母频次。
// 先计算 words 中所有单词的 f(w) 存入数组 nums 并升序排序；随后对每个查询 q 计算 x = f(q)。
// 在有序数组 nums 中二分查找第一个严格大于 x 的位置 l（即 upper_bound），则右侧元素数量 n - l 即为满足 f(q) < f(w) 的词数。
//
// 【图示推演】
// queries = [「bbb」, 「cc」], words = [「a」, 「aa」, 「aaa」, 「aaaa」]
// f(words) = [1, 2, 3, 4] -> 排序后 nums = [1, 2, 3, 4], n = 4
// q=「bbb」: x=f(「bbb」)=3 -> upper_bound(3) 下标 l=3 -> 4 - 3 = 1
// q=「cc」 : x=f(「cc」)=2  -> upper_bound(2) 下标 l=2 -> 4 - 2 = 2
// 最终返回 [1, 2]
//
// 【复杂度分析】
// 时间复杂度 O((n + q) * M + n log n + q log n)，M 为字符串最大长度；空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> numSmallerByFrequency(vector<string>& queries, vector<string>& words) {
        // 统计字符串中按字典序最小字符的出现次数
        auto f = [](string s) {
            int cnt[26] = {0};
            for (char c : s) {
                cnt[c - 'a']++;
            }
            for (int x : cnt) {
                if (x) {
                    return x;
                }
            }
            return 0;
        };
        int n = words.size();
        int nums[n];
        // 预处理所有单词的最小字母频次并排序
        for (int i = 0; i < n; i++) {
            nums[i] = f(words[i]);
        }
        sort(nums, nums + n);
        vector<int> ans;
        for (auto& q : queries) {
            int x = f(q);
            // upper_bound 定位首个严格大于 x 的位置，右侧即为满足条件的词数
            ans.push_back(n - (upper_bound(nums, nums + n, x) - nums));
        }
        return ans;
    }
};