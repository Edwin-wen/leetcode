// clang-format off
// ============================================================================
// 365. 水壶问题 - 方法一：状态空间搜索（DFS）
//
// 【算法思路】
// 将两个水壶当前的水量 (i, j) 视为一个状态，从初始状态 (0, 0) 出发进行深度优先搜索，并用哈希集合 vis 记录已访问状态防止无限循环。
// 对于状态 (i, j)，若满足 i == z、j == z 或 i + j == z，则说明可以准确量出 target 升水，直接返回 true。
// 否则，从当前状态可转移到 6 种后继状态：
// 1）装满壶 1：(x, j)；2）装满壶 2：(i, y)；
// 3）清空壶 1：(0, j)；4）清空壶 2：(i, 0)；
// 5）壶 1 倒入壶 2：转移量 a = min(i, y - j)，得到 (i - a, j + a)；
// 6）壶 2 倒入壶 1：转移量 b = min(j, x - i)，得到 (i + b, j - b)。
//
// 【图示推演】
// 示例 x = 3, y = 5, target = 4：
//   (0,0) --装满y--> (0,5) --y倒x--> (3,2) --清空x--> (0,2)
//   --y倒x--> (2,0) --装满y--> (2,5) --y倒x--> (3,4)
//   此时 j = 4 == target，返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(xy)，实际每次状态至少有一壶为空或满，可达状态数为 O(x + y)；空间复杂度：O(x + y)，用于 visited 集合与搜索栈。
//
// 【语言实现说明】
// Java 版本通过 f(i, j) = i * 1000000L + j 将二维状态无冲突编码为 long，直接存入 HashSet<Long> 中实现去重。
// ============================================================================
// clang-format on

class Solution {
    private Set<Long> vis = new HashSet<>();
    private int x, y, z;

    public boolean canMeasureWater(int jug1Capacity, int jug2Capacity, int targetCapacity) {
        x = jug1Capacity;
        y = jug2Capacity;
        z = targetCapacity;
        return dfs(0, 0);
    }

    private boolean dfs(int i, int j) {
        long st = f(i, j);
        // 状态编码后加入 vis，若已存在则说明重复访问并剪枝
        if (!vis.add(st)) {
            return false;
        }
        // 任一壶单独盛水或两壶合计水量等于 target 则成功
        if (i == z || j == z || i + j == z) {
            return true;
        }
        if (dfs(x, j) || dfs(i, y) || dfs(0, j) || dfs(i, 0)) {
            return true;
        }
        // 计算相互倾倒时最多能转移的水量，取余量与空余容量较小值
        int a = Math.min(i, y - j);
        int b = Math.min(j, x - i);
        return dfs(i - a, j + a) || dfs(i + b, j - b);
    }

    private long f(int i, int j) {
        // 将二维状态 (i, j) 压缩映射为唯一的 64 位长整数
        return i * 1000000L + j;
    }
}