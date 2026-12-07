// clang-format off
// ============================================================================
// 1803. 统计异或值在范围内的数对有多少 - 方法一：0-1 字典树
//
// 【题目描述】
// 给你一个整数数组 nums （下标 从 0 开始 计数）以及两个整数：low 和 high ，请返回 漂亮数对 的数目。
//
// 漂亮数对 是一个形如 (i, j) 的数对，其中 0 <= i < j < nums.length 且 low <= (nums[i] XOR nums[j]) <= high 。
//
// 示例 1：
//
// 输入：nums = [1,4,2,7], low = 2, high = 6
// 输出：6
// 解释：所有漂亮数对 (i, j) 列出如下：
// - (0, 1): nums[0] XOR nums[1] = 5
// - (0, 2): nums[0] XOR nums[2] = 3
// - (0, 3): nums[0] XOR nums[3] = 6
// - (1, 2): nums[1] XOR nums[2] = 6
// - (1, 3): nums[1] XOR nums[3] = 3
// - (2, 3): nums[2] XOR nums[3] = 5
//
// 示例 2：
//
// 输入：nums = [9,8,4,2,1], low = 5, high = 14
// 输出：8
// 解释：所有漂亮数对 (i, j) 列出如下：
// - (0, 2): nums[0] XOR nums[2] = 13
// - (0, 3): nums[0] XOR nums[3] = 11
// - (0, 4): nums[0] XOR nums[4] = 8
// - (1, 2): nums[1] XOR nums[2] = 12
// - (1, 3): nums[1] XOR nums[3] = 10
// - (1, 4): nums[1] XOR nums[4] = 9
// - (2, 3): nums[2] XOR nums[3] = 6
// - (2, 4): nums[2] XOR nums[4] = 5
//
// 提示：
//
// - 1 <= nums.length <= 2 * 10^4
//
// - 1 <= nums[i] <= 2 * 10^4
//
// - 1 <= low <= high <= 2 * 10^4
//
// 【算法思路】
// 区间 [low, high] 内的异或数对数量等价于「异或值 < high + 1」减去「异或值 < low」的数对数量。
// 使用 0-1 字典树按二进制高位到低位（第 15 位到第 0 位）存储已遍历的数，每个节点维护经过该节点的数的个数 cnt。
// 查询 search(x, limit) 时：若 limit 当前位为 1，则与 x 当前位 v 相同的子树异或结果该位为 0（必然小于 limit），
// 直接累加其 cnt，再走向相反分支 v ^ 1；若 limit 当前位为 0，则只能走向相同分支 v。对每个数先查询再插入避免重复。
//
// 【图示推演】
// 示例: nums = [1, 4, 2, 7], low = 2, high = 6
//   x=1: 树空, 贡献 0 -> 插入 1
//   x=4: 与 1 异或为 5 in [2,6], 贡献 1 -> 插入 4
//   x=2: 与 1,4 异或为 3,6 in [2,6], 贡献 2 -> 插入 2
//   x=7: 与 1,4,2 异或为 6,3,5 in [2,6], 贡献 3 -> 插入 7
// 总计 0 + 1 + 2 + 3 = 6。
//
// 【复杂度分析】
// 时间复杂度：O(n * B)，其中 B = 16 为最大二进制位数。
// 空间复杂度：O(n * B)，字典树最多包含 O(n * B) 个节点。
// ============================================================================
// clang-format on

class Trie {
public:
    Trie()
        : children(2)
        , cnt(0) {}

    void insert(int x) {
        Trie* node = this;
        for (int i = 15; ~i; --i) {
            int v = x >> i & 1;
            if (!node->children[v]) {
                node->children[v] = new Trie();
            }
            node = node->children[v];
            // 插入时沿路径累加经过该节点的数字计数
            ++node->cnt;
        }
    }

    int search(int x, int limit) {
        Trie* node = this;
        int ans = 0;
        for (int i = 15; ~i && node; --i) {
            int v = x >> i & 1;
            if (limit >> i & 1) {
                if (node->children[v]) {
                    // limit 该位为 1 时，同位子树异或得 0 必然满足小于 limit，直接计入
                    ans += node->children[v]->cnt;
                }
                node = node->children[v ^ 1];
            } else {
                node = node->children[v];
            }
        }
        return ans;
    }

private:
    vector<Trie*> children;
    int cnt;
};

class Solution {
public:
    int countPairs(vector<int>& nums, int low, int high) {
        Trie* tree = new Trie();
        int ans = 0;
        for (int& x : nums) {
            // 用小于 high+1 减去小于 low 统计区间内合法数对，先查后插
            ans += tree->search(x, high + 1) - tree->search(x, low);
            tree->insert(x);
        }
        return ans;
    }
};