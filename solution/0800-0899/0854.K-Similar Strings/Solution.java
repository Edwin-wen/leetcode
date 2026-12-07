// clang-format off
// ============================================================================
// 854. 相似度为 K 的字符串 - 方法一：BFS
// 【题目描述】
// 对于某些非负整数 k ，如果交换 s1 中两个字母的位置恰好 k 次，能够使结果字符串等于 s2 ，则认为字符串 s1 和 s2 的 相似度为 k 。
//
// 给你两个字母异位词 s1 和 s2 ，返回 s1 和 s2 的相似度 k 的最小值。
//
// 示例 1：
//
// 输入：s1 = "ab", s2 = "ba"
// 输出：1
//
// 示例 2：
//
// 输入：s1 = "abc", s2 = "bca"
// 输出：2
//
// 提示：
//
// - 1 <= s1.length <= 20
//
// - s2.length == s1.length
//
// - s1 和 s2 只包含集合 {'a', 'b', 'c', 'd', 'e', 'f'} 中的小写字母
//
// - s2 是 s1 的一个字母异位词
//
// 【算法思路】
// 将每个字符串视作图中的一个状态节点，每次交换两个字符即沿着一条边权为 1 的边转移，求从 s1 到 s2 的最短步数可用 BFS。
// 为了避免无效扩展，生成后继状态时先找到第一个满足 s[i] != s2[i] 的位置 i，只尝试与后面满足 s[j] == s2[i] 且 s[j] != s2[j] 的字符交换。
// 借助哈希集合 vis 对状态去重，首次出队等于 s2 时当前层数即最小交换次数。
//
// 【图示推演】
// s1 = 「abc」, s2 = 「bca」
// 第 0 层: 「abc」 (首处不等 i=0: s[0]=「a」 != s2[0]=「b」)
//   └─ 与 j=1(「b」) 交换 ─> 「bac」
// 第 1 层: 「bac」 (首处不等 i=1: s[1]=「a」 != s2[1]=「c」)
//   └─ 与 j=2(「c」) 交换 ─> 「bca」 == s2, 返回步数 2
//
// 【复杂度分析】
// 时间复杂度：剪枝后的状态空间远小于全排列，实际耗时与合法交换分支数相关。
// 空间复杂度：O(状态数 * n)，用于存储队列与已访问字符串集合 vis。
// ============================================================================
// clang-format on

class Solution {
    public int kSimilarity(String s1, String s2) {
        Deque<String> q = new ArrayDeque<>();
        Set<String> vis = new HashSet<>();
        q.offer(s1);
        vis.add(s1);
        int ans = 0;
        while (true) {
            for (int i = q.size(); i > 0; --i) {
                String s = q.pollFirst();
                // 目标串首次出队时返回对应的最短交换次数
                if (s.equals(s2)) {
                    return ans;
                }
                for (String nxt : next(s, s2)) {
                    if (!vis.contains(nxt)) {
                        vis.add(nxt);
                        q.offer(nxt);
                    }
                }
            }
            ++ans;
        }
    }

    private List<String> next(String s, String s2) {
        int i = 0, n = s.length();
        char[] cs = s.toCharArray();
        // 寻找首个不匹配位置 i 作为本次必须修复的目标位
        for (; cs[i] == s2.charAt(i); ++i) {
        }

        List<String> res = new ArrayList<>();
        for (int j = i + 1; j < n; ++j) {
            // 筛选能修复 i 位且不破坏已归位字符的候选交换位置 j
            if (cs[j] == s2.charAt(i) && cs[j] != s2.charAt(j)) {
                swap(cs, i, j);
                res.add(new String(cs));
                swap(cs, i, j);
            }
        }
        return res;
    }

    private void swap(char[] cs, int i, int j) {
        char t = cs[i];
        cs[i] = cs[j];
        cs[j] = t;
    }
}