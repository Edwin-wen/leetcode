// ============================================================================
// 573. 松鼠模拟 - 方法一：数学（枚举首颗坚果）
//
// 【题目描述】
// 给你两个整数 height 和 width ，代表一个大小为 height x width 的花园。你还得到了以下信息：
//
// - 一个数组 tree ，其中 tree = [tree_r, tree_c] 是花园中树的位置，
//
// - 一个数组 squirrel ，其中 squirrel = [squirrel_r, squirrel_c] 是花园中松鼠的位置，
//
// - 一个数组 nuts ，其中 nuts[i] = [nut_ir, nut_ic] 是花园中第 i^th 个坚果的位置。
//
// 松鼠一次最多只能携带一个坚果，并且能够向上、下、左、右四个方向移动到相邻的单元格。
//
// 返回松鼠收集所有坚果并逐一放在树下的 最小距离 。
//
// 距离 是指移动的次数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：height = 5, width = 7, tree = [2,2], squirrel = [4,4], nuts = [[3,0], [2,5]]
// 输出：12
// 解释：为实现最小的距离，松鼠应该先摘 [2, 5] 位置的坚果。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：height = 1, width = 3, tree = [0,1], squirrel = [0,0], nuts = [[0,2]]
// 输出：3
//
// 提示：
//
// - 1 <= height, width <= 100
//
// - tree.length == 2
//
// - squirrel.length == 2
//
// - 1 <= nuts.length <= 5000
//
// - nuts[i].length == 2
//
// - 0 <= tree_r, squirrel_r, nut_ir <= height
//
// - 0 <= tree_c, squirrel_c, nut_ic <= width
//
// 【算法思路】
// 除第一颗坚果外，其余每颗坚果都必须从树出发拾取再送回树下，往返贡献两倍树距。
// 若所有坚果往返树的总距离为 s，选某颗坚果作为首颗时可省去一趟该坚果到树的距离 a、改走松鼠到该坚果的距离 b，
// 因此总步数为 s - a + b，枚举所有坚果取 s - a + b 的最小值即可。
//
// 【图示推演】
//   tree=(2,2), squirrel=(4,4), nuts=[[3,0],[2,5]]
//   树距之和 = 3 + 3 = 6 -> 基准往返总长 s = 12
//   先摘 [3,0]: a=3, b=5 -> 总步数 = 12 - 3 + 5 = 14
//   先摘 [2,5]: a=3, b=3 -> 总步数 = 12 - 3 + 3 = 12  => 最小为 12
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为坚果数量。
// ============================================================================

impl Solution {
    pub fn min_distance(
        height: i32,
        width: i32,
        tree: Vec<i32>,
        squirrel: Vec<i32>,
        nuts: Vec<Vec<i32>>,
    ) -> i32 {
        let (tr, tc) = (tree[0], tree[1]);
        let (sr, sc) = (squirrel[0], squirrel[1]);
        // 先求全部坚果到树位置的曼哈顿距离总和再乘 2
        let s: i32 = nuts
            .iter()
            .map(|nut| (nut[0] - tr).abs() + (nut[1] - tc).abs())
            .sum::<i32>()
            * 2;

        let mut ans = i32::MAX;
        // 遍历每颗坚果作为第一站，计算差值调整后的总步数
        for nut in &nuts {
            let a = (nut[0] - tr).abs() + (nut[1] - tc).abs();
            let b = (nut[0] - sr).abs() + (nut[1] - sc).abs();
            // 保留最小的 s - a + b 作为答案
            ans = ans.min(s - a + b);
        }

        ans
    }
}
