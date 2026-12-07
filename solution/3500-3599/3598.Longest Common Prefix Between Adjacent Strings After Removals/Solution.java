// clang-format off
// ============================================================================
// 3598. 相邻字符串之间的最长公共前缀 - 方法一：有序集合
//
// 【算法思路】
// 预处理所有原始相邻字符串对 (i, i + 1) 的最长公共前缀长度，放入有序集合中以动态维护全局最大值。
// 枚举被移除的下标 i：移除 words[i] 会使相邻对 (i - 1, i) 和 (i, i + 1) 消失，同时产生新的相邻对 (i - 1, i + 1)。
// 在有序集合中临时删除前两对、插入新的一对，读取集合最大值作为 answer[i]，随后撤销操作恢复现场。
//
// 【图示推演】
// 以 words = [「jump」, 「run」, 「run」, 「jump」, 「run」] 为例：
// 初始相邻 LCP：[0, 3, 0, 0]
// 删 i=0: 去(0,1)=0 -> 剩 [3,0,0], 最大值 3
// 删 i=1: 去(0,1)=0,(1,2)=3, 加(0,2)=0 -> 剩 [0,0,0], 最大值 0
// 删 i=3: 去(2,3)=0,(3,4)=0, 加(2,4)=3 -> 剩 [0,3,3], 最大值 3
//
// 【复杂度分析】
// 时间复杂度 O(L + n log n)，空间复杂度 O(n)，其中 L 为所有字符串总长度，n 为字符串数量。
// ============================================================================
// clang-format on

class Solution {
    private final TreeMap<Integer, Integer> tm = new TreeMap<>();
    private String[] words;
    private int n;

    public int[] longestCommonPrefix(String[] words) {
        n = words.length;
        this.words = words;
        for (int i = 0; i + 1 < n; ++i) {
            // 预处理所有初始相邻字符串对的 LCP 并加入 TreeMap
            tm.merge(calc(words[i], words[i + 1]), 1, Integer::sum);
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            // 移除 words[i]：删除受影响的相邻对并加入新相邻对 (i-1, i+1)
            remove(i, i + 1);
            remove(i - 1, i);
            add(i - 1, i + 1);
            // 读取当前 TreeMap 中的最大键作为 answer[i]
            ans[i] = !tm.isEmpty() && tm.lastKey() > 0 ? tm.lastKey() : 0;
            // 回滚现场，恢复原始相邻对的 LCP
            remove(i - 1, i + 1);
            add(i - 1, i);
            add(i, i + 1);
        }
        return ans;
    }

    private void add(int i, int j) {
        if (i >= 0 && i < n && j >= 0 && j < n) {
            tm.merge(calc(words[i], words[j]), 1, Integer::sum);
        }
    }

    private void remove(int i, int j) {
        if (i >= 0 && i < n && j >= 0 && j < n) {
            int x = calc(words[i], words[j]);
            if (tm.merge(x, -1, Integer::sum) == 0) {
                tm.remove(x);
            }
        }
    }

    private int calc(String s, String t) {
        int m = Math.min(s.length(), t.length());
        for (int k = 0; k < m; ++k) {
            if (s.charAt(k) != t.charAt(k)) {
                return k;
            }
        }
        return m;
    }
}