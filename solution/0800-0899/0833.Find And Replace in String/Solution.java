// clang-format off
// ============================================================================
// 833. 字符串中的查找与替换 - 方法一：离线标记 + 顺序拼接
// 【算法思路】
// 所有替换操作基于原串 s 同时生效且互不重叠，因此不能边查边原地修改，否则后续下标会错位。
// 开辟长度为 n 的标记数组 d，先遍历所有替换操作 k：若 s 从 indices[k] 开始的前缀恰好匹配 sources[k]，则记录 d[indices[k]] = k（Go 中用 k+1 以区分默认值 0）。
// 最后从左到右扫描原串 s：若当前位置 i 有替换标记，则将 targets[d[i]] 追加到答案，并将指针 i 跳过 sources[d[i]] 的长度；否则原样抄写 s[i] 且 i 加 1。
// 【图示推演】
// 以 s = 「abcd」, indices = [0, 2], sources = [「a」, 「cd」], targets = [「eee」, 「ffff」] 为例：
//   1. 预处理标记: i=0 匹配 「a」 -> d[0]=0；i=2 匹配 「cd」 -> d[2]=1；d = [0, -1, 1, -1]
//   2. 顺序拼接: i=0 命中 d[0]=0 -> 写 「eee」, i+=1 -> i=1
//                i=1 未命中 -> 写 'b', i=2
//                i=2 命中 d[2]=1 -> 写 「ffff」, i+=2 -> i=4 结束，返回 「eeebffff」。
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为 s 与所有 sources、targets 的总长度。
// 空间复杂度：O(n + L)，用于标记数组 d 及构造结果字符串。
// ============================================================================
// clang-format on

class Solution {
    public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
        int n = s.length();
        var d = new int[n];
        Arrays.fill(d, -1);
        for (int k = 0; k < indices.length; ++k) {
            int i = indices[k];
            // 校验 s 在下标 i 处是否以 sources[k] 开头，匹配则记录操作编号
            if (s.startsWith(sources[k], i)) {
                d[i] = k;
            }
        }
        var ans = new StringBuilder();
        for (int i = 0; i < n;) {
            if (d[i] >= 0) {
                // 命中替换操作，追加目标串并跳过源串长度
                ans.append(targets[d[i]]);
                i += sources[d[i]].length();
            } else {
                // 无替换操作时直接保留原字符
                ans.append(s.charAt(i++));
            }
        }
        return ans.toString();
    }
}