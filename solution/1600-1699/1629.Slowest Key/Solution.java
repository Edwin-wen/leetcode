// clang-format off
// ============================================================================
// 1629. 按键持续时间最长的键 - 方法一：一次遍历
// 【算法思路】
// 第 0 次按键持续时间为 releaseTimes[0]，第 i（i >= 1）次按键持续时间为 releaseTimes[i] - releaseTimes[i - 1]。
// 初始化最长持续时间 mx = releaseTimes[0] 与答案字符 ans = keysPressed[0]，线性遍历后续每次按键：若当前时长 d > mx，或 d == mx 且当前按键字典序更大，则更新 mx 和 ans。
// 【图示推演】
// 以 releaseTimes = [9, 29, 49, 50], keysPressed = 「cbcd」 为例：
// i=0: 'c', d=9 -> mx=9, ans='c'
// i=1: 'b', d=29-9=20 > 9 -> mx=20, ans='b'
// i=2: 'c', d=49-29=20 == 20 且 'c' > 'b' -> ans='c'；i=3: 'd', d=1 -> 最终返回 'c'
// 【复杂度分析】
// 时间复杂度：O(n)，单次线性扫描数组。
// 空间复杂度：O(1)，仅使用常数级变量。
// ============================================================================
// clang-format on

class Solution {
    public char slowestKey(int[] releaseTimes, String keysPressed) {
        char ans = keysPressed.charAt(0);
        int mx = releaseTimes[0];
        for (int i = 1; i < releaseTimes.length; ++i) {
            // 计算第 i 次按键持续时长
            int d = releaseTimes[i] - releaseTimes[i - 1];
            // 时长更大或时长相同且字典序更大时更新最优键
            if (d > mx || (d == mx && keysPressed.charAt(i) > ans)) {
                mx = d;
                ans = keysPressed.charAt(i);
            }
        }
        return ans;
    }
}