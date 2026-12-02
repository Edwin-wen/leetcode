// ============================================================================
// 87. 扰乱字符串 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j, k) 表示 s1 从下标 i 开始、长度为 k 的子串，能否通过扰乱变换为 s2 从下标 j 开始、长度为 k 的子串。
// 当 k == 1 时直接比较 s1[i] == s2[j]；当 k > 1 时枚举左侧切分长度 h（1 <= h < k），有两种合法对应：不交换两段，要求 dfs(i, j, h) 与 dfs(i+h, j+h, k-h) 同时成立；交换两段，要求 dfs(i, j+k-h, h) 与 dfs(i+h, j, k-h) 同时成立。使用三维缓存记录中间状态避免重复搜索。
//
// 【图示推演】
// 示例：s1 = 「great」, s2 = 「rgeat」(n = 5)
// dfs(0, 0, 5) 枚举切分长度 h = 2：
//   不交换情况：s1[0..2)=「gr」 vs s2[0..2)=「rg」，s1[2..5)=「eat」 vs s2[2..5)=「eat」
//   ├─ dfs(0, 0, 2) 枚举 h=1 尝试交换：
//   │    s1[0]=「g」 == s2[1]=「g」 且 s1[1]=「r」 == s2[0]=「r」 -> true
//   └─ dfs(2, 2, 3) 递归不交换匹配 「eat」 与 「eat」 -> true
// 两段均为 true，故 dfs(0, 0, 5) 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n^4)，三维状态共 O(n^3) 个，每个状态至多枚举 O(n) 个分割点；空间复杂度：O(n^3)。
// ============================================================================

public class Solution {
    private string s1;
    private string s2;
    private int[,,] f;

    public bool IsScramble(string s1, string s2) {
        int n = s1.Length;
        this.s1 = s1;
        this.s2 = s2;
        f = new int[n, n, n + 1];
        return dfs(0, 0, n);
    }

    private bool dfs(int i, int j, int k) {
        // f 为 0 表示未计算，1 表示可扰乱，-1 表示不可扰乱
        if (f[i, j, k] != 0) {
            return f[i, j, k] == 1;
        }
        // 区间长度为 1 时直接比对单字符是否相等
        if (k == 1) {
            return s1[i] == s2[j];
        }
        for (int h = 1; h < k; ++h) {
            // 枚举切分长度 h，检验不交换两段时能否分别匹配
            if (dfs(i, j, h) && dfs(i + h, j + h, k - h)) {
                f[i, j, k] = 1;
                return true;
            }
            // 检验交换两段后交叉区间能否分别匹配
            if (dfs(i, j + k - h, h) && dfs(i + h, j, k - h)) {
                f[i, j, k] = 1;
                return true;
            }
        }
        f[i, j, k] = -1;
        return false;
    }
}
