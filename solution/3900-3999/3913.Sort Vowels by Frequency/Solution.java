// clang-format off
// ============================================================================
// 3913. 按频率对元音排序 - 方法一：计数 + 自定义排序
// 【题目描述】
// 给你一个由小写英文字母组成的字符串 s。
//
// 仅重新排列字符串中的 元音字母，使它们按照出现频率的 非递增 顺序排列。
//
// 如果多个元音字母的 出现频率 相同，则按照它们在 s 中 首次出现 的位置排序。
//
// 返回修改后的字符串。
//
// 元音字母为 'a'、'e'、'i'、'o' 和 'u'。
//
// 字母的 出现频率 是指它在字符串中出现的次数。
//
// 示例 1：
//
// 输入： s = "leetcode"
//
// 输出： "leetcedo"
//
// 解释：
//
// - 字符串中的元音字母为 ['e', 'e', 'o', 'e']，其出现频率为：e = 3，o = 1。
//
// - 按出现频率非递增排序后，再放回原来的元音位置，得到 "leetcedo"。
//
// 示例 2：
//
// 输入： s = "aeiaaioooa"
//
// 输出： "aaaaoooiie"
//
// 解释：
//
// - 字符串中的元音字母为 ['a', 'e', 'i', 'a', 'a', 'i', 'o', 'o', 'o', 'a']，其出现频率为：a = 4，o = 3，i = 2，e = 1。
//
// - 按出现频率非递增排序后，再放回原来的元音位置，得到 "aaaaoooiie"。
//
// 示例 3：
//
// 输入： s = "baeiou"
//
// 输出： "baeiou"
//
// 解释：
//
// - 每个元音字母都恰好出现一次，因此它们的出现频率相同。
//
// - 所以它们会按照首次出现的位置保持相对顺序，字符串保持不变。
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - s 由小写英文字母组成
//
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
    public String sortVowels(String s) {
        Set<Character> st = Set.of('a', 'e', 'i', 'o', 'u');
        List<Character> vowels = new ArrayList<>();
        Map<Character, Integer> cnt = new HashMap<>();
        for (char c : s.toCharArray()) {
            if (!st.contains(c)) {
                continue;
            }
            // 按首次出现顺序记录元音，并统计各元音频次
            if (!cnt.containsKey(c)) {
                vowels.add(c);
            }
            cnt.merge(c, 1, Integer::sum);
        }
        // 按出现频次降序排序元音种类
        vowels.sort((a, b) -> cnt.get(b) - cnt.get(a));
        char[] ans = s.toCharArray();
        int i = 0;
        for (int k = 0; k < s.length(); k++) {
            char c = s.charAt(k);
            if (!st.contains(c)) {
                continue;
            }
            ans[k] = c = vowels.get(i);
            cnt.merge(c, -1, Integer::sum);
            // 当前元音频次耗尽后，指针移向下一个元音
            if (cnt.get(c) == 0) {
                i++;
            }
        }
        return new String(ans);
    }
}
