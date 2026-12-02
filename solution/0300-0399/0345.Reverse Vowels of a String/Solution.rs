// ============================================================================
// 345. 反转字符串中的元音字母 - 方法一：双指针
//
// 【算法思路】
// 将大小写元音字母「aeiouAEIOU」存入查找表（布尔数组、哈希集合或字符串）。
// 设置左右双指针 i = 0 和 j = n - 1 相向移动：i 跳过所有非元音字符，j 也跳过所有非元音字符；若此时仍有 i < j，则交换 s[i] 与 s[j] 并各自向内移动一步，直到双指针相遇。
//
// 【图示推演】
// 以 s = 「IceCreAm」 为例：
//   初始: i=0('I'), j=7('m')->左移至6('A') -> 交换 I 与 A -> 「AceCreIm」
//   下轮: i=1('c')->2('e'), j=5('e') -> 交换 e 与 e -> 「AceCreIm」
//   下轮: i=3('e'), j=4('r')->3('e'), 相遇结束
//
// 【复杂度分析】
// 时间复杂度：O(n)，双指针各自单向扫描总计不超过 n 步。
// 空间复杂度：O(|Σ|) 或 O(n)（取决于语言是否需转为可变字符数组）。
// ============================================================================

impl Solution {
    pub fn reverse_vowels(s: String) -> String {
        let vowel = String::from("aeiouAEIOU");
        let mut data: Vec<char> = s.chars().collect();
        let (mut i, mut j) = (0, s.len() - 1);
        while i < j {
            // 左指针跳过辅音字母
            while i < j && !vowel.contains(data[i]) {
                i += 1;
            }
            // 右指针跳过辅音字母
            while i < j && !vowel.contains(data[j]) {
                j -= 1;
            }
            if i < j {
                // 原地交换两端的元音字母
                data.swap(i, j);
                i += 1;
                j -= 1;
            }
        }
        data.iter().collect()
    }
}
