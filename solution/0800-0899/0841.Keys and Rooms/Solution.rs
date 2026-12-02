// ============================================================================
// 841. 钥匙和房间 - 方法三：显式栈迭代 DFS
// 【算法思路】
// 当房间钥匙连成长链时，递归 DFS 的调用深度可达 n = 1000（在 Python 等语言中可能触发递归上限）。
// 改用显式栈 stk 模拟深度优先搜索：初始压入房间 0，每次弹出栈顶房间 i，若已访问则跳过，否则标记 vis[i] = true 并将 rooms[i] 中所有钥匙压入栈。
// 循环结束后检查是否所有房间均已被标记为已访问。
// 【图示推演】
// 以 rooms = [[1], [2], [3], []] 为例：
//   初始 stk=[0] -> 弹 0 压 1 -> 弹 1 压 2 -> 弹 2 压 3 -> 弹 3
//   vis = [true, true, true, true]，全部可达返回 true。
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个房间展开一次，每把钥匙入栈出栈一次。
// 空间复杂度：O(n + m)，用于访问标记数组与显式栈。
// ============================================================================

impl Solution {
    pub fn can_visit_all_rooms(rooms: Vec<Vec<i32>>) -> bool {
        let n = rooms.len();
        let mut is_open = vec![false; n];
        let mut keys = vec![0];
        while !keys.is_empty() {
            // 使用显式栈弹出待探索的房间编号
            let i = keys.pop().unwrap();
            if is_open[i] {
                continue;
            }
            is_open[i] = true;
            // 将该房间内的所有钥匙压入栈中
            rooms[i].iter().for_each(|&key| keys.push(key as usize));
        }
        // 检查是否所有房间都已被打开
        is_open.iter().all(|&v| v)
    }
}
