// clang-format off
// ============================================================================
// 692. 前K个高频单词 - 方法一：哈希表 + 排序
//
// 【题目描述】
// 给定一个单词列表 words 和一个整数 k ，返回前 k 个出现次数最多的单词。
//
// 返回的答案应该按单词出现频率由高到低排序。如果不同的单词有相同出现频率， 按字典顺序 排序。
//
// 示例 1：
//
// 输入: words = ["i", "love", "leetcode", "i", "love", "coding"], k = 2
// 输出: ["i", "love"]
// 解析: "i" 和 "love" 为出现次数最多的两个单词，均为2次。
// 注意，按字母顺序 "i" 在 "love" 之前。
//
// 示例 2：
//
// 输入: ["the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"], k = 4
// 输出: ["the", "is", "sunny", "day"]
// 解析: "the", "is", "sunny" 和 "day" 是出现次数最多的四个单词，
// 出现次数依次为 4, 3, 2 和 1 次。
//
// 注意：
//
// - 1 <= words.length <= 500
//
// - 1 <= words[i].length <= 10
//
// - words[i] 由小写英文字母组成。
//
// - k 的取值范围是 [1, 不同 words[i] 的数量]
//
// 进阶：尝试以 O(n log k) 时间复杂度和 O(n) 空间复杂度解决。
//
// 【算法思路】
// 先遍历单词列表 words，使用哈希表 cnt 统计每个不重复单词的出现次数。
// 然后提取所有不同的单词，按照双关键字自定义排序规则排列：
// 1) 第一关键字为出现频率，频率高的排在前面（降序）；
// 2) 第二关键字为单词本身，频率相同时按字典序升序排列。
// 排序完成后截取前 k 个单词即可。
//
// 【图示推演】
// 示例：words = [「i」, 「love」, 「leetcode」, 「i」, 「love」, 「coding」], k = 2
// 频次统计：cnt = {「i」: 2, 「love」: 2, 「leetcode」: 1, 「coding」: 1}
// 排序规则 (-cnt[w], w)：
//   「i」(-2, 「i」) < 「love」(-2, 「love」) < 「coding」(-1, 「coding」) < 「leetcode」(-1, 「leetcode」)
// 截取前 k = 2 项 -> 返回 [「i」, 「love」]
//
// 【复杂度分析】
// - 时间复杂度：O(n * l * log n)，其中 n 为单词数量，l 为单词平均长度（字符串比较耗时 O(l)）。
// - 空间复杂度：O(n * l)，哈希表与排序列表存储所有去重后的单词。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> topKFrequent(vector<string>& words, int k) {
        unordered_map<string, int> cnt;
        // 使用哈希表统计每个单词出现的频次
        for (const auto& w : words) {
            ++cnt[w];
        }
        vector<string> ans;
        // 将所有不重复的单词收集到结果数组中
        for (const auto& [w, _] : cnt) {
            ans.push_back(w);
        }
        // 按频次降序、同频次按字典序升序排列
        ranges::sort(ans, [&](const string& a, const string& b) {
            return cnt[a] > cnt[b] || (cnt[a] == cnt[b] && a < b);
        });
        // 截断保留前 k 个高频单词
        ans.resize(k);
        return ans;
    }
};
