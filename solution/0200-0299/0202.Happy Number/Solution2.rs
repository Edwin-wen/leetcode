// ============================================================================
// 202. 快乐数 - 方法二：快慢指针（Floyd 判圈）
//
// 【算法思路】
// 各位平方和变换构成一个隐式的有向功能图（每个节点出度为 1），快乐数判断等价于检测该序列是否成环且环节点为 1。
// 利用 Floyd 快慢指针：慢指针 slow 每次走一步 next(slow)，快指针 fast 每次走两步 next(next(fast))。
// 若序列最终到 1，则快指针先到 1 并停留在 1 等候慢指针相遇；若陷入非 1 环，二者终将在环内相遇。只需判断相遇值是否为 1。
//
// 【图示推演】
// 例：n = 19 (到达 1 后自环 1 -> 1 -> 1)
//   初始：slow = 19, fast = 82
//   第1步：slow = 82, fast = 100
//   第2步：slow = 68, fast = 1
//   第3步：slow = 100, fast = 1
//   第4步：slow = 1, fast = 1 -> 相遇，且值为 1，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(log n)，进环和环内追及步数均为 O(log n) 级别。
// 空间复杂度：O(1)，无需哈希表，仅使用两个整型指针变量。
// ============================================================================

impl Solution {
    pub fn is_happy(n: i32) -> bool {
        // 闭包计算下一轮各位平方和
        let get_next = |mut n: i32| {
            let mut res = 0;
            while n != 0 {
                res += (n % 10).pow(2);
                n /= 10;
            }
            res
        };
        let mut slow = n;
        // fast 初始化为 get_next(n)，与 slow 错开一步
        let mut fast = get_next(n);
        // Floyd 判圈循环：slow 走 1 步，fast 走 2 步
        while slow != fast {
            slow = get_next(slow);
            fast = get_next(get_next(fast));
        }
        // 相遇值为 1 时返回 true
        slow == 1
    }
}
