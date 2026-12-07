// ============================================================================
// 473. 火柴拼正方形 - 方法一：降序排序 + 回溯剪枝
//
// 【题目描述】
// 你将得到一个整数数组 matchsticks ，其中 matchsticks[i] 是第 i 个火柴棒的长度。你要用 所有的火柴棍 拼成一个正方形。你 不能折断 任何一根火柴棒，但你可以把它们连在一起，而且每根火柴棒必须 使用一次 。
//
// 如果你能使这个正方形，则返回 true ，否则返回 false 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: matchsticks = [1,1,2,2,2]
// 输出: true
// 解释: 能拼成一个边长为2的正方形，每边两根火柴。
//
// 示例 2:
//
// 输入: matchsticks = [3,3,3,3,4]
// 输出: false
// 解释: 不能用所有火柴拼成一个正方形。
//
// 提示:
//
// - 1 <= matchsticks.length <= 15
//
// - 1 <= matchsticks[i] <= 10^8
//
// 【算法思路】
// 先计算所有火柴总长 s，若不能被 4 整除或最长火柴大于目标边长 x = s / 4，直接返回 false。
// 将火柴按长度从大到小排序，优先放置较长火柴以尽早触发长度超限剪枝。维护长度为 4 的数组 edges 记录当前正方形四条边已填入的长度。
// DFS 枚举第 u 根火柴放入第 i 条边（0 <= i < 4）：剪枝一，若 edges[i] + matchsticks[u] > x 则跳过；剪枝二，若 edges[i] == edges[i - 1]，说明前一条等长边已经尝试失败过，跳过当前对称边以避免重复搜索。
//
// 【图示推演】
// 以 matchsticks = [1, 1, 2, 2, 2] 为例，总和 8，目标边长 x = 2：
// 降序排列: [2, 2, 2, 1, 1]
// u=0(2): 放边0 -> edges=[2,0,0,0]
// u=1(2): 边0超限，放边1 -> edges=[2,2,0,0]
// u=2(2): 放边2 -> edges=[2,2,2,0]
// u=3(1), u=4(1): 均只能放入边3 -> edges=[2,2,2,2]，全部用完返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(4^n)，每根火柴最多尝试 4 条边，经降序与同长边去重剪枝后实际远小于上界。
// 空间复杂度：O(n)，递归栈深度为火柴数量 n。
// ============================================================================

impl Solution {
    pub fn makesquare(matchsticks: Vec<i32>) -> bool {
        let mut matchsticks = matchsticks;

        fn dfs(matchsticks: &Vec<i32>, edges: &mut [i32; 4], u: usize, x: i32) -> bool {
            if u == matchsticks.len() {
                return true;
            }
            for i in 0..4 {
                // 对称性剪枝：跳过与前一条边当前长度完全相同的边
                if i > 0 && edges[i - 1] == edges[i] {
                    continue;
                }
                edges[i] += matchsticks[u];
                // 放入当前火柴后未超边长限制，则继续递归放置下一根
                if edges[i] <= x && dfs(matchsticks, edges, u + 1, x) {
                    return true;
                }
                edges[i] -= matchsticks[u];
            }
            false
        }

        let sum: i32 = matchsticks.iter().sum();
        if sum % 4 != 0 {
            return false;
        }
        // 逆序排列火柴棒，优先处理较长的火柴以加速剪枝
        matchsticks.sort_by(|x, y| y.cmp(x));
        let mut edges = [0; 4];

        dfs(&matchsticks, &mut edges, 0, sum / 4)
    }
}
