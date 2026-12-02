// clang-format off
// ============================================================================
// 679. 24 点游戏 - 方法一：回溯递归（DFS 枚举操作数与运算符）
//
// 【算法思路】
// 只有 4 张牌，通过加减乘除与任意括号组合计算 24。任意合法的带括号四则表达式，总能看作先把其中两个数字取出做一次二元运算得到 1 个新数，使数字总数从 4 降为 3、再降为 2、最终降为 1。
// 因此将初始 4 个整数转为浮点数后递归 dfs(nums)：
// 1) 递归基：当 nums.size() == 1 时，因浮点除法存在舍入误差，判断 |nums[0] - 24| < 1e-6 是否成立；
// 2) 递归步：枚举有序下标对 (i, j)（i != j）作为左右操作数，把其余 n - 2 个数保留进新列表 nxt；随后对 4 种运算符 (+, -, *, /) 分别计算 nums[i] op nums[j]（除法时跳过除数接近 0 的情况），将结果追加进 nxt 后递归调用 dfs(nxt)，一旦成功立即返回 true。
//
// 【图示推演】
// 示例：cards = [4, 1, 8, 7]
// 选 (8, 4) 做 '-' -> 得 4，剩余 [1, 7, 4]
// 选 (7, 1) 做 '-' -> 得 6，剩余 [4, 6]
// 选 (4, 6) 做 '*' -> 得 24，剩余 [24] -> |24 - 24| < 1e-6 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(1)，输入规模固定为 4 张牌，总状态数至多 4*3*4 * 3*2*4 * 2*1*4 = 9216 种分支。
// - 空间复杂度：O(1)，递归深度最多为 3 层，每层新建的列表长度不超过 4。
// ============================================================================
// clang-format on

class Solution {
    private final char[] ops = {'+', '-', '*', '/'};

    public boolean judgePoint24(int[] cards) {
        List<Double> nums = new ArrayList<>();
        for (int num : cards) {
            nums.add((double) num);
        }
        return dfs(nums);
    }

    private boolean dfs(List<Double> nums) {
        int n = nums.size();
        // 仅剩最后一个数时，按 1e-6 浮点容差判定是否为 24
        if (n == 1) {
            return Math.abs(nums.get(0) - 24) < 1e-6;
        }
        boolean ok = false;
        // 枚举有序两数下标 i != j，并将剩余数字存入 nxt
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (i != j) {
                    List<Double> nxt = new ArrayList<>();
                    for (int k = 0; k < n; ++k) {
                        if (k != i && k != j) {
                            nxt.add(nums.get(k));
                        }
                    }
                    for (char op : ops) {
                        switch (op) {
                            case '/' -> {
                                // 跳过除数为 0 的非法除法操作
                                if (nums.get(j) == 0) {
                                    continue;
                                }
                                nxt.add(nums.get(i) / nums.get(j));
                            }
                            case '*' -> {
                                nxt.add(nums.get(i) * nums.get(j));
                            }
                            case '+' -> {
                                nxt.add(nums.get(i) + nums.get(j));
                            }
                            case '-' -> {
                                nxt.add(nums.get(i) - nums.get(j));
                            }
                        }
                        // 把运算结果并入序列继续 DFS，成功则剪枝返回，失败则回溯移除
                        ok |= dfs(nxt);
                        if (ok) {
                            return true;
                        }
                        nxt.remove(nxt.size() - 1);
                    }
                }
            }
        }
        return ok;
    }
}