// ============================================================================
// 1007. 行相等的最少多米诺旋转 - 方法一：贪心
// 【算法思路】
// 若最终能让某一行全部等于同一个值 x，则第一张骨牌必须能提供 x，因此 x 只能是 tops[0] 或 bottoms[0]。
// 定义 f(x) 计算将某一行全变为 x 的最少旋转次数：遍历所有骨牌，若存在某列上下均不等于 x 则无解（返回 n + 1）；否则分别统计上下行已等于 x 的数量 cnt1、cnt2，最少旋转次数为 n - max(cnt1, cnt2)。取 min(f(tops[0]), f(bottoms[0])) 即可。
// 【图示推演】
// 示例：tops = [2, 1, 2, 4, 2, 2], bottoms = [5, 2, 6, 2, 3, 2]
//   f(tops[0]=2): 每列均含 2，cnt1=4, cnt2=3 -> 6 - max(4, 3) = 2
//   f(bottoms[0]=5): 第 1 列 (1, 2) 不含 5 -> 返回无解 (7)
//   最终答案 min(2, 7) = 2
// 【复杂度分析】
// 时间复杂度：O(n)，最多扫描数组两遍。空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn min_domino_rotations(tops: Vec<i32>, bottoms: Vec<i32>) -> i32 {
        let n = tops.len() as i32;
        let f = |x: i32| -> i32 {
            let mut cnt1 = 0;
            let mut cnt2 = 0;
            for i in 0..n as usize {
                // 某列上下均不等于 x，说明无法统一为 x
                if tops[i] != x && bottoms[i] != x {
                    return n + 1;
                }
                if tops[i] == x {
                    cnt1 += 1;
                }
                if bottoms[i] == x {
                    cnt2 += 1;
                }
            }
            // 最少旋转次数为 n 减去上下行中 x 出现次数的较大值
            n - cnt1.max(cnt2)
        };

        // 仅需对第一张牌的两个点数分别求解取最小值
        let ans = f(tops[0]).min(f(bottoms[0]));
        if ans > n {
            -1
        } else {
            ans
        }
    }
}
