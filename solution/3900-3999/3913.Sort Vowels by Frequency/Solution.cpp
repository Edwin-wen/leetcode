// clang-format off
// ============================================================================
// 3913. 按频率对元音排序 - 方法一：计数 + 自定义排序
// 【算法思路】
// 仅需重排元音且辅音原位不动，同频元音保持首次出现的相对顺序。
// 第一遍扫描统计各元音出现频次 cnt，并将首次出现的元音依次存入列表 vowels；按频次降序对 vowels 排序后，第二遍扫描将原元音位置依次替换为当前指针指向的元音，频次耗尽则指针右移。
// 【图示推演】
// 以 s = 「leetcode」 为例：
// 第 1 遍扫描: 元音首次出现顺序 vowels = ['e', 'o']，频次 cnt = {'e': 3, 'o': 1}
// 按频次降序排序: vowels = ['e', 'o']
// 第 2 遍回填元音位(下标 1,2,5,7): 依次填入 'e', 'e', 'e', 'o'
// 最终结果: 「leetcedo」
// 【复杂度分析】
// 时间复杂度：O(n + |Sigma| log |Sigma|)，其中 |Sigma| <= 5 为元音种类数，整体为 O(n)。
// 空间复杂度：O(n)，用于构造结果字符串。
// ============================================================================
// clang-format on

class Solution {
public:
    string sortVowels(string s) {
        unordered_set<char> st = {'a', 'e', 'i', 'o', 'u'};
        vector<char> vowels;
        unordered_map<char, int> cnt;
        for (char c : s) {
            if (!st.count(c)) {
                continue;
            }
            // 按首次出现顺序记录元音，并统计各元音频次
            if (!cnt.count(c)) {
                vowels.push_back(c);
            }
            cnt[c]++;
        }
        // 按出现频次降序排序元音种类
        sort(vowels.begin(), vowels.end(), [&](char a, char b) {
            return cnt[a] > cnt[b];
        });
        string ans = s;
        int i = 0;
        for (int k = 0; k < s.size(); k++) {
            if (!st.count(s[k])) {
                continue;
            }
            char c = vowels[i];
            ans[k] = c;
            // 当前元音频次耗尽后，指针移向下一个元音
            if (--cnt[c] == 0) {
                i++;
            }
        }
        return ans;
    }
};
