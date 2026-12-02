// clang-format off
// ============================================================================
// 890. 查找和替换模式 - 方法一：哈希表
//
// 【算法思路】
// 判断单词 word 与模式串 pattern 是否匹配，等价于判断两者之间是否存在字母到字母的双射（一一对应，不能多对一或一对多）。
// 对每个候选单词同步扫描 word 与 pattern，分别用两张映射表 m1、m2 记录双方字符上次出现的下标位置编号。
// 若当前位置 word[i] 与 pattern[i] 此前记录的映射编号不相等，说明违反双射关系，直接判为不匹配；否则同步更新两者的最新位置编号。
//
// 【图示推演】
// 以 pattern = 「abb」 为例检验 word = 「mee」 与 「ccc」：
// 1) word = 「mee」, pattern = 「abb」:
//    i=0: m1['m']=0 == m2['a']=0 -> 更新 m1['m']=1, m2['a']=1
//    i=1: m1['e']=0 == m2['b']=0 -> 更新 m1['e']=2, m2['b']=2
//    i=2: m1['e']=2 == m2['b']=2 -> 更新 m1['e']=3, m2['b']=3  ==> 匹配成功
// 2) word = 「ccc」, pattern = 「abb」:
//    i=0: m1['c']=0 == m2['a']=0 -> 更新 m1['c']=1, m2['a']=1
//    i=1: m1['c']=1 != m2['b']=0 -> 冲突（'c' 既对应 'a' 又对应 'b'） ==> 匹配失败
//
// 【复杂度分析】
// 时间复杂度 O(nk)，空间复杂度 O(k)（若使用定长 ASCII 数组则辅助空间为 O(|Σ|) = O(128)），其中 n 为 words 长度、k 为单词长度。
// ============================================================================
// clang-format on

class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> ans = new ArrayList<>();
        // 遍历单词数组并收集符合模式双射的单词
        for (String word : words) {
            if (match(word, pattern)) {
                ans.add(word);
            }
        }
        return ans;
    }

    private boolean match(String s, String t) {
        // 使用定长 128 数组记录两串字符上次出现的 1-based 编号
        int[] m1 = new int[128];
        int[] m2 = new int[128];
        for (int i = 0; i < s.length(); ++i) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);
            // 若两端字符对应的历史位置编号不同，说明破坏双射
            if (m1[c1] != m2[c2]) {
                return false;
            }
            // 同步更新两端字符的最新位置编号
            m1[c1] = i + 1;
            m2[c2] = i + 1;
        }
        return true;
    }
}