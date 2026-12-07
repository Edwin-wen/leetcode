// ============================================================================
// 421. 数组中两个数的最大异或值 - 方法一：0-1 前缀树（Trie）
//
// 【题目描述】
// 给你一个整数数组 nums ，返回 nums[i] XOR nums[j] 的最大运算结果，其中 0 ≤ i ≤ j < n 。
//
// 示例 1：
//
// 输入：nums = [3,10,5,25,2,8]
// 输出：28
// 解释：最大运算结果是 5 XOR 25 = 28.
//
// 示例 2：
//
// 输入：nums = [14,70,53,83,49,91,36,80,92,51,66,70]
// 输出：127
//
// 提示：
//
// - 1 <= nums.length <= 2 * 10^5
//
// - 0 <= nums[i] <= 2^31 - 1
//
// 【算法思路】
// 题目中所有元素满足 0 <= nums[i] < 2^31，可将每个数视作从第 30 位（最高位）到第 0 位（最低位）的 31 位 0-1 二进制串。
// 异或运算想要尽量大，应从最高位起优先取与当前位相反的比特（0 配 1 或 1 配 0 得 1）。
// 建立二叉树形态的 0-1 前缀树：插入每个数后（或全部插入后），再以每个数 x 从高位到低位在树中贪心查询——只要存在 children[v ^ 1] 分支就走相反位并将结果对应第 i 位置 1，否则只能沿同位分支向下。
//
// 【图示推演】
// 以 4 位简化演示 nums = [3(0011), 5(0101)] 插入与查询：
//            root
//            ╱
//           0
//          ╱ ╲
//         0   1    <- 5 与 3 在第 2 位分叉（1 vs 0）
//          ╲ ╱
//          1 0
//   查询 5(0101): 第3位走0(同), 第2位走0(反,+4), 第1位走1(反,+2), 第0位走1(同) -> 异或=6
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M 为元素值域上界（固定 31 位常数，可视为 O(31n)）。
// 空间复杂度：O(n log M)，前缀树最多存储 31n 个节点。
// ============================================================================

struct Trie {
    children: [Option<Box<Trie>>; 2],
}

impl Trie {
    fn new() -> Trie {
        Trie {
            children: [None, None],
        }
    }

    fn insert(&mut self, x: i32) {
        let mut node = self;
        // 从第 30 位到第 0 位构建 0-1 二进制路径
        for i in (0..=30).rev() {
            let v = ((x >> i) & 1) as usize;
            if node.children[v].is_none() {
                node.children[v] = Some(Box::new(Trie::new()));
            }
            node = node.children[v].as_mut().unwrap();
        }
    }

    fn search(&self, x: i32) -> i32 {
        let mut node = self;
        let mut ans = 0;
        for i in (0..=30).rev() {
            let v = ((x >> i) & 1) as usize;
            // 若存在与当前比特相反的分支，则将结果第 i 位置 1 并沿该分支向下
            if let Some(child) = &node.children[v ^ 1] {
                ans |= 1 << i;
                node = child.as_ref();
            } else {
                node = node.children[v].as_ref().unwrap();
            }
        }
        ans
    }
}

impl Solution {
    pub fn find_maximum_xor(nums: Vec<i32>) -> i32 {
        let mut trie = Trie::new();
        let mut ans = 0;
        for &x in nums.iter() {
            // 边插入元素边检索目前为止的最大异或结果
            trie.insert(x);
            ans = ans.max(trie.search(x));
        }
        ans
    }
}
