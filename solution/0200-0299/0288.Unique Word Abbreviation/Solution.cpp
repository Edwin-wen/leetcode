// clang-format off
// ============================================================================
// 288. 单词的唯一缩写 - 方法一：哈希表按缩写分组
//
// 【算法思路】
// 单词缩写规则为：若长度小于 3 则保持原词不变；否则取首字母 + 中间字符数(n - 2) + 尾字母。
// 初始化时建立哈希表 d，将字典中每个单词 s 按其缩写 abbr(s) 分组存入集合 d[abbr(s)] 中（去重）。
// 查询 isUnique(word) 时计算 s = abbr(word)：若 s 不在 d 中，说明字典中没有任何词有相同缩写；若 s 在 d 中，则当且仅当集合 d[s] 中所有元素都等于 word（即集合大小恰好为 1 且唯一元素为 word）时返回 true。
//
// 【图示推演】
// 示例：dictionary = [「deer」, 「door」, 「cake」, 「card」]
// 预处理哈希表 d：
//   「d2r」 -> {「deer」, 「door」}
//   「c2e」 -> {「cake」}
//   「c2d」 -> {「card」}
// 查询「dear」-> 缩写「d2r」-> 集合含两个不同词 -> false
// 查询「cart」-> 缩写「c2t」-> 不在 d 中 -> true
// 查询「cake」-> 缩写「c2e」-> 集合仅含「cake」本身 -> true
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(L)，L 为字典所有单词总字符数；单次查询 O(k)，k 为查询词长度（视单词长度为常数则为 O(1)）。
// - 空间复杂度：O(L)，哈希表存储字典中去重后的单词及其缩写。
// ============================================================================
// clang-format on

class ValidWordAbbr {
public:
    ValidWordAbbr(vector<string>& dictionary) {
        for (auto& s : dictionary) {
            // 初始化时按缩写把字典单词归入对应的哈希集合
            d[abbr(s)].insert(s);
        }
    }

    bool isUnique(string word) {
        string s = abbr(word);
        // 缩写未出现，或集合中仅存在 word 本身时返回 true
        return !d.count(s) || (d[s].size() == 1 && d[s].count(word));
    }

private:
    unordered_map<string, unordered_set<string>> d;

    string abbr(string& s) {
        int n = s.size();
        // 长度小于 3 返回原串，否则拼接首尾字符与中间长度
        return n < 3 ? s : s.substr(0, 1) + to_string(n - 2) + s.substr(n - 1, 1);
    }
};

/**
 * Your ValidWordAbbr object will be instantiated and called as such:
 * ValidWordAbbr* obj = new ValidWordAbbr(dictionary);
 * bool param_1 = obj->isUnique(word);
 */