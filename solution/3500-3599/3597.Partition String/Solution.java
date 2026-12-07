// clang-format off
// ============================================================================
// 3597. 分割字符串 - 方法一：哈希表 + 模拟
//
// 【算法思路】
// 按题意从左向右贪心切分：用哈希集合 vis 记录已经切分出的所有段，用字符串 t 缓冲当前正在构建的段。
// 每读入一个字符将其追加到 t 末尾，若 t 尚未出现在 vis 中，则立即将其加入 vis 与答案列表，并清空 t 开启下一段。
//
// 【图示推演】
// 以 s = 「abbccccd」 为例：
// 读 'a': t=「a」 未出现 -> 加入 ans, vis={「a」}, t=「」
// 读 'b': t=「b」 未出现 -> 加入 ans, vis={「a」,「b」}, t=「」
// 读 'b': t=「b」 已出现 -> 继续扩展
// 读 'c': t=「bc」 未出现 -> 加入 ans, vis={「a」,「b」,「bc」}, t=「」
// 最终得到 [「a」, 「b」, 「bc」, 「c」, 「cc」, 「d」]
//
// 【复杂度分析】
// 时间复杂度 O(n * sqrt(n))，空间复杂度 O(n)，其中 n 为字符串长度。
// ============================================================================
// clang-format on

class Solution {
    public List<String> partitionString(String s) {
        Set<String> vis = new HashSet<>();
        List<String> ans = new ArrayList<>();
        String t = "";
        for (char c : s.toCharArray()) {
            t += c;
            // 利用 Set.add 返回值判断 t 是否首次出现，若是则切分
            if (vis.add(t)) {
                ans.add(t);
                // 清空当前缓冲段，准备构建下一段
                t = "";
            }
        }
        return ans;
    }
}