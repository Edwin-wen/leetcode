// clang-format off
// ============================================================================
// 647. 回文子串 - 方法二：Manacher 算法
//
// 【题目描述】
// 给你一个字符串 s ，请你统计并返回这个字符串中 回文子串 的数目。
//
// 回文字符串 是正着读和倒过来读一样的字符串。
//
// 子字符串 是字符串中的由连续字符组成的一个序列。
//
// 示例 1：
//
// 输入：s = "abc"
// 输出：3
// 解释：三个回文子串: "a", "b", "c"
//
// 示例 2：
//
// 输入：s = "aaa"
// 输出：6
// 解释：6个回文子串: "a", "a", "a", "aa", "aa", "aaa"
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - s 由小写英文字母组成
//
// 【算法思路】
// 在原字符串每个字符两侧插入分隔符「#」，并在首尾加上哨兵「^」与「$」构造新串 t（长度 2n + 3），从而把奇偶长度的回文串统一转化为以 t[i] 为中心的奇数长度回文串，且无需越界判断。
// 维护数组 p[i] 表示以 t[i] 为中心的最长回文半径（含中心自身），同时记录当前向右延伸最远的回文右边界 maxRight 及其对应中心 pos。当 i < maxRight 时，可利用关于 pos 的对称点 2 * pos - i 初始化 p[i] = min(maxRight - i, p[2 * pos - i])，再继续向外暴力扩展并尝试更新 pos 与 maxRight。
// 对于新串 t 中半径为 p[i] 的回文，对应原串中的最大回文长度为 p[i] - 1；由于间隔字符与原字符交替出现，以该中心贡献的原串回文子串个数恰好为 floor(p[i] / 2)。
//
// 【图示推演】
// 示例：s = 「aaa」 -> 构造 t = 「^#a#a#a#$」 (下标 0..8)
// i=2 ('a'): p[2]=2 -> floor(2/2)=1 (对应 「a」)
// i=3 ('#'): p[3]=3 -> floor(3/2)=1 (对应 「aa」)
// i=4 ('a'): p[4]=4 -> floor(4/2)=2 (对应 「a」,「aaa」)
// i=5 ('#'): p[5]=3 -> floor(3/2)=1 (对应 「aa」)
// i=6 ('a'): p[6]=2 -> floor(2/2)=1 (对应 「a」)；其余 '#' 处 p=1 贡献 0，总计 6
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串长度，maxRight 单调右移最多 n 级别次，线性完成所有中心的回文半径计算。
// - 空间复杂度：O(n)，需要额外空间存储预处理串 t 与回文半径数组 p。
// ============================================================================
// clang-format on

class Solution {
    public int countSubstrings(String s) {
        // 插入分隔符「#」与首尾哨兵，消除奇偶回文差异并省去边界判断
        StringBuilder sb = new StringBuilder("^#");
        for (char ch : s.toCharArray()) {
            sb.append(ch).append('#');
        }
        String t = sb.append('$').toString();
        int n = t.length();
        int[] p = new int[n];
        int pos = 0, maxRight = 0;
        int ans = 0;
        for (int i = 1; i < n - 1; i++) {
            // 根据对称性取 min(maxRight - i, p[2*pos - i]) 作为初始半径
            p[i] = maxRight > i ? Math.min(maxRight - i, p[2 * pos - i]) : 1;
            // 在初始半径基础上继续向外扩展
            while (t.charAt(i - p[i]) == t.charAt(i + p[i])) {
                p[i]++;
            }
            // 刷新最远右边界 maxRight 和对应中心 pos
            if (i + p[i] > maxRight) {
                maxRight = i + p[i];
                pos = i;
            }
            // 半径 p[i] 对应原串中 p[i] / 2 个有效回文子串
            ans += p[i] / 2;
        }
        return ans;
    }
}