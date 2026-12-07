// clang-format off
// ============================================================================
// 3846. 使用单指输入字符串的总距离 - 方法一：模拟
// 【算法思路】
// 键盘布局固定为三行，先预处理出每个小写字母对应的网格坐标 (row, col) 存入哈希表 pos。
// 手指初始位于字符「a」处，顺序遍历字符串 s，累加相邻两次按键的曼哈顿距离 |x1 - x2| + |y1 - y2|，并更新当前位置。
// 【图示推演】
// 以 s = 「hello」为例，起点 pre = 「a」(1,0)：
//   a(1,0) -> h(1,5) : |1-1| + |0-5| = 5
//   h(1,5) -> e(0,2) : |1-0| + |5-2| = 4
//   e(0,2) -> l(1,8) : |0-1| + |2-8| = 7
//   l(1,8) -> l(1,8) : |1-1| + |8-8| = 0
//   l(1,8) -> o(0,8) : |1-0| + |8-8| = 1  ==> 总距离 = 5+4+7+0+1 = 17
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度；空间复杂度：O(|Σ|)，|Σ| = 26。
// ============================================================================
// clang-format on

class Solution {
    // 静态哈希表缓存 26 个字母的键盘坐标
    private static final Map<Character, int[]> pos = new HashMap<>();

    static {
        String[] keys = {"qwertyuiop", "asdfghjkl", "zxcvbnm"};
        for (int i = 0; i < keys.length; i++) {
            for (int j = 0; j < keys[i].length(); j++) {
                // 记录按键字符对应的 (行, 列) 坐标
                pos.put(keys[i].charAt(j), new int[] {i, j});
            }
        }
    }

    public int totalDistance(String s) {
        // 手指初始位置在字母「a」
        char pre = 'a';
        int ans = 0;

        for (char cur : s.toCharArray()) {
            int[] p1 = pos.get(pre);
            int[] p2 = pos.get(cur);
            // 累加从 pre 移动到 cur 的曼哈顿距离
            ans += Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1]);
            // 更新手指当前位置
            pre = cur;
        }

        return ans;
    }
}