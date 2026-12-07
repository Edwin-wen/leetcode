// ============================================================================
// 673. 最长递增子序列的个数 - 方法二：离散化 + 树状数组
//
// 【题目描述】
// 给定一个未排序的整数数组 nums ， 返回最长递增子序列的个数 。
//
// 注意 这个数列必须是 严格 递增的。
//
// 示例 1:
//
// 输入: [1,3,5,4,7]
// 输出: 2
// 解释: 有两个最长递增子序列，分别是 [1, 3, 4, 7] 和[1, 3, 5, 7]。
//
// 示例 2:
//
// 输入: [2,2,2,2,2]
// 输出: 5
// 解释: 最长递增子序列的长度是1，并且存在5个子序列的长度为1，因此输出5。
//
// 提示:
//
// - 1 <= nums.length <= 2000
//
// - -10^6 <= nums[i] <= 10^6
//
// 【算法思路】
// 方法一的瓶颈在于内层循环线性扫描所有满足 nums[j] < nums[i] 的前驱。可以将数组排序去重进行值域离散化（映射到 1..m），并用树状数组（Binary Indexed Tree）按值域下标维护前缀区间 [1, x] 内的「(最长递增子序列长度 v, 该长度的方案总数 cnt)」。
// 顺次遍历原数组 nums 中的每个数 x：先二分查找其离散化排名 i，调用 tree.query(i - 1) 在 O(log n) 时间内汇总所有严格小于 x 的历史元素所构成的最佳长度 v 与方案数 cnt。
// 随后以新长度 v + 1 和方案数 max(cnt, 1)（若无更小前驱则自身单独成长度为 1、方案数 1 的序列）更新树状数组位置 i。全部处理完成后，查询 tree.query(m) 即可得到全局最长序列的总条数。
//
// 【图示推演】
// 示例：nums = [1, 3, 5, 4, 7]，离散化 arr = [1, 3, 4, 5, 7] (m = 5)
// x=1(i=1): query(0)=(0,0) -> update(1, 1, 1)
// x=3(i=2): query(1)=(1,1) -> update(2, 2, 1)
// x=5(i=4): query(3)=(2,1) -> update(4, 3, 1)
// x=4(i=3): query(2)=(2,1) -> update(3, 3, 1)
// x=7(i=5): query(4)=(3,2) -> update(5, 4, 2) -> tree.query(5) 返回 (4, 2)，答案为 2
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序去重与 n 次二分、树状数组查询/更新均耗时 O(log n)。
// - 空间复杂度：O(n)，离散化数组与树状数组均占用线性空间。
// ============================================================================

struct BinaryIndexedTree {
    n: usize,
    c: Vec<i32>,
    d: Vec<i32>,
}

impl BinaryIndexedTree {
    fn new(n: usize) -> BinaryIndexedTree {
        BinaryIndexedTree {
            n,
            c: vec![0; n + 1],
            d: vec![0; n + 1],
        }
    }

    // 树状数组更新节点长度与计数（length 更优则覆盖，相等则累加）
    fn update(&mut self, x: usize, v: i32, cnt: i32) {
        let mut x = x as usize;
        while x <= self.n {
            if self.c[x] < v {
                self.c[x] = v;
                self.d[x] = cnt;
            } else if self.c[x] == v {
                self.d[x] += cnt;
            }
            x += x & x.wrapping_neg();
        }
    }

    // 查询值域前缀的 (最长长度, 总方案数)
    fn query(&self, mut x: usize) -> (i32, i32) {
        let (mut v, mut cnt) = (0, 0);
        while x > 0 {
            if self.c[x] > v {
                v = self.c[x];
                cnt = self.d[x];
            } else if self.c[x] == v {
                cnt += self.d[x];
            }
            x -= x & x.wrapping_neg();
        }
        (v, cnt)
    }
}

impl Solution {
    pub fn find_number_of_lis(nums: Vec<i32>) -> i32 {
        let mut arr: Vec<i32> = nums.iter().cloned().collect();
        // 排序并去重建立离散化映射数组 arr
        arr.sort();
        arr.dedup();
        let m = arr.len();
        let mut tree = BinaryIndexedTree::new(m);
        for x in nums.iter() {
            if let Ok(i) = arr.binary_search(x) {
                // 查询严格小于 x 的前缀最优状态，并把新状态 (v+1, max(cnt,1)) 写入树状数组
                let (v, cnt) = tree.query(i);
                tree.update(i + 1, v + 1, cnt.max(1));
            }
        }
        let (_, ans) = tree.query(m);
        ans
    }
}
