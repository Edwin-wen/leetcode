// clang-format off
// ============================================================================
// 1525. 字符串的好分割数目 - 方法一：哈希表
// 【算法思路】
// 先用哈希表 cnt 统计整个字符串 s 中每个字符的出现频次，作为右侧子串的字符计数；用集合 vis 记录左侧子串已出现的字符种类。
// 从左到右枚举分割点：将当前字符 c 加入 vis，并令 cnt[c] 减 1（若归零则从 cnt 中删除）。
// 每次判断 vis.size() == cnt.size()，相等即代表左右两侧不同字符数相同，答案加 1。
// 【图示推演】
// 以 s = 「aacaba」 为例，初始 cnt={a:4, c:1, b:1}：
//   切点 0 ('a'): vis={a}(1),   cnt={a:3,c:1,b:1}(3)
//   切点 1 ('a'): vis={a}(1),   cnt={a:2,c:1,b:1}(3)
//   切点 2 ('c'): vis={a,c}(2), cnt={a:2,b:1}(2) -> 好分割 (ans=1)
//   切点 3 ('a'): vis={a,c}(2), cnt={a:1,b:1}(2) -> 好分割 (ans=2)
//   切点 4 ('b'): vis={a,c,b}(3), cnt={a:1}(1) -> 最终返回 2。
// 【复杂度分析】
// 时间复杂度：O(n)，n 为字符串长度，两次线性扫描。
// 空间复杂度：O(|Σ|)，字符集大小至多为 26。
// ============================================================================
// clang-format on

class Solution {
    public int numSplits(String s) {
        // 统计整个字符串各字符频次作为右侧子串计数
        Map<Character, Integer> cnt = new HashMap<>();
        for (char c : s.toCharArray()) {
            cnt.merge(c, 1, Integer::sum);
        }
        Set<Character> vis = new HashSet<>();
        int ans = 0;
        for (char c : s.toCharArray()) {
            vis.add(c);
            if (cnt.merge(c, -1, Integer::sum) == 0) {
                // 右侧字符频次归零时移除键以维护不同字符数
                cnt.remove(c);
            }
            // 左右两侧不同字符种类数相等时答案加一
            if (vis.size() == cnt.size()) {
                ++ans;
            }
        }
        return ans;
    }
}