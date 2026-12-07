// clang-format off
// ============================================================================
// 2337. 移动片段得到字符串 - 方法二：双指针（O(1) 空间优化）
// 【题目描述】
// 给你两个字符串 start 和 target ，长度均为 n 。每个字符串 仅 由字符 'L'、'R' 和 '_' 组成，其中：
//
// - 字符 'L' 和 'R' 表示片段，其中片段 'L' 只有在其左侧直接存在一个 空位 时才能向 左 移动，而片段 'R' 只有在其右侧直接存在一个 空位 时才能向 右 移动。
//
// - 字符 '_' 表示可以被 任意 'L' 或 'R' 片段占据的空位。
//
// 如果在移动字符串 start 中的片段任意次之后可以得到字符串 target ，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：start = "_L__R__R_", target = "L______RR"
// 输出：true
// 解释：可以从字符串 start 获得 target ，需要进行下面的移动：
// - 将第一个片段向左移动一步，字符串现在变为 "L___R__R_" 。
// - 将最后一个片段向右移动一步，字符串现在变为 "L___R___R" 。
// - 将第二个片段向右移动三步，字符串现在变为 "L______RR" 。
// 可以从字符串 start 得到 target ，所以返回 true 。
//
// 示例 2：
//
// 输入：start = "R_L_", target = "__LR"
// 输出：false
// 解释：字符串 start 中的 'R' 片段可以向右移动一步得到 "_RL_" 。
// 但是，在这一步之后，不存在可以移动的片段，所以无法从字符串 start 得到 target 。
//
// 示例 3：
//
// 输入：start = "_R", target = "R_"
// 输出：false
// 解释：字符串 start 中的片段只能向右移动，所以无法从字符串 start 得到 target 。
//
// 提示：
//
// - n == start.length == target.length
//
// - 1 <= n <= 10^5
//
// - start 和 target 由字符 'L'、'R' 和 '_' 组成
//
// 【算法思路】
// 在方法一的基础上省去额外列表：使用双指针 i、j 分别在 start 和 target 上同步跳过 '_'。
// 若两指针同时到达末尾则返回 true；若仅一方到达末尾或 start[i] != target[j] 则返回 false。
// 否则校验移动方向合法性：'L' 必须满足 i >= j，'R' 必须满足 i <= j，通过后双指针同步后移。
// 【图示推演】
// 例1: start = 「_L__R__R_」, target = 「L______RR」
//      同步跳过 '_': (1,'L')与(0,'L')合法 -> (4,'R')与(7,'R')合法 -> (7,'R')与(8,'R')合法 => true
// 例2: start = 「R_L_」, target = 「__LR」 -> i=0('R'), j=2('L') 不匹配 => false
// 【复杂度分析】
// 时间复杂度：O(n)，双指针各自最多遍历字符串一次。
// 空间复杂度：O(1)，仅使用常数级指针变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean canChange(String start, String target) {
        int n = start.length();
        int i = 0, j = 0;
        while (true) {
            // 双指针分别跳过两串中的 '_'
            while (i < n && start.charAt(i) == '_') {
                ++i;
            }
            while (j < n && target.charAt(j) == '_') {
                ++j;
            }
            if (i == n && j == n) {
                return true;
            }
            // 判断非空字符数量与对应字符是否匹配
            if (i == n || j == n || start.charAt(i) != target.charAt(j)) {
                return false;
            }
            // 校验 L 不可右移、R 不可左移的方向约束
            if (start.charAt(i) == 'L' && i < j || start.charAt(i) == 'R' && i > j) {
                return false;
            }
            ++i;
            ++j;
        }
    }
}