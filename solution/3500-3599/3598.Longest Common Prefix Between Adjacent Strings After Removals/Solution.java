// clang-format off
// ============================================================================
// 3598. 相邻字符串之间的最长公共前缀 - 方法一：有序集合
//
// 【题目描述】
// 给你一个字符串数组 words，对于范围 [0, words.length - 1] 内的每个下标 i，执行以下步骤：
//
// - 从 words 数组中移除下标 i 处的元素。
//
// - 计算修改后的数组中所有 相邻对 之间的 最长公共前缀 的长度。
//
// 返回一个数组 answer，其中 answer[i] 是移除下标 i 后，相邻对之间最长公共前缀的长度。如果 不存在 相邻对，或者 不存在 公共前缀，则 answer[i] 应为 0。
//
// 字符串的前缀是从字符串的开头开始延伸到任意位置的子字符串。
//
// 示例 1：
//
// 输入： words = ["jump","run","run","jump","run"]
//
// 输出： [3,0,0,3,3]
//
// 解释：
//
// - 移除下标 0：
//
// - words 变为 ["run", "run", "jump", "run"]
//
// - 最长的相邻对是 ["run", "run"]，其公共前缀为 "run"（长度为 3）
//
// - 移除下标 1：
//
// - words 变为 ["jump", "run", "jump", "run"]
//
// - 没有相邻对有公共前缀（长度为 0）
//
// - 移除下标 2：
//
// - words 变为 ["jump", "run", "jump", "run"]
//
// - 没有相邻对有公共前缀（长度为 0）
//
// - 移除下标 3：
//
// - words 变为 ["jump", "run", "run", "run"]
//
// - 最长的相邻对是 ["run", "run"]，其公共前缀为 "run"（长度为 3）
//
// - 移除下标 4：
//
// - words 变为 ["jump", "run", "run", "jump"]
//
// - 最长的相邻对是 ["run", "run"]，其公共前缀为 "run"（长度为 3）
//
// 示例 2：
//
// 输入： words = ["dog","racer","car"]
//
// 输出： [0,0,0]
//
// 解释：
//
// - 移除任意下标都会导致答案为 0。
//
// 提示：
//
// - 1 <= words.length <= 10^5
//
// - 1 <= words[i].length <= 10^4
//
// - words[i] 仅由小写英文字母组成。
//
// - words[i] 的长度总和不超过 10^5。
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