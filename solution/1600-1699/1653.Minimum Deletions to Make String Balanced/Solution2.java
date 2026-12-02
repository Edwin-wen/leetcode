// clang-format off
// ============================================================================
// 1653. 使字符串平衡的最少删除次数 - 方法二：枚举 + 前缀和
//
// 【算法思路】
// 平衡字符串等价于存在一个分界点，左侧全部保留 'a'（删除所有 'b'），右侧全部保留 'b'（删除所有 'a'）。
// 先统计字符串中 'a' 的总数 ra，再从左到右枚举分界位置，维护左侧 'b' 的个数 lb 和右侧 'a' 的个数 ra，
// 每一步更新最小删除次数 ans = min(ans, lb + ra)。
//
// 【图示推演】
// 示例：s = 「aababbab」，初始 lb=0, ra=4
//   c='a': ra=3, lb+ra=3, lb=0
//   c='a': ra=2, lb+ra=2, lb=0
//   c='b': ra=2, lb+ra=2, lb=1
//   c='a': ra=1, lb+ra=2, lb=1
//   c='b': ra=1, lb+ra=2, lb=2
//   c='b': ra=1, lb+ra=3, lb=3
//   c='a': ra=0, lb+ra=3, lb=3
//   c='b': ra=0, lb+ra=3, lb=4 -> 最小值 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，遍历字符串两次。
// 空间复杂度：O(1)，仅使用常数个计数变量。
// ============================================================================
// clang-format on

class Solution {
    public int minimumDeletions(String s) {
        int lb = 0, ra = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == 'a') {
                // 先统计整个字符串中 'a' 的总个数 ra
                ++ra;
            }
        }
        int ans = n;
        for (int i = 0; i < n; ++i) {
            // 当前字符移出右侧，若为 'a' 则减少 ra
            ra -= (s.charAt(i) == 'a' ? 1 : 0);
            // 更新以当前位置为分界时的最少删除次数 lb + ra
            ans = Math.min(ans, lb + ra);
            lb += (s.charAt(i) == 'b' ? 1 : 0);
        }
        return ans;
    }
}