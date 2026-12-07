// clang-format off
// ============================================================================
// 3412. 计算字符串的镜像分数 - 方法一：哈希表 + 栈
//
// 【算法思路】
// 字符 x 的镜像字符为 y = 'a' + 'z' - x；要求与左侧最近的未标记镜像字符配对，恰好符合后进先出的栈特性。
// 用哈希表 d 为每种字符维护一个未标记下标栈：遍历到下标 i 时，若镜像字符 y 的栈非空则弹出栈顶 j 并累加 i - j，否则将 i 压入 x 的栈中。
//
// 【图示推演】
// 示例: s = 「aczzx」
//   i=0 'a'(镜像'z'): d['z']空 -> 压入 d['a']=[0]
//   i=1 'c'(镜像'x'): d['x']空 -> 压入 d['c']=[1]
//   i=2 'z'(镜像'a'): 弹出 d['a']->j=0, ans += 2-0 = 2
//   i=3 'z'(镜像'a'): d['a']空 -> 压入 d['z']=[3]
//   i=4 'x'(镜像'c'): 弹出 d['c']->j=1, ans += 4-1 = 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度，每个下标至多入栈和出栈一次。
// 空间复杂度：O(n)，哈希表与各字符栈最多存储 n 个下标。
// ============================================================================
// clang-format on

class Solution {
    public long calculateScore(String s) {
        Map<Character, List<Integer>> d = new HashMap<>(26);
        int n = s.length();
        long ans = 0;
        for (int i = 0; i < n; ++i) {
            char x = s.charAt(i);
            // 计算当前字符 x 的镜像字符 y
            char y = (char) ('a' + 'z' - x);
            if (d.containsKey(y)) {
                var ls = d.get(y);
                // 弹出最近的未标记镜像下标 j 并累加得分 i - j
                int j = ls.remove(ls.size() - 1);
                if (ls.isEmpty()) {
                    d.remove(y);
                }
                ans += i - j;
            } else {
                // 未找到可配对镜像时将当前下标压入 x 的列表末尾
                d.computeIfAbsent(x, k -> new ArrayList<>()).add(i);
            }
        }
        return ans;
    }
}
