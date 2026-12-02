// clang-format off
// ============================================================================
// 2157. 字符串分组 - 方法一：状态压缩（位运算） + 并查集
//
// 【算法思路】
// 每个字符串中各小写字母至多出现一次，因此可用一个 26 位二进制掩码 x 唯一表示其字母集合，并用哈希并查集维护连通分量及其大小、总组数 n 与最大组大小 mx。
// 先将所有单词转为掩码并合并相同掩码；随后对每个已出现的掩码 x，枚举翻转第 i 位（对应添加或删除一个字母）以及先删第 i 位再加第 j 位（对应替换一个字母），若目标掩码存在则合并两组。
//
// 【图示推演】
// 以 words = [「a」, 「b」, 「ab」, 「cde」] 为例：
//   掩码编码：「a」=00001, 「b」=00010, 「ab」=00011, 「cde」=11100
//   初始：n = 4 组，每组大小均为 1，mx = 1
//   枚举邻居合并：
//     「a」(00001) 翻转第1位 -> 「ab」(00011) 合并 -> n=3, mx=2
//     「a」(00001) 替换0为1 -> 「b」(00010)  合并 -> n=2, mx=3
//     「cde」(11100) 无相邻掩码 -> 独立成组
//   最终返回 [2, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(n * C^2 * α(n))，其中 n 为单词数，C = 26 为字符集大小，α 为并查集反阿克曼函数。
// - 空间复杂度：O(n)，哈希表 p 和 size 存储至多 n 个不同掩码。
// ============================================================================
// clang-format on

class Solution {
public:
    int mx, n;

    vector<int> groupStrings(vector<string>& words) {
        unordered_map<int, int> p;
        unordered_map<int, int> size;
        mx = 0;
        n = words.size();
        for (auto& word : words) {
            int x = 0;
            // 将单词的字母集合压缩为 26 位二进制掩码 x
            for (auto& c : word) x |= 1 << (c - 'a');
            p[x] = x;
            ++size[x];
            mx = max(mx, size[x]);
            // 重复出现的相同掩码直接归入同一组，总组数减 1
            if (size[x] > 1) --n;
        }
        for (auto& [x, _] : p) {
            for (int i = 0; i < 26; ++i) {
                // 翻转第 i 位，尝试与添加或删除一个字母的相邻掩码合并
                unite(x, x ^ (1 << i), p, size);
                if ((x >> i) & 1) {
                    for (int j = 0; j < 26; ++j) {
                        // 删去已有的第 i 位并加入缺失的第 j 位，模拟替换字母合并
                        if (((x >> j) & 1) == 0) unite(x, x ^ (1 << i) | (1 << j), p, size);
                    }
                }
            }
        }
        return {n, mx};
    }

    int find(int x, unordered_map<int, int>& p) {
        if (p[x] != x) p[x] = find(p[x], p);
        return p[x];
    }

    void unite(int a, int b, unordered_map<int, int>& p, unordered_map<int, int>& size) {
        if (!p.count(b)) return;
        int pa = find(a, p), pb = find(b, p);
        if (pa == pb) return;
        p[pa] = pb;
        size[pb] += size[pa];
        mx = max(mx, size[pb]);
        --n;
    }
};