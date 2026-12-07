// clang-format off
// ============================================================================
// 2896. 执行操作使两个字符串相等 - 方法一：记忆化搜索
//
// 【算法思路】
// 每次操作都会同时反转两个字符，因此两串不同位置的个数 m 若为奇数则必然无解，直接返回 -1。
// 记录所有不同位置的下标数组 idx，定义 dfs(i, j) 表示消除 idx[i..j] 范围内所有差异的最小代价。
// 对区间端点有三种最优配对：两端用操作一配对（代价 x + dfs(i+1, j-1)），或左端与次左用操作二相邻传递配对（代价 idx[i+1]-idx[i] + dfs(i+2, j)），或右端与次右配对（代价 idx[j]-idx[j-1] + dfs(i, j-2)）。
//
// 【图示推演】
// 示例：s1 = 「1100011000」, s2 = 「0101001010」, x = 2
// 差异下标 idx = [0, 3, 5, 8] (m = 4)
// dfs(0, 3) 比较三种方案：
//   1. 两端配对 (0,8) 代价 2 + dfs(1,2)：(3,5) 相邻传递代价 2 => 总计 4
//   2. 左侧相邻 (0,3) 代价 3 + dfs(2,3)：(5,8) 代价 2 => 总计 5
//   3. 右侧相邻 (5,8) 代价 3 + dfs(0,1)：(0,3) 代价 2 => 总计 5  => 最优 4
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，记忆化状态数为 O(m^2) <= O(n^2)，每个状态 O(1) 转移。
// - 空间复杂度：O(n^2)，用于存储记忆化数组 f。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer> idx = new ArrayList<>();
    private Integer[][] f;
    private int x;

    public int minOperations(String s1, String s2, int x) {
        int n = s1.length();
        for (int i = 0; i < n; ++i) {
            if (s1.charAt(i) != s2.charAt(i)) {
                idx.add(i);
            }
        }
        int m = idx.size();
        // 不同位置个数为奇数时无解，直接返回 -1
        if (m % 2 == 1) {
            return -1;
        }
        this.x = x;
        f = new Integer[m][m];
        return dfs(0, m - 1);
    }

    private int dfs(int i, int j) {
        if (i > j) {
            return 0;
        }
        if (f[i][j] != null) {
            return f[i][j];
        }
        // 方案一：两端使用操作一（代价 x）配对
        f[i][j] = dfs(i + 1, j - 1) + x;
        // 方案二与方案三：左端或右端使用操作二相邻传递配对
        f[i][j] = Math.min(f[i][j], dfs(i + 2, j) + idx.get(i + 1) - idx.get(i));
        f[i][j] = Math.min(f[i][j], dfs(i, j - 2) + idx.get(j) - idx.get(j - 1));
        return f[i][j];
    }
}