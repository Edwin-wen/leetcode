// clang-format off
// ============================================================================
// 2337. 移动片段得到字符串 - 方法一：提取非空位序列 + 下标校验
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
// 由于 'L' 只能向左移动、'R' 只能向右移动，且两者无法互相穿过，因此去掉所有 '_' 后，start 与 target 剩余字符的相对顺序必须完全一致。
// 分别提取 start 与 target 中所有 'L'/'R' 及其原始下标构成列表 a、b；若长度不同或对应字符不同则返回 false。
// 对每对对应字符：若为 'L' 且原下标 i < 目标下标 j（需右移，非法）或为 'R' 且原下标 i > 目标下标 j（需左移，非法），返回 false；否则返回 true。
// 【图示推演】
// start  = 「_L__R__R_」 -> a = [('L',1), ('R',4), ('R',7)]
// target = 「L______RR」 -> b = [('L',0), ('R',7), ('R',8)]
// 逐对校验: 'L': 1>=0(合法); 'R': 4<=7(合法); 'R': 7<=8(合法) => 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，分别扫描两串并线性校验。
// 空间复杂度：O(n)，存储非空位字符及其下标列表。
// ============================================================================
// clang-format on

class Solution {
    public boolean canChange(String start, String target) {
        List<int[]> a = f(start);
        List<int[]> b = f(target);
        if (a.size() != b.size()) {
            return false;
        }
        for (int i = 0; i < a.size(); ++i) {
            int[] x = a.get(i);
            int[] y = b.get(i);
            // 去掉空位后的字符序列必须完全匹配
            if (x[0] != y[0]) {
                return false;
            }
            // L 只能向左移动，原下标 < 目标下标则非法
            if (x[0] == 1 && x[1] < y[1]) {
                return false;
            }
            // R 只能向右移动，原下标 > 目标下标则非法
            if (x[0] == 2 && x[1] > y[1]) {
                return false;
            }
        }
        return true;
    }

    private List<int[]> f(String s) {
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == 'L') {
                res.add(new int[] {1, i});
            } else if (s.charAt(i) == 'R') {
                res.add(new int[] {2, i});
            }
        }
        return res;
    }
}