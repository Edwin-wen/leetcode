// ============================================================================
// 341. 扁平化嵌套列表迭代器 - 方法一：构造期 DFS 扁平化
//
// 【算法思路】
// 嵌套列表 NestedInteger 可视为一棵多叉树：整数节点对应叶子，子列表节点对应内部节点。
// 在迭代器构造函数中直接执行一次深度优先搜索（DFS），按从左到右的顺序收集所有整数叶子节点存入数组 nums，并维护游标 i。
// 此后每次调用 hasNext() 和 next() 只需在 O(1) 时间内移动并判断数组下标即可。
//
// 【图示推演】
// 以 nestedList = [1, [4, [6]]] 为例：
//   树形结构: 根 -> [1, 列表A]
//                    列表A -> [4, 列表B]
//                               列表B -> [6]
//   构造期 DFS 收集叶子序列: nums = [1, 4, 6], 游标 i = -1
//   依次 next() 返回: 1 -> 4 -> 6, 随后 hasNext() 返回 false
//
// 【复杂度分析】
// 时间复杂度：构造耗时 O(N)，其中 N 为嵌套列表元素总个数；每次 next() 与 hasNext() 均为 O(1)。
// 空间复杂度：O(N)，用于保存扁平化后的整数列表及递归栈。
//
// 【语言实现说明】
// Rust 版使用模式匹配 NestedInteger 枚举展开元素，游标 i 从 0 起算（先读后加），其余语言从 -1 起算。
// ============================================================================

// #[derive(Debug, PartialEq, Eq)]
// pub enum NestedInteger {
//   Int(i32),
//   List(Vec<NestedInteger>)
// }
struct NestedIterator {
    nums: Vec<i32>,
    i: usize,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl NestedIterator {
    fn new(nested_list: Vec<NestedInteger>) -> Self {
        let mut nums = Vec::new();
        Self::dfs(&nested_list, &mut nums);
        NestedIterator { nums, i: 0 }
    }

    fn next(&mut self) -> i32 {
        // 读取当前游标指向的整数并将游标后移
        let result = self.nums[self.i];
        self.i += 1;
        result
    }

    fn has_next(&self) -> bool {
        // 检查游标是否未越界
        self.i < self.nums.len()
    }

    fn dfs(nested_list: &Vec<NestedInteger>, nums: &mut Vec<i32>) {
        for ni in nested_list {
            // 通过模式匹配区分整数叶子与嵌套列表
            match ni {
                NestedInteger::Int(x) => nums.push(*x),
                // 遇到子列表时递归收集整数
                NestedInteger::List(list) => Self::dfs(list, nums),
            }
        }
    }
}
