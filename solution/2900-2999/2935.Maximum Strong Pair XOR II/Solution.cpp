// clang-format off
// ============================================================================
// 2935. 找出强数对的最大异或值 II - 方法一：排序 + 滑动窗口 + 0-1 字典树
//
// 【算法思路】
// 不妨设 x <= y，强数对条件 |x - y| <= min(x, y) 等价于 y <= 2x。将 nums 升序排序后，枚举较大值 y 并用左指针 i 维护满足 y <= 2 * nums[i] 的滑动窗口。
// 使用带节点计数 cnt 的 21 层 0-1 字典树维护窗口内所有元素：每步插入 y、逻辑删除不满足 y <= 2 * nums[i] 的窗口左端元素，再从高位到低位贪心选择相反位分支查询与 y 的最大异或值。
//
// 【图示推演】
// 以 nums = [500, 520, 2500, 3000] 为例（已排序）：
//   y=500:  插入 500，窗口 [500] -> 最大异或 0
//   y=520:  插入 520，窗口 [500, 520] -> 520 ^ 500 = 1020
//   y=2500: 插入 2500，移除 500、520 (2500 > 1040)，窗口 [2500] -> 0
//   y=3000: 插入 3000，窗口 [2500, 3000] -> 3000 ^ 2500 = 516
//   全局最大异或值为 1020
//
// 【复杂度分析】
// 时间复杂度：O(n log n + n * B)，其中 n 为数组长度，B = 21 为二进制位数（nums[i] < 2^20）。
// 空间复杂度：O(n * B)，用于存储 0-1 字典树节点。
// ============================================================================
// clang-format on

class Trie {
public:
    Trie* children[2];
    int cnt;

    Trie()
        : cnt(0) {
        children[0] = nullptr;
        children[1] = nullptr;
    }

    void insert(int x) {
        Trie* node = this;
        for (int i = 20; ~i; --i) {
            int v = (x >> i) & 1;
            if (node->children[v] == nullptr) {
                node->children[v] = new Trie();
            }
            node = node->children[v];
            ++node->cnt;
        }
    }

    int search(int x) {
        Trie* node = this;
        int ans = 0;
        for (int i = 20; ~i; --i) {
            int v = (x >> i) & 1;
            // 贪心优先走向与当前位相反且计数大于 0 的分支，使异或结果最大
            if (node->children[v ^ 1] != nullptr && node->children[v ^ 1]->cnt > 0) {
                ans |= 1 << i;
                node = node->children[v ^ 1];
            } else {
                node = node->children[v];
            }
        }
        return ans;
    }

    void remove(int x) {
        Trie* node = this;
        for (int i = 20; ~i; --i) {
            int v = (x >> i) & 1;
            node = node->children[v];
            --node->cnt;
        }
    }
};

class Solution {
public:
    int maximumStrongPairXor(vector<int>& nums) {
        sort(nums.begin(), nums.end());
        Trie* tree = new Trie();
        int ans = 0, i = 0;
        for (int y : nums) {
            tree->insert(y);
            // 窗口左端点不满足 y <= 2x 时，将其从 0-1 字典树中逻辑删除
            while (y > nums[i] * 2) {
                tree->remove(nums[i++]);
            }
            // 在当前合法窗口对应的字典树中查询与 y 的最大异或值
            ans = max(ans, tree->search(y));
        }
        return ans;
    }
};