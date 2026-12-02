// ============================================================================
// 242. 有效的字母异位词 - 方法三：排序比较
//
// 【算法思路】
// 先检查字节长度是否一致，再将两个字符串收集为字符向量 Vec<char> 并分别排序。
// 最后逐位置比对排序后的字符序列，若全部相同则互为字母异位词。
//
// 【图示推演】
// 以 s = 「anagram」, t = 「nagaram」 为例：
//   长度检查：n=7 == m=7
//   s.sort() -> ['a','a','a','g','m','n','r']
//   t.sort() -> ['a','a','a','g','m','n','r']
//   逐项比对全部相等 => 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序字符数组的时间开销。
// 空间复杂度：O(n)，构造两个字符向量 Vec<char> 的辅助空间。
// ============================================================================

impl Solution {
    pub fn is_anagram(s: String, t: String) -> bool {
        let n = s.len();
        let m = t.len();
        // 长度不等直接返回 false
        if n != m {
            return false;
        }
        // 转为字符数组并分别排序
        let mut s = s.chars().collect::<Vec<char>>();
        let mut t = t.chars().collect::<Vec<char>>();
        s.sort();
        t.sort();
        // 逐一比对排序后的字符是否完全一致
        for i in 0..n {
            if s[i] != t[i] {
                return false;
            }
        }
        true
    }
}
